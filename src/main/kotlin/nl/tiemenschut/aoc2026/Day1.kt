package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.dsl.parser.AsListOfInts

fun main() {
    aoc(AsListOfInts) {
        puzzle { 2026 day 1 }

        part1 { input ->
            input.groupingBy { it }
                .eachCount()
                .toList()
                .sortedBy { it.second }.reversed()
                .take(3)
                .fold(1L) { acc, i -> acc * i.first }
        }

        part2 { input ->
            input.groupingBy { it }
                .eachCount()
                .toList()
                .sortedBy { it.second }
                .take(3)
                .fold(1L) { acc, i -> acc * i.first }
        }
    }
}