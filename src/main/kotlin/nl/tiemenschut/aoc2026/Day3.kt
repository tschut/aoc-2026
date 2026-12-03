package nl.tiemenschut.aoc2026

import nl.tiemenschut.aoc.lib.dsl.aoc
import nl.tiemenschut.aoc.lib.dsl.day
import nl.tiemenschut.aoc.lib.util.grid.CharGridParser
import nl.tiemenschut.aoc.lib.util.points.Point
import nl.tiemenschut.aoc.lib.util.points.by
import kotlin.math.max
import kotlin.math.min

fun main() {
    aoc(CharGridParser) {
        puzzle { 2026 day 3 }

        fun Point<Int>.cornersFor(offset: Int, rotation: Int = 0): Set<Point<Int>> = setOf(
            plus(-rotation by offset),
            plus(offset by rotation),
            plus(offset-rotation by offset+rotation)
        )

        part1 { input ->
            val allTrees = input.allIndexOff('#')

            allTrees.sumOf { tree ->
                (1 until input.width() - tree.x).sumOf { offset ->
                    val possibleSquare = tree.cornersFor(offset)

                    if (allTrees.containsAll(possibleSquare)) 1 else 0
                }
            }
        }

        part2 { input ->
            val allTrees = input.allIndexOff('#')

            allTrees.sumOf { tree ->
                (1 until input.width() - tree.x).sumOf { offset ->
                    (0 .. input.width()).sumOf { rotation ->
                        val possibleSquare = tree.cornersFor(offset, rotation)

                        if (possibleSquare.any { min(it.x, it.y) < 0 || max(it.x, it.y) >= input.width() }) {
                            0
                        } else if (allTrees.containsAll(possibleSquare)) 1 else 0
                    }
                }
            }
        }
    }
}