package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.util.grid.CharGridParser
import nl.tiemenschut.aoc.lib.util.points.by

fun main() {
    aoc(CharGridParser) {
        puzzle { 2026 day 3 }

        part1 { input ->
            val allTrees = input.allIndexOff('#')

            allTrees.sumOf { tree ->
                (1 until (input.width() - tree.x)).sumOf { offset ->
                    val possibleSquare = listOf(
                        tree.plus(0 by offset),
                        tree.plus(offset by 0),
                        tree.plus(offset by offset),
                    )

                    if (allTrees.containsAll(possibleSquare)) 1 else 0
                }
            }
        }
    }
}