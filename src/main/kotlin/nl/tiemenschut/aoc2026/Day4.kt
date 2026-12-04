package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.dsl.parser.AsListOfStrings

fun main() {
    aoc(AsListOfStrings) {
        puzzle { 2026 day 4 }

        fun String.shortestSequence(): Int {
            var patternLength = 1
            while (true) {
                chunked(patternLength).reduce { acc, s ->
                    s.padEnd(patternLength, '?').zip(acc) { c1, c2 ->
                        if (c1 == c2 || c2 == '?') c1
                        else if (c1 == '?') c2
                        else '!'
                    }.joinToString("")
                }.takeIf { '!' in it }?.let { patternLength++ } ?: return patternLength
            }
        }

        part1 { input ->
            input.sumOf(String::shortestSequence)
        }

        part2 { input ->
            input.joinToString(separator = "").shortestSequence()
        }
    }
}