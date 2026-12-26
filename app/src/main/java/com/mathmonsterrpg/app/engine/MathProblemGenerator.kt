package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import java.util.Locale
import kotlin.math.abs
import kotlin.random.Random

class MathProblemGenerator(
    private val random: Random = Random.Default
) {
    fun generate(grade: Int, isBoss: Boolean = false): MathProblem {
        val safeGrade = grade.coerceIn(1, 6)
        return when (safeGrade) {
            1 -> generateGrade1(isBoss)
            2 -> generateGrade2(isBoss)
            3 -> generateGrade3(isBoss)
            4 -> generateGrade4(isBoss)
            5 -> generateGrade5(isBoss)
            else -> generateGrade6(isBoss)
        }
    }

    /** 1학년: 1자리 및 합 20 이하 덧셈/뺄셈 */
    private fun generateGrade1(isBoss: Boolean): MathProblem {
        val isAdd = random.nextBoolean()
        return if (isAdd) {
            val a = if (isBoss) random.nextInt(6, 12) else random.nextInt(1, 10)
            val b = if (isBoss) random.nextInt(5, 10) else random.nextInt(1, 10)
            val ans = a + b
            val hint = if (a + b >= 10 && a < 10) {
                val toTen = 10 - a
                "$a 에 $toTen 을(를) 더해 10을 만든 뒤, 남은 ${b - toTen} 을(를) 더해보세요!"
            } else {
                "$a 에서 $b 만큼 하나씩 세어 올라가 보세요!"
            }
            buildIntProblem(
                grade = 1,
                topic = MathTopic.ADDITION,
                question = "$a + $b = ?",
                answer = ans,
                hint = hint,
                spread = 3
            )
        } else {
            val b = random.nextInt(1, 10)
            val ans = if (isBoss) random.nextInt(3, 11) else random.nextInt(1, 10)
            val a = b + ans
            val hint = "$a 에서 $b 만큼 거꾸로 세어 내려가거나, $b + □ = $a 를 생각해보세요!"
            buildIntProblem(
                grade = 1,
                topic = MathTopic.SUBTRACTION,
                question = "$a - $b = ?",
                answer = ans,
                hint = hint,
                spread = 3
            )
        }
    }

    /** 2학년: 두 자리 덧셈/뺄셈(받아올림/내림) + 구구단(2~9단) */
    private fun generateGrade2(isBoss: Boolean): MathProblem {
        return when (random.nextInt(3)) {
            0 -> {
                val a = random.nextInt(12, if (isBoss) 68 else 49)
                val b = random.nextInt(9, if (isBoss) 39 else 35)
                val ans = a + b
                buildIntProblem(
                    grade = 2,
                    topic = MathTopic.ADDITION,
                    question = "$a + $b = ?",
                    answer = ans,
                    hint = "일의 자리(${a % 10} + ${b % 10})부터 더하고, 십의 자리(${(a / 10) * 10} + ${(b / 10) * 10})를 합쳐보세요!",
                    spread = 5
                )
            }
            1 -> {
                val b = random.nextInt(12, 45)
                val ans = random.nextInt(11, 49)
                val a = b + ans
                buildIntProblem(
                    grade = 2,
                    topic = MathTopic.SUBTRACTION,
                    question = "$a - $b = ?",
                    answer = ans,
                    hint = "십의 자리와 일의 자리를 나누어 계산해보세요. 일의 자리가 부족하면 십의 자리에서 10을 빌려와요!",
                    spread = 5
                )
            }
            else -> {
                val a = random.nextInt(if (isBoss) 4 else 2, 10)
                val b = random.nextInt(2, 10)
                val ans = a * b
                buildIntProblem(
                    grade = 2,
                    topic = MathTopic.MULTIPLICATION,
                    question = "$a × $b = ?",
                    answer = ans,
                    hint = "${a}단 구구단이에요! $a 을(를) $b 번 더하면 얼마일까요?",
                    spread = a.coerceAtLeast(3)
                )
            }
        }
    }

    /** 3학년: 세 자리 덧셈/뺄셈, 나눗셈 기초, 두 자리 × 한 자리 */
    private fun generateGrade3(isBoss: Boolean): MathProblem {
        return when (random.nextInt(3)) {
            0 -> {
                val divisor = random.nextInt(2, 10)
                val quotient = random.nextInt(if (isBoss) 5 else 2, 10)
                val dividend = divisor * quotient
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.DIVISION,
                    question = "$dividend ÷ $divisor = ?",
                    answer = quotient,
                    hint = "$divisor × □ = $dividend 가 되는 수를 구구단에서 찾아보세요!",
                    spread = 3
                )
            }
            1 -> {
                val a = random.nextInt(12, if (isBoss) 49 else 35)
                val b = random.nextInt(2, if (isBoss) 9 else 7)
                val ans = a * b
                val tens = (a / 10) * 10
                val ones = a % 10
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.MULTIPLICATION,
                    question = "$a × $b = ?",
                    answer = ans,
                    hint = "($tens × $b) = ${tens * b} 와 ($ones × $b) = ${ones * b} 를 따로 구해서 더해보세요!",
                    spread = 10
                )
            }
            else -> {
                val isAdd = random.nextBoolean()
                if (isAdd) {
                    val a = random.nextInt(120, 480)
                    val b = random.nextInt(110, 390)
                    val ans = a + b
                    buildIntProblem(
                        grade = 3,
                        topic = MathTopic.ADDITION,
                        question = "$a + $b = ?",
                        answer = ans,
                        hint = "백의 자리(${(a / 100) * 100} + ${(b / 100) * 100})부터 차근차근 더해 보세요!",
                        spread = 15
                    )
                } else {
                    val b = random.nextInt(115, 350)
                    val ans = random.nextInt(105, 380)
                    val a = b + ans
                    buildIntProblem(
                        grade = 3,
                        topic = MathTopic.SUBTRACTION,
                        question = "$a - $b = ?",
                        answer = ans,
                        hint = "일의 자리부터 차례로 빼고, 부족하면 앞 자리에서 10을 받아내림 해보세요!",
                        spread = 15
                    )
                }
            }
        }
    }

    /** 4학년: 두 자리×두 자리, 큰 수 나눗셈, 괄호 혼합 계산 */
    private fun generateGrade4(isBoss: Boolean): MathProblem {
        return when (random.nextInt(3)) {
            0 -> {
                val a = random.nextInt(12, if (isBoss) 38 else 26)
                val b = random.nextInt(11, if (isBoss) 25 else 19)
                val ans = a * b
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.MULTIPLICATION,
                    question = "$a × $b = ?",
                    answer = ans,
                    hint = "$a × ${(b / 10) * 10} = ${a * (b / 10) * 10} 에 $a × ${b % 10} = ${a * (b % 10)} 을 더해보세요!",
                    spread = 20
                )
            }
            1 -> {
                val divisor = random.nextInt(4, 13)
                val quotient = random.nextInt(8, if (isBoss) 25 else 18)
                val dividend = divisor * quotient
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.DIVISION,
                    question = "$dividend ÷ $divisor = ?",
                    answer = quotient,
                    hint = "$divisor × 10 = ${divisor * 10} 을 기준으로 몇 번 더 들어가거나 덜 들어가는지 생각해보세요!",
                    spread = 4
                )
            }
            else -> {
                val a = random.nextInt(5, 18)
                val b = random.nextInt(4, 15)
                val c = random.nextInt(2, 7)
                val ans = (a + b) * c
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.MIXED,
                    question = "($a + $b) × $c = ?",
                    answer = ans,
                    hint = "괄호 안을 먼저 계산해요! ($a + $b) = ${a + b}, 여기에 $c 를 곱해보세요!",
                    spread = 12
                )
            }
        }
    }

    /** 5학년: 약수·배수(최대공약수/최소공배수), 혼합 계산, 소수 덧셈/뺄셈 */
    private fun generateGrade5(isBoss: Boolean): MathProblem {
        return when (random.nextInt(3)) {
            0 -> {
                // 최대공약수 또는 최소공배수
                val useGcd = random.nextBoolean()
                if (useGcd) {
                    val g = random.nextInt(2, 9)
                    val m1 = random.nextInt(2, 6)
                    var m2 = random.nextInt(2, 6)
                    while (gcd(m1, m2) != 1 || m1 == m2) {
                        m2 = random.nextInt(2, 8)
                    }
                    val a = g * m1
                    val b = g * m2
                    buildIntProblem(
                        grade = 5,
                        topic = MathTopic.FACTORS_MULTIPLES,
                        question = "$a 와 $b 의 최대공약수는?",
                        answer = g,
                        hint = "$a 와 $b 를 동시에 나누어 떨어지게 하는 가장 큰 수를 찾아보세요!",
                        spread = 4
                    )
                } else {
                    val pairs = listOf(
                        4 to 6, 6 to 8, 6 to 9, 4 to 10, 8 to 12, 9 to 12, 10 to 15, 12 to 18
                    )
                    val (a, b) = pairs[random.nextInt(pairs.size)]
                    val lcmVal = (a * b) / gcd(a, b)
                    buildIntProblem(
                        grade = 5,
                        topic = MathTopic.FACTORS_MULTIPLES,
                        question = "$a 와 $b 의 최소공배수는?",
                        answer = lcmVal,
                        hint = "$a 의 배수와 $b 의 배수를 차례로 적어보고, 처음 겹치는 수를 찾아보세요!",
                        spread = 6
                    )
                }
            }
            1 -> {
                // 소수 첫째 자리 덧셈/뺄셈
                val isAdd = random.nextBoolean()
                val aTenths = random.nextInt(12, if (isBoss) 89 else 59)
                val bTenths = random.nextInt(11, if (isBoss) 65 else 45)
                if (isAdd) {
                    val ansTenths = aTenths + bTenths
                    buildDecimalProblem(
                        grade = 5,
                        topic = MathTopic.DECIMALS,
                        question = "${formatTenths(aTenths)} + ${formatTenths(bTenths)} = ?",
                        answerTenths = ansTenths,
                        hint = "소수점을 나란히 맞추고, 자연수처럼 $aTenths + $bTenths 를 계산한 뒤 소수점을 찍어보세요!"
                    )
                } else {
                    val big = maxOf(aTenths, bTenths) + 10
                    val small = minOf(aTenths, bTenths)
                    val ansTenths = big - small
                    buildDecimalProblem(
                        grade = 5,
                        topic = MathTopic.DECIMALS,
                        question = "${formatTenths(big)} - ${formatTenths(small)} = ?",
                        answerTenths = ansTenths,
                        hint = "소수점을 맞추고 $big - $small 을 계산한 뒤 소수점 첫째 자리로 나타내 보세요!"
                    )
                }
            }
            else -> {
                // 혼합 계산 (곱셈 우선)
                val a = random.nextInt(10, 35)
                val b = random.nextInt(3, 10)
                val c = random.nextInt(2, 9)
                val ans = a + b * c
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.MIXED,
                    question = "$a + $b × $c = ?",
                    answer = ans,
                    hint = "곱셈을 덧셈보다 먼저 계산해요! $b × $c = ${b * c} 를 구한 뒤 $a 를 더해보세요!",
                    spread = 10
                )
            }
        }
    }

    /** 6학년: 백분율(%), 비와 비율, 간단한 방정식(□ 구하기) */
    private fun generateGrade6(isBoss: Boolean): MathProblem {
        return when (random.nextInt(3)) {
            0 -> {
                val percents = listOf(10, 20, 25, 30, 40, 50, 75)
                val percent = percents[random.nextInt(percents.size)]
                val baseUnit = when (percent) {
                    25, 75 -> random.nextInt(1, if (isBoss) 10 else 6) * 40
                    else -> random.nextInt(2, if (isBoss) 15 else 10) * 20
                }
                val ans = (baseUnit * percent) / 100
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.RATIO_PERCENT,
                    question = "${baseUnit}의 ${percent}%는?",
                    answer = ans,
                    hint = "${percent}%는 전체를 100으로 나눈 것 중 ${percent}만큼이에요. ($baseUnit × $percent ÷ 100)",
                    spread = 15
                )
            }
            1 -> {
                // □ × a + b = result
                val x = random.nextInt(2, if (isBoss) 15 else 11)
                val a = random.nextInt(2, 9)
                val b = random.nextInt(3, 20)
                val result = x * a + b
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.EQUATION,
                    question = "□ × $a + $b = $result 일 때, □는?",
                    answer = x,
                    hint = "거꾸로 계산해 보세요! 먼저 $result - $b = ${result - b} 를 구하고, 이를 $a 로 나누어 보세요!",
                    spread = 4
                )
            }
            else -> {
                // 비례식 a : b = c : □
                val a = random.nextInt(2, 7)
                val b = random.nextInt(2, 8)
                val k = random.nextInt(2, if (isBoss) 8 else 6)
                val c = a * k
                val ans = b * k
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.RATIO_PERCENT,
                    question = "$a : $b = $c : □ 일 때, □는?",
                    answer = ans,
                    hint = "전항 $a 가 $c 가 되려면 몇 배 했나요? ($k 배) 후항 $b 도 똑같이 $k 배 해보세요!",
                    spread = 6
                )
            }
        }
    }

    private fun buildIntProblem(
        grade: Int,
        topic: MathTopic,
        question: String,
        answer: Int,
        hint: String,
        spread: Int
    ): MathProblem {
        val choicesSet = linkedSetOf(answer)
        var attempts = 0
        while (choicesSet.size < 4 && attempts < 100) {
            attempts++
            val delta = random.nextInt(-spread, spread + 1)
            if (delta == 0) continue
            val candidate = answer + delta
            if (candidate >= 0) {
                choicesSet.add(candidate)
            }
        }
        var fallback = 1
        while (choicesSet.size < 4) {
            choicesSet.add(answer + fallback)
            fallback++
        }
        return MathProblem(
            grade = grade,
            topic = topic,
            question = question,
            choices = choicesSet.map { it.toString() }.shuffled(random),
            correctAnswer = answer.toString(),
            hint = hint
        )
    }

    private fun buildDecimalProblem(
        grade: Int,
        topic: MathTopic,
        question: String,
        answerTenths: Int,
        hint: String
    ): MathProblem {
        val offsets = listOf(-10, -2, -1, 1, 2, 10, -3, 3)
        val choicesSet = linkedSetOf(answerTenths)
        for (delta in offsets.shuffled(random)) {
            if (choicesSet.size >= 4) break
            val candidate = answerTenths + delta
            if (candidate > 0) {
                choicesSet.add(candidate)
            }
        }
        var fallback = 4
        while (choicesSet.size < 4) {
            choicesSet.add(answerTenths + fallback)
            fallback++
        }
        return MathProblem(
            grade = grade,
            topic = topic,
            question = question,
            choices = choicesSet.map { formatTenths(it) }.shuffled(random),
            correctAnswer = formatTenths(answerTenths),
            hint = hint
        )
    }

    private fun formatTenths(tenths: Int): String {
        val whole = tenths / 10
        val frac = abs(tenths % 10)
        return String.format(Locale.US, "%d.%d", whole, frac)
    }

    private fun gcd(a: Int, b: Int): Int {
        var x = abs(a)
        var y = abs(b)
        while (y != 0) {
            val t = x % y
            x = y
            y = t
        }
        return x
    }
}
