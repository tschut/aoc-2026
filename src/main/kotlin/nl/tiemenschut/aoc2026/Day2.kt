package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.dsl.parser.AsCharSequence

fun main() {
    aoc(AsCharSequence) {
        puzzle { 2026 day 2 }

        val waypoints = "roygbv".toCharArray().mapIndexed { index, ch -> ch to index }.toMap()

        fun Char.distanceTo(other: Char): Int {
            val a = waypoints[this]!!
            val b = waypoints[other]!!
            return (if (b <= a) (b + 6) else b) - a
        }

        part1 { input ->
            (listOf('r') + input)
                .zipWithNext(Char::distanceTo)
                .sum()
        }

        part2 { input ->
            val counts = input.groupingBy { it }.eachCount()

            (counts.values.sum() - 5) * 6 + 25
        }
    }
}