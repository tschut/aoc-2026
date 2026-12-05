package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.dsl.parser.InputParser
import kotlin.math.min

typealias Button = (List<Int>) -> List<Int>

fun main() {
    val buttonParser = InputParser<List<Button>> { buttons ->
        buttons.split(" ").map { button ->
            with(button.trim('[', ']')) {
                when {
                    equals("bksp") -> { it -> if (it.size == 1) listOf(0) else it.dropLast(1) }
                    equals("oct") -> { it -> it.joinToString("").toInt().toString(8).map(Char::digitToInt) }
                    startsWith("/") -> { it -> it.joinToString("").toInt().div(this.drop(1).toInt()).toString().map(Char::digitToInt) }
                    startsWith("*") -> { it -> it.joinToString("").toInt().times(this.drop(1).toInt()).toString().map(Char::digitToInt) }
                    contains("->") -> { it -> it.map { digit -> if (digit == this[0].digitToInt()) this[3].digitToInt() else digit } }
                    else -> { it -> if (it.all { digit -> digit == 0 }) listOf(this[0].digitToInt()) else it + listOf(this[0].digitToInt()) }
                }
            }
        }
    }

    aoc(buttonParser) {
        puzzle { 2026 day 5 }

        fun recurse(
            maxDigits: Int,
            buttons: List<Button>,
            value: List<Int>,
            depth: Int,
            maxDepth: Int,
            visited: MutableMap<Long, Int>
        ) {
            if (value.size > maxDigits) return

            val longValue = value.joinToString("").toLong()
            visited.merge(longValue, depth) { a, b -> min(a, b) }
            if (visited.getOrDefault(longValue, maxDepth) < depth) return

            if (depth == maxDepth) return
            buttons.forEach { button -> recurse(maxDigits, buttons, button(value), depth + 1, maxDepth, visited) }
        }

        part1 { buttons ->
            val visited = mutableMapOf<Long, Int>()
            recurse(3, buttons, listOf(0), 0, 3, visited)
            visited.keys.sum()
        }

        part2 { buttons ->
            val visited = mutableMapOf<Long, Int>()
            recurse(4, buttons, listOf(0), 0, 25, visited)
            visited.keys.sum()
        }
    }
}