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

    /** 1학년: 한 자리 덧셈·뺄셈 및 합 18 이하 기초 연산 */
    private fun generateGrade1(isBoss: Boolean): MathProblem {
        val isAdd = random.nextBoolean()
        return if (isAdd) {
            val a = if (isBoss) random.nextInt(5, 10) else random.nextInt(1, 9)
            val b = if (isBoss) random.nextInt(4, 10) else random.nextInt(1, 9)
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
            val b = random.nextInt(1, 9)
            val ans = if (isBoss) random.nextInt(2, 10) else random.nextInt(1, 8)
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

    /** 2학년: 두 자리 덧셈·뺄셈(합 100 이하) + 구구단(2~9단) */
    private fun generateGrade2(isBoss: Boolean): MathProblem {
        return when (random.nextInt(3)) {
            0 -> {
                val a = random.nextInt(12, if (isBoss) 58 else 45)
                val b = random.nextInt(9, if (isBoss) 38 else 32)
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
                val b = random.nextInt(12, 42)
                val ans = random.nextInt(11, 45)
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

    /** 3학년 (난이도 상향): 세 자리 받아올림·내림, 두 자리×한 자리(큰 수), 나눗셈, 묶음의 분수 */
    private fun generateGrade3(isBoss: Boolean): MathProblem {
        return when (random.nextInt(4)) {
            0 -> {
                val divisor = random.nextInt(3, 10)
                val quotient = random.nextInt(if (isBoss) 7 else 5, 16)
                val dividend = divisor * quotient
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.DIVISION,
                    question = "$dividend ÷ $divisor = ?",
                    answer = quotient,
                    hint = "$divisor × □ = $dividend 가 되는 수를 찾아보세요! ($divisor × 10 = ${divisor * 10} 을 기준으로 생각해요)",
                    spread = 4
                )
            }
            1 -> {
                val a = random.nextInt(16, if (isBoss) 78 else 59)
                val b = random.nextInt(3, 10)
                val ans = a * b
                val tens = (a / 10) * 10
                val ones = a % 10
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.MULTIPLICATION,
                    question = "$a × $b = ?",
                    answer = ans,
                    hint = "($tens × $b) = ${tens * b} 와 ($ones × $b) = ${ones * b} 를 따로 구해서 더해보세요!",
                    spread = 12
                )
            }
            2 -> {
                // 묶음의 분수 (예: 24의 3/4은 얼마?)
                val denom = listOf(3, 4, 5, 6, 8)[random.nextInt(5)]
                val unit = random.nextInt(2, if (isBoss) 9 else 6)
                val total = denom * unit
                val numer = random.nextInt(1, denom)
                val ans = unit * numer
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.DIVISION,
                    question = "${total}의 ${numer}/${denom}은 얼마일까요?",
                    answer = ans,
                    hint = "먼저 $total 을 $denom 묶음으로 똑같이 나누면 한 묶음이 $unit 이에요. 그중 $numer 묶음을 구해보세요!",
                    spread = 5
                )
            }
            else -> {
                val isAdd = random.nextBoolean()
                if (isAdd) {
                    val a = random.nextInt(245, 690)
                    val b = random.nextInt(178, 495)
                    val ans = a + b
                    buildIntProblem(
                        grade = 3,
                        topic = MathTopic.ADDITION,
                        question = "$a + $b = ?",
                        answer = ans,
                        hint = "일의 자리(${a % 10} + ${b % 10})부터 받아올림에 주의하며 차근차근 더해 보세요!",
                        spread = 18
                    )
                } else {
                    val b = random.nextInt(168, 445)
                    val ans = random.nextInt(145, 480)
                    val a = b + ans
                    buildIntProblem(
                        grade = 3,
                        topic = MathTopic.SUBTRACTION,
                        question = "$a - $b = ?",
                        answer = ans,
                        hint = "일의 자리부터 차례로 빼고, 부족하면 앞 자리에서 10을 받아내림 해보세요!",
                        spread = 18
                    )
                }
            }
        }
    }

    /** 4학년 (난이도 상향): 두 자리×두 자리, 세 자리÷두 자리, 소수 둘째 자리 덧·뺄셈, 삼각형 내각 */
    private fun generateGrade4(isBoss: Boolean): MathProblem {
        return when (random.nextInt(4)) {
            0 -> {
                val a = random.nextInt(18, if (isBoss) 56 else 44)
                val b = random.nextInt(12, if (isBoss) 34 else 27)
                val ans = a * b
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.MULTIPLICATION,
                    question = "$a × $b = ?",
                    answer = ans,
                    hint = "$a × ${(b / 10) * 10} = ${a * (b / 10) * 10} 에 $a × ${b % 10} = ${a * (b % 10)} 을 더해보세요!",
                    spread = 24
                )
            }
            1 -> {
                val divisor = random.nextInt(11, 22)
                val quotient = random.nextInt(7, if (isBoss) 24 else 18)
                val dividend = divisor * quotient
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.DIVISION,
                    question = "$dividend ÷ $divisor = ?",
                    answer = quotient,
                    hint = "$divisor × 10 = ${divisor * 10} 을 기준으로 몫이 10보다 큰지 작은지 먼저 어림해 보세요!",
                    spread = 5
                )
            }
            2 -> {
                // 삼각형 세 각의 합 = 180°
                val angleA = random.nextInt(35, 85)
                val angleB = random.nextInt(35, 130 - angleA)
                val ans = 180 - angleA - angleB
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.SUBTRACTION,
                    question = "삼각형의 두 각이 ${angleA}°, ${angleB}°일 때 나머지 한 각은 몇 도?",
                    answer = ans,
                    hint = "삼각형 세 각의 합은 항상 180°예요! 180 - ($angleA + $angleB) 를 계산해 보세요!",
                    spread = 12
                )
            }
            else -> {
                // 소수 둘째 자리 덧셈/뺄셈
                val isAdd = random.nextBoolean()
                val aHundredths = random.nextInt(115, if (isBoss) 789 else 565)
                val bHundredths = random.nextInt(108, if (isBoss) 545 else 385)
                if (isAdd) {
                    val ansH = aHundredths + bHundredths
                    buildHundredthsProblem(
                        grade = 4,
                        topic = MathTopic.DECIMALS,
                        question = "${formatHundredths(aHundredths)} + ${formatHundredths(bHundredths)} = ?",
                        answerHundredths = ansH,
                        hint = "소수점 자리를 나란히 맞추고 끝자리(소수 둘째 자리)부터 받아올림하며 더해 보세요!"
                    )
                } else {
                    val big = maxOf(aHundredths, bHundredths) + 125
                    val small = minOf(aHundredths, bHundredths)
                    val ansH = big - small
                    buildHundredthsProblem(
                        grade = 4,
                        topic = MathTopic.DECIMALS,
                        question = "${formatHundredths(big)} - ${formatHundredths(small)} = ?",
                        answerHundredths = ansH,
                        hint = "소수점을 맞추고 $big - $small 을 계산한 뒤 소수점 둘째 자리로 나타내 보세요!"
                    )
                }
            }
        }
    }

    /** 5학년 (난이도 상향): 다단계 혼합 계산, 큰 수 최대공약수·최소공배수, 삼각형·평행사변형 넓이 */
    private fun generateGrade5(isBoss: Boolean): MathProblem {
        return when (random.nextInt(4)) {
            0 -> {
                val useGcd = random.nextBoolean()
                if (useGcd) {
                    val pairs = listOf(
                        24 to 36, 18 to 30, 20 to 28, 28 to 42, 32 to 48, 36 to 54, 45 to 60, 27 to 45
                    )
                    val (a, b) = pairs[random.nextInt(pairs.size)]
                    val g = gcd(a, b)
                    buildIntProblem(
                        grade = 5,
                        topic = MathTopic.FACTORS_MULTIPLES,
                        question = "$a 와 $b 의 최대공약수는?",
                        answer = g,
                        hint = "$a 와 $b 를 동시에 나누어 떨어지게 하는 가장 큰 공약수를 찾아보세요!",
                        spread = 6
                    )
                } else {
                    val pairs = listOf(
                        8 to 12, 9 to 12, 10 to 15, 12 to 18, 12 to 16, 14 to 21, 15 to 20, 16 to 24
                    )
                    val (a, b) = pairs[random.nextInt(pairs.size)]
                    val lcmVal = (a * b) / gcd(a, b)
                    buildIntProblem(
                        grade = 5,
                        topic = MathTopic.FACTORS_MULTIPLES,
                        question = "$a 와 $b 의 최소공배수는?",
                        answer = lcmVal,
                        hint = "두 수의 최대공약수(${gcd(a, b)})로 나눈 몫들을 함께 곱해 보세요!",
                        spread = 12
                    )
                }
            }
            1 -> {
                // 나눗셈 포함 괄호 혼합 계산: (a + b) ÷ d + c
                val d = random.nextInt(3, 9)
                val q = random.nextInt(4, if (isBoss) 14 else 10)
                val sum = d * q
                val a = random.nextInt(5, sum - 4)
                val b = sum - a
                val c = random.nextInt(6, 25)
                val ans = q + c
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.MIXED,
                    question = "($a + $b) ÷ $d + $c = ?",
                    answer = ans,
                    hint = "괄호($a + $b = $sum) → 나눗셈($sum ÷ $d = $q) → 덧셈($q + $c) 순서로 계산해요!",
                    spread = 8
                )
            }
            2 -> {
                // 삼각형 넓이 = 밑변 × 높이 ÷ 2
                val base = random.nextInt(4, if (isBoss) 15 else 11) * 2
                val height = random.nextInt(5, if (isBoss) 18 else 14)
                val ans = (base * height) / 2
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.MULTIPLICATION,
                    question = "밑변 ${base}cm, 높이 ${height}cm인 삼각형의 넓이는 몇 cm²?",
                    answer = ans,
                    hint = "삼각형의 넓이 = (밑변 × 높이) ÷ 2 에요! (${base} × ${height} ÷ 2)",
                    spread = 14
                )
            }
            else -> {
                // 뺄셈 + 곱셈 혼합 계산: a - b × c + d
                val b = random.nextInt(4, 11)
                val c = random.nextInt(3, 9)
                val prod = b * c
                val a = prod + random.nextInt(12, 45)
                val d = random.nextInt(5, 22)
                val ans = a - prod + d
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.MIXED,
                    question = "$a - $b × $c + $d = ?",
                    answer = ans,
                    hint = "곱셈($b × $c = $prod)을 먼저 계산하고, 앞에서부터 차례대로 $a - $prod + $d 를 계산해요!",
                    spread = 10
                )
            }
        }
    }

    /** 6학년 (난이도 상향): 할인율·백분율, 2단계 방정식, 비례식, 평균 구하기 */
    private fun generateGrade6(isBoss: Boolean): MathProblem {
        return when (random.nextInt(4)) {
            0 -> {
                // 할인된 가격 계산 (예: 2400원의 25% 할인 가격)
                val discounts = listOf(10, 20, 25, 30, 40)
                val disc = discounts[random.nextInt(discounts.size)]
                val price = random.nextInt(4, if (isBoss) 16 else 11) * 200
                val ans = price - (price * disc) / 100
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.RATIO_PERCENT,
                    question = "${price}원 물건을 ${disc}% 할인하면 얼마일까요?",
                    answer = ans,
                    hint = "할인 금액은 ${price} × ${disc} ÷ 100 = ${(price * disc) / 100}원이에요. 원래 가격에서 빼보세요!",
                    spread = 200
                )
            }
            1 -> {
                // 2단계 방정식: □ × a - b = result
                val x = random.nextInt(4, if (isBoss) 18 else 14)
                val a = random.nextInt(3, 10)
                val b = random.nextInt(5, 25)
                val result = x * a - b
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.EQUATION,
                    question = "□ × $a - $b = $result 일 때, □는?",
                    answer = x,
                    hint = "거꾸로 계산해요! 먼저 $result + $b = ${result + b} 를 구하고, 이를 $a 로 나누어 보세요!",
                    spread = 5
                )
            }
            2 -> {
                // 비례식 심화: a : b = c : □
                val a = random.nextInt(3, 9)
                val b = random.nextInt(4, 12)
                val k = random.nextInt(3, if (isBoss) 11 else 8)
                val c = a * k
                val ans = b * k
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.RATIO_PERCENT,
                    question = "$a : $b = $c : □ 일 때, □는?",
                    answer = ans,
                    hint = "전항 $a 에 $k 를 곱해 $c 가 되었으니, 후항 $b 에도 똑같이 $k 를 곱해 보세요!",
                    spread = 8
                )
            }
            else -> {
                // 세 과목 평균 구하기
                val avg = random.nextInt(72, if (isBoss) 96 else 92)
                val d1 = random.nextInt(2, 10)
                val d2 = random.nextInt(2, 10)
                val s1 = avg - d1
                val s2 = avg + d2
                val s3 = avg + d1 - d2
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.DIVISION,
                    question = "점수가 ${s1}점, ${s2}점, ${s3}점일 때 평균은 몇 점?",
                    answer = avg,
                    hint = "세 점수를 모두 더한 뒤(${s1 + s2 + s3}점) 과목 수(3)로 나누어 보세요!",
                    spread = 5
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

    private fun buildHundredthsProblem(
        grade: Int,
        topic: MathTopic,
        question: String,
        answerHundredths: Int,
        hint: String
    ): MathProblem {
        val offsets = listOf(-100, -10, -2, -1, 1, 2, 10, 100, -20, 20)
        val choicesSet = linkedSetOf(answerHundredths)
        for (delta in offsets.shuffled(random)) {
            if (choicesSet.size >= 4) break
            val candidate = answerHundredths + delta
            if (candidate > 0) {
                choicesSet.add(candidate)
            }
        }
        var fallback = 5
        while (choicesSet.size < 4) {
            choicesSet.add(answerHundredths + fallback)
            fallback++
        }
        return MathProblem(
            grade = grade,
            topic = topic,
            question = question,
            choices = choicesSet.map { formatHundredths(it) }.shuffled(random),
            correctAnswer = formatHundredths(answerHundredths),
            hint = hint
        )
    }

    private fun formatHundredths(hundredths: Int): String {
        val whole = hundredths / 100
        val frac = abs(hundredths % 100)
        return String.format(Locale.US, "%d.%02d", whole, frac)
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
