package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.dsl.parser.InputParser
import nl.tiemenschut.aoc.lib.util.points.Point
import nl.tiemenschut.aoc.lib.util.points.by
import java.util.*
import kotlin.math.min

fun main() {
    class LightGrid {
        val connections: MutableSet<Pair<Int, Int>> = mutableSetOf()

        fun copy() = LightGrid().also { this.connections.forEach { c -> it.add(c) } }

        fun add(connection: Pair<Int, Int>) {
            connections.add(connection)
            connections.add(connection.second to connection.first)
        }

        fun connections(light: Int): Set<Int> = connections.filter { it.first == light }.map { it.second }.toSet()

        fun lights(): Set<Int> = connections.map { it.first }.toSet()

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

        part2(submit = false) { lightGrid ->
            fun Int.distanceTo(target: Int): Int {
                val visited = mutableSetOf(this)
                var shortest = Int.MAX_VALUE
                val queue = ArrayDeque(listOf(this to 0))
                loop@ while (queue.isNotEmpty()) {
                    val current = queue.removeFirst()
                    lightGrid.connections(current.first).forEach { connection ->
                        if (connection == target) {
                            shortest = min(shortest, current.second + 1)
                            break@loop
                        }
                        if (visited.add(connection)) queue.add(connection to current.second + 1)
                    }
                }
                return shortest
            }

            fun pointsOnCircle(start: Point<Int>, distance: Int): MutableSet<Point<Int>> {
                val circles = mutableSetOf<Point<Int>>()
                for (d in (0..distance)) {
                    circles.add(start + (d by distance - d))
                    circles.add(start + (distance - d by d))
                    circles.add(start + (d by -(distance - d)))
                    circles.add(start + (distance - d by (-d)))
                    circles.add(start - (d by distance - d))
                    circles.add(start - (distance - d by d))
                    circles.add(start - (d by -(distance - d)))
                    circles.add(start - (distance - d by (-d)))
                }
                return circles
            }

            val known = listOf(47 by 30 to 1, 29 by 59 to 2, 56 by 35 to 3)
            val targetLight = 2026
            val distances = known.map { l -> l.second.distanceTo(targetLight) }

            val circles = known.mapIndexed { i, p ->
                pointsOnCircle(p.first, distances[i])
            }

            // this gives 19 points, the answer is one of these...
            val triangulated = circles[0].intersect(circles[1]).intersect(circles[2])
            println()
        }
    }
}
