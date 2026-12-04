package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.dsl.parser.AsListOfStrings
import kotlin.math.max
import kotlin.math.min

fun main() {
    aoc(AsListOfStrings) {
        puzzle { 2026 day 4 }

        val colors = "roygbv".toCharArray()

        fun String.shortestSequence() = (1..length).indexOfFirst { size ->
            chunked(size).let { chunks -> chunks.all { chunks[0].startsWith(it) } }
        } + 1

        fun String.applyMask(maskIndices: List<Int>, mask: List<Char>) =
            mapIndexed { i, c -> if (maskIndices.contains(i)) mask[maskIndices.indexOf(i)] else c }.joinToString(
                separator = ""
            )

        part1(submit = false) { input ->
            input.sumOf { barcode ->
                tailrec fun String.search(mask: List<Int>, i: Int, max: Int, shortest: Int, lowerBound: Int): Int {
                    if (i > max || shortest == lowerBound) return shortest

                    val nextColors = (i).toString(6).let { it: String -> "0".repeat(mask.size - it.length) + it }
                        .map { colors[it.digitToInt()] }
                    val masked = applyMask(mask, nextColors)
                    val newShortest = min(masked.shortestSequence(), shortest)

                    return masked.search(mask, i + 1, max, newShortest, lowerBound)
                }

                val mask = barcode.mapIndexedNotNull { i, ch -> if (ch == '?') i else null }
                if (mask.isEmpty()) {
                    barcode.shortestSequence()
                } else if (barcode.count { it != '?' } == 1) {
                    1
                } else {
                    val lowerBound = max(barcode.chars().distinct().count() - 1, 1).toInt()
                    barcode.search(mask, 0, "5".repeat(mask.size).toInt(6), barcode.length, lowerBound)
                }
            }
        }
    }
}