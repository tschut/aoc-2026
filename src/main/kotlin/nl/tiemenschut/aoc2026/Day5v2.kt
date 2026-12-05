package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import java.util.*
import kotlin.math.min

fun main() {
    data class Microwave(val maxDigits: Int, val displayValue: Int, val maxButtons: Int, val buttonsPressed: Int = 0) {
        fun overflow() = displayValue >= Math.powExact(10, maxDigits)

        fun pressAllTheButtons(): List<Microwave> = buttons.mapNotNull { button ->
            copy(displayValue = button(displayValue), buttonsPressed = buttonsPressed + 1)
                .takeIf { !it.overflow() && buttonsPressed <= maxButtons }
        }

        private val buttons = listOf<(Int) -> Int>(
            /* bksp   */ { if (it < 10) 0 else it / 10 },
            /* oct    */ { it.toString(8).toInt() },
            /* [9]    */ { if (it == 0) 9 else (it * 10) + 9 },
            /* [0->2] */ { it.toString().replace('0', '2').toInt() },
            /* [1->9] */ { it.toString().replace('1', '9').toInt() },
            /* [*7]   */ { it * 7 },
            /* [/2]   */ { it shr 1 },
            /* [*2]   */ { it shl 3 },
            /* [4]    */ { if (it == 0) 4 else (it * 10) + 4 }
        )
    }

    aoc {
        puzzle { 2026 day 5 }

        fun microwavesOfMadness(
            microwaves: Deque<Microwave>,
            visited: MutableMap<Int, Int>
        ) {
            while (microwaves.isNotEmpty()) {
                with(microwaves.removeFirst()) {
                    if (visited.getOrDefault(displayValue, maxButtons) < buttonsPressed) continue
                    visited.merge(displayValue, buttonsPressed) { a, b -> min(a, b) }

                    microwaves.addAll(pressAllTheButtons())
                }
            }
        }

        part1 {
            val visited = mutableMapOf<Int, Int>()
            val microwaves = ArrayDeque(listOf(Microwave(4, 0, 3)))
            microwavesOfMadness(microwaves, visited)
            visited.keys.sumOf { it.toLong() }
        }

        part2 {
            val visited = mutableMapOf<Int, Int>()
            val microwaves = ArrayDeque(listOf(Microwave(4, 0, Int.MAX_VALUE)))
            microwavesOfMadness(microwaves, visited)
            visited.keys.sumOf { it.toLong() }
        }
    }
}