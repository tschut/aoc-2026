package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.dsl.parser.InputParser
import nl.tiemenschut.aoc.lib.util.grid.Grid
import nl.tiemenschut.aoc.lib.util.points.by

fun main() {
    class LightGrid {
        val connections: MutableSet<Pair<Int, Int>> = mutableSetOf()

        fun copy() = LightGrid().also { this.connections.forEach { c -> it.add(c) } }

        fun add(connection: Pair<Int, Int>) {
            connections.add(connection)
            connections.add(connection.second to connection.first)
        }

        fun lights(): Set<Int> = connections.map { it.first }.toSet()
        fun isConnected(a: Int, b: Int) = connections.any { it.first == a && it.second == b }

        fun remove(light: Int) = connections.removeIf { it.first == light || it.second == light }

        fun connectionCount(light: Int) = connections.count { it.first == light }
    }

    val parser = InputParser<LightGrid> { input ->
        LightGrid().also {
            input.split("\n").forEach { line ->
                val split = line.split("-")
                split.last().split(",").forEach { l ->
                    it.add(split.first().toInt() to l.toInt())
                }
            }
        }
    }

    aoc(parser) {
        puzzle { 2026 day 6 }

        fun rings(lightGrid: LightGrid): List<Set<Int>> {
            val result = mutableListOf<Set<Int>>()
            with(lightGrid.copy()) {
                while (lights().isNotEmpty()) {
                    val outerLights = lights().filter { connectionCount(it) < 4 }.toSet()
                    result.add(outerLights)
                    if (outerLights.size == 8) result.add(lights().filter { connectionCount(it) == 4 }.toSet())
                    outerLights.forEach { remove(it) }
                }
            }
            return result
        }

        part1 { lightGrid ->
            rings(lightGrid).last().first()
        }

        fun Grid<Int>.print() {
            for (y in 0 until height()) {
                for (x in 0 until width()) {
                    print(this[x by y].toString().padStart(5, ' '))
                }
                println()
            }
            println()
        }

        part2(submit = false) { lightGrid ->
            val rings = rings(lightGrid)
            val gridSize = rings.first().size / 4 + 1
            val center = gridSize / 2 by gridSize / 2

            val grid = Grid(List(gridSize) { MutableList(gridSize) { 0 } })
            grid[center] = rings.last().last()
            var nextSides = listOf(grid[center])
            for (ring in rings.reversed().drop(1)) {
                val groupedLights = ring
                    .groupBy { light -> nextSides.count { sideLight -> lightGrid.isConnected(sideLight, light) } }
                if (nextSides.size == 4) {
                    nextSides = nextSides.shuffled() // lol
                    grid[center.up()] = nextSides[0]
                    grid[center.down()] = nextSides[1]
                    grid[center.left()] = nextSides[2]
                    grid[center.right()] = nextSides[3]
                } else {

                }

                break
            }

            grid.print()
        }
    }
}
