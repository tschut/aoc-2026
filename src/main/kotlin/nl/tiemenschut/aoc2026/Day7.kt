package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.dsl.parser.InputParser
import nl.tiemenschut.aoc.lib.util.points.Point
import nl.tiemenschut.aoc.lib.util.points.by

data class Instruction(
    val identifier: String,
    var location: Point<Int>? = null,
    val dependencies: Set<String> = emptySet(),
    val offsetFrom: Pair<Point<Int>, String>? = null,
    val between: Pair<String, String>? = null
)

val instructionParser = InputParser<List<Instruction>> { input ->
    val atRegex = "([A-Z]*) is at (\\d*),(\\d*)".toRegex()
    val betweenRegex = "([A-Z]*) is between ([A-Z]*) and ([A-Z]*)".toRegex()
    val offsetRegex = "([A-Z]*) is ([-,+]\\d*),([-,+]\\d*) from ([A-Z]*)".toRegex()

    val result = mutableListOf<Instruction>()
    atRegex.findAll(input).map { it.groupValues }.forEach {
        result.add(Instruction(it[1], location = it[2].toInt() by it[3].toInt()))
    }
    betweenRegex.findAll(input).map { it.groupValues }.forEach {
        result.add(Instruction(it[1], dependencies = setOf(it[2], it[3]), between = it[2] to it[3]))
    }
    offsetRegex.findAll(input).map { it.groupValues }.forEach {
        result.add(
            Instruction(it[1], dependencies = setOf(it[4]), offsetFrom = it[2].toInt() by it[3].toInt() to it[4])
        )
        result.add(
            Instruction(
                it[4],
                dependencies = setOf(it[1]),
                offsetFrom = -1 * it[2].toInt() by -1 * it[3].toInt() to it[1]
            )
        )
    }
    result
}

fun middleOf(a: Point<Int>, b: Point<Int>) = a.x + (b.x - a.x) / 2 by a.y + (b.y - a.y) / 2

fun List<Instruction>.find(id: String) = firstOrNull { it.identifier == id }

fun main() {
    fun resolveDependencies(instructions: List<Instruction>) {
        fun List<Instruction>.updateLocation(id: String, location: Point<Int>) = this
            .filter { it.identifier == id }
            .forEach { it.location = location }

        var foundNew = true
        while (foundNew) {
            foundNew = false
            instructions.filter { it.location == null }.forEach { instruction ->
                val deps = instructions
                    .filter { i -> i.location != null }
                    .filter { i -> i.identifier in instruction.dependencies }
                    .associateBy { it.identifier }
                if (deps.size == instruction.dependencies.size) {
                    foundNew = true
                    when {
                        instruction.between != null -> instructions.updateLocation(
                            instruction.identifier,
                            middleOf(
                                deps[instruction.dependencies.first()]!!.location!!,
                                deps[instruction.dependencies.last()]!!.location!!
                            )
                        )

                        instruction.offsetFrom != null -> instructions.updateLocation(
                            instruction.identifier,
                            deps[instruction.dependencies.first()]!!.location!! + instruction.offsetFrom.first
                        )
                    }
                }
            }
        }
    }

    aoc(instructionParser) {
        puzzle { 2026 day 7 }

        part1 { instructions ->
            resolveDependencies(instructions)

            val shovel = instructions.find { it.identifier == "SHOVEL" }!!
            "${shovel.location!!.x},${shovel.location!!.y}"
        }

        // unfinished...
        part2 { instructions ->
            resolveDependencies(instructions)

            val x = instructions.find { it.identifier == "X" }!!
            "${x.location!!.x},${x.location!!.y}"
        }
    }
}