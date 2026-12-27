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
        val roll = random.nextInt(100)
        if (roll < 45) {
            return generateWordProblem(safeGrade, isBoss)
        }
        if (roll < 57) {
            return generateClockProblem(safeGrade)
        }
        if (roll < 70) {
            return generateGeometryProblem(safeGrade)
        }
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

    // ===== 서술형 문장제 (1~6학년, 학년별 6유형 · 총 36개 서술형 엔진) =====
    private fun generateWordProblem(grade: Int, isBoss: Boolean): MathProblem = when (grade) {
        1 -> when (random.nextInt(6)) {
            0 -> {
                val a = random.nextInt(3, 10)
                val b = random.nextInt(2, 9)
                buildIntProblem(
                    grade = 1,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "민수는 사과를 ${a}개 가지고 있었습니다. 친구가 ${b}개를 더 주었다면 모두 몇 개일까요?",
                    answer = a + b,
                    hint = "더 받았으니 덧셈이에요! $a + $b 를 계산해 보세요.",
                    spread = 3
                )
            }
            1 -> {
                val b = random.nextInt(2, 8)
                val ans = random.nextInt(2, 9)
                val a = b + ans
                buildIntProblem(
                    grade = 1,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "나무에 새가 ${a}마리 앉아 있다가 ${b}마리가 날아갔습니다. 남은 새는 몇 마리일까요?",
                    answer = ans,
                    hint = "날아간 만큼 빼면 돼요! $a - $b 를 계산해 보세요.",
                    spread = 3
                )
            }
            2 -> {
                val a = random.nextInt(2, 6)
                val b = random.nextInt(2, 6)
                val c = random.nextInt(2, 6)
                buildIntProblem(
                    grade = 1,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "지우는 딸기 사탕 ${a}개, 포도 사탕 ${b}개, 사과 사탕 ${c}개를 모았습니다. 사탕은 모두 몇 개일까요?",
                    answer = a + b + c,
                    hint = "세 수를 차례대로 더해요! ($a + $b) + $c",
                    spread = 3
                )
            }
            3 -> {
                val small = random.nextInt(3, 9)
                val diff = random.nextInt(2, 7)
                val big = small + diff
                buildIntProblem(
                    grade = 1,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "하늘이는 구슬 ${big}개, 바다이는 구슬 ${small}개를 가지고 있습니다. 하늘이가 바다이보다 몇 개 더 많이 가지고 있을까요?",
                    answer = diff,
                    hint = "얼마나 더 많은지 비교할 때는 큰 수에서 작은 수를 빼요! $big - $small",
                    spread = 3
                )
            }
            4 -> {
                val front = random.nextInt(2, 7)
                val back = random.nextInt(2, 7)
                val total = front + 1 + back
                buildIntProblem(
                    grade = 1,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "줄넘기 줄을 섰는데 서준이 앞에 ${front}명, 서준이 뒤에 ${back}명이 서 있습니다. 서준이를 포함해 모두 몇 명일까요?",
                    answer = total,
                    hint = "서준이 자신(1명)도 꼭 포함해야 해요! $front + 1 + $back",
                    spread = 3
                )
            }
            else -> {
                val start = random.nextInt(10, 16)
                val used = random.nextInt(3, 7)
                val got = random.nextInt(2, 6)
                buildIntProblem(
                    grade = 1,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "책상 위에 연필이 ${start}자루 있었는데 ${used}자루를 친구에게 빌려주고 ${got}자루를 새로 샀습니다. 지금 연필은 몇 자루일까요?",
                    answer = start - used + got,
                    hint = "빌려준 만큼 빼고 새로 산 만큼 더해요! ($start - $used) + $got",
                    spread = 3
                )
            }
        }
        2 -> when (random.nextInt(6)) {
            0 -> {
                val boxes = random.nextInt(3, 9)
                val perBox = random.nextInt(3, 9)
                buildIntProblem(
                    grade = 2,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "한 상자에 귤이 ${perBox}개씩 들어 있습니다. ${boxes}상자에는 귤이 모두 몇 개 있을까요?",
                    answer = boxes * perBox,
                    hint = "${perBox}개씩 ${boxes}묶음이므로 곱셈($perBox × $boxes)으로 풀어요!",
                    spread = 5
                )
            }
            1 -> {
                val a = random.nextInt(18, 48)
                val b = random.nextInt(12, 35)
                buildIntProblem(
                    grade = 2,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "버스에 ${a}명이 타고 있었습니다. 다음 정류장에서 ${b}명이 더 탔다면 모두 몇 명일까요?",
                    answer = a + b,
                    hint = "처음 사람 수($a)와 새로 탄 사람 수($b)를 더해 보세요!",
                    spread = 6
                )
            }
            2 -> {
                val b = random.nextInt(14, 34)
                val ans = random.nextInt(12, 38)
                val a = b + ans
                buildIntProblem(
                    grade = 2,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "색종이가 ${a}장 있었는데 종이접기를 하며 ${b}장을 썼습니다. 남은 색종이는 몇 장일까요?",
                    answer = ans,
                    hint = "전체 $a 장에서 사용한 $b 장을 빼면 돼요!",
                    spread = 6
                )
            }
            3 -> {
                val lenA = random.nextInt(15, 45)
                val lenB = random.nextInt(12, 38)
                val overlap = random.nextInt(3, 8)
                buildIntProblem(
                    grade = 2,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "길이가 ${lenA}cm인 색테이프와 ${lenB}cm인 색테이프를 ${overlap}cm 겹쳐서 길게 이어 붙였습니다. 전체 길이는 몇 cm일까요?",
                    answer = lenA + lenB - overlap,
                    hint = "두 테이프 길이를 더한 뒤 겹친 부분을 한 번 빼요! ($lenA + $lenB) - $overlap",
                    spread = 6
                )
            }
            4 -> {
                val packs = random.nextInt(3, 8)
                val each = random.nextInt(4, 9)
                val eaten = random.nextInt(3, 10)
                buildIntProblem(
                    grade = 2,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "쿠키가 한 봉지에 ${each}개씩 들어 있는 것을 ${packs}봉지 샀습니다. 그중 ${eaten}개를 먹었다면 남은 쿠키는 몇 개일까요?",
                    answer = packs * each - eaten,
                    hint = "먼저 전체 쿠키 수($each × $packs)를 구한 뒤 먹은 ${eaten}개를 빼세요!",
                    spread = 6
                )
            }
            else -> {
                val base = random.nextInt(4, 10)
                val mult = random.nextInt(3, 8)
                buildIntProblem(
                    grade = 2,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "수진이는 스티커를 ${base}장 가지고 있고, 언니는 수진이의 ${mult}배만큼 가지고 있습니다. 언니가 가진 스티커는 몇 장일까요?",
                    answer = base * mult,
                    hint = "'몇 배'는 곱셈이에요! $base × $mult 를 계산해 보세요.",
                    spread = 5
                )
            }
        }
        3 -> when (random.nextInt(6)) {
            0 -> {
                val kids = random.nextInt(4, 10)
                val each = random.nextInt(5, 14)
                val total = kids * each
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "사탕 ${total}개를 친구 ${kids}명에게 똑같이 나누어 주려고 합니다. 한 명당 몇 개씩 받을까요?",
                    answer = each,
                    hint = "똑같이 나누어 주므로 나눗셈($total ÷ $kids)으로 구해요!",
                    spread = 4
                )
            }
            1 -> {
                val price = random.nextInt(12, 35) * 10
                val count = random.nextInt(3, 8)
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "한 자루에 ${price}원인 연필을 ${count}자루 샀습니다. 모두 얼마를 내야 할까요? (원)",
                    answer = price * count,
                    hint = "연필 1자루 가격($price) × 개수($count)를 계산해 보세요!",
                    spread = 50
                )
            }
            2 -> {
                val denom = listOf(4, 5, 6, 8)[random.nextInt(4)]
                val unit = random.nextInt(3, 8)
                val total = denom * unit
                val numer = random.nextInt(2, denom)
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "구슬 ${total}개 중에서 전체의 ${numer}/${denom}만큼을 동생에게 주었습니다. 동생에게 준 구슬은 몇 개일까요?",
                    answer = unit * numer,
                    hint = "$total 개를 $denom 묶음으로 나누면 한 묶음이 $unit 개예요. 그중 $numer 묶음을 구해요!",
                    spread = 5
                )
            }
            3 -> {
                val perBox = random.nextInt(5, 9)
                val fullBoxes = random.nextInt(4, 9)
                val rem = random.nextInt(1, perBox)
                val total = perBox * fullBoxes + rem
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "빵 ${total}개를 한 상자에 ${perBox}개씩 모두 담으려고 합니다. 빵을 남기지 않고 다 담으려면 상자는 최소 몇 개 필요할까요?",
                    answer = fullBoxes + 1,
                    hint = "$total ÷ $perBox = 몫 $fullBoxes, 나머지 $rem 이에요! 남은 ${rem}개를 담을 상자 1개가 더 필요해요!",
                    spread = 3
                )
            }
            4 -> {
                val price = random.nextInt(4, 9) * 100
                val count = random.nextInt(3, 6)
                val paid = 5000
                val ans = paid - price * count
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "한 권에 ${price}원인 공책을 ${count}권 사고 5000원을 냈습니다. 거스름돈은 얼마일까요? (원)",
                    answer = ans,
                    hint = "먼저 공책 값(${price} × ${count} = ${price * count}원)을 구한 뒤 5000원에서 빼요!",
                    spread = 200
                )
            }
            else -> {
                val meters = random.nextInt(2, 6)
                val extraCm = random.nextInt(15, 85)
                val cutCm = random.nextInt(40, 120)
                val totalCm = meters * 100 + extraCm
                buildIntProblem(
                    grade = 3,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "길이가 ${meters}m ${extraCm}cm인 끈에서 ${cutCm}cm를 잘라 썼습니다. 남은 끈의 길이는 몇 cm일까요?",
                    answer = totalCm - cutCm,
                    hint = "1m = 100cm이므로 ${meters}m ${extraCm}cm = ${totalCm}cm예요! 여기서 ${cutCm}cm를 빼세요.",
                    spread = 25
                )
            }
        }
        4 -> when (random.nextInt(6)) {
            0 -> {
                val start = random.nextInt(40, 85)
                val off = random.nextInt(12, 28)
                val on = random.nextInt(10, 25)
                val ans = start - off + on
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "기차에 승객 ${start}명이 타고 있었습니다. 첫 역에서 ${off}명이 내리고 ${on}명이 탔다면 지금 승객은 몇 명일까요?",
                    answer = ans,
                    hint = "차례대로 계산해요! ($start - $off) + $on",
                    spread = 6
                )
            }
            1 -> {
                val rows = random.nextInt(12, 24)
                val cols = random.nextInt(11, 19)
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "강당에 의자가 한 줄에 ${cols}개씩 ${rows}줄 놓여 있습니다. 의자는 모두 몇 개일까요?",
                    answer = rows * cols,
                    hint = "한 줄 의자 수($cols) × 줄 수($rows)를 곱해 보세요!",
                    spread = 15
                )
            }
            2 -> {
                val aH = random.nextInt(145, 365)
                val bH = random.nextInt(125, 285)
                buildHundredthsProblem(
                    grade = 4,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "물통 A에 물이 ${formatHundredths(aH)}L, 물통 B에 물이 ${formatHundredths(bH)}L 들어 있습니다. 두 물통의 물을 합하면 모두 몇 L일까요?",
                    answerHundredths = aH + bH,
                    hint = "소수점 자리를 나란히 맞추고 ${formatHundredths(aH)} + ${formatHundredths(bH)} 를 계산해요!"
                )
            }
            3 -> {
                val penPrice = random.nextInt(5, 9) * 100
                val penCnt = random.nextInt(2, 5)
                val bookPrice = random.nextInt(12, 20) * 100
                val bookCnt = random.nextInt(2, 4)
                val paid = 10000
                val cost = penPrice * penCnt + bookPrice * bookCnt
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "${penPrice}원짜리 볼펜 ${penCnt}자루와 ${bookPrice}원짜리 공책 ${bookCnt}권을 사고 10000원을 냈습니다. 거스름돈은 얼마일까요? (원)",
                    answer = paid - cost,
                    hint = "볼펜 값(${penPrice * penCnt}원) + 공책 값(${bookPrice * bookCnt}원)을 더한 뒤 10000원에서 빼세요!",
                    spread = 300
                )
            }
            4 -> {
                val total = random.nextInt(14, 24) * 12
                val perBox = 12
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "사과 ${total}개를 한 상자에 ${perBox}개씩 포장해 팔려고 합니다. 모두 몇 상자를 만들 수 있을까요?",
                    answer = total / perBox,
                    hint = "전체 사과 수($total) ÷ 한 상자 개수($perBox)를 계산해 보세요!",
                    spread = 5
                )
            }
            else -> {
                val first = random.nextInt(4, 10)
                val step = random.nextInt(3, 8)
                val n = random.nextInt(6, 10)
                val ans = first + step * (n - 1)
                buildIntProblem(
                    grade = 4,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "민호는 첫째 날에 책을 ${first}쪽 읽고, 둘째 날부터는 매일 전날보다 ${step}쪽씩 더 읽었습니다. ${n}째 날에는 몇 쪽을 읽었을까요?",
                    answer = ans,
                    hint = "${step}쪽씩 ${n - 1}번 늘어나므로 $first + ($step × ${n - 1}) 을 계산해요!",
                    spread = 6
                )
            }
        }
        5 -> when (random.nextInt(6)) {
            0 -> {
                val a = random.nextInt(3, 9)
                val b = random.nextInt(4, 12)
                val extra = random.nextInt(5, 25)
                val ans = a * b + extra
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "지수는 구슬을 한 봉지에 ${a}개씩 ${b}봉지 사고, 낱개로 ${extra}개를 더 받았습니다. 구슬은 모두 몇 개일까요?",
                    answer = ans,
                    hint = "곱셈을 먼저 계산한 뒤 낱개를 더해요! ($a × $b) + $extra",
                    spread = 6
                )
            }
            1 -> {
                val avg = random.nextInt(80, 95)
                val s1 = avg - 4
                val s2 = avg + 2
                val s3 = avg + 2
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "민지의 수학 시험 점수가 1회 ${s1}점, 2회 ${s2}점, 3회 ${s3}점일 때, 세 번의 평균 점수는 몇 점일까요?",
                    answer = avg,
                    hint = "세 점수를 모두 더한 뒤 3으로 나누면 평균이 돼요!",
                    spread = 3
                )
            }
            2 -> {
                val g = listOf(4, 6, 8, 9, 12)[random.nextInt(5)]
                val a = g * 2
                val b = g * 3
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "연필 ${a}자루와 지우개 ${b}개를 남김없이 최대한 많은 학생들에게 똑같이 나누어 주려고 합니다. 최대 몇 명에게 나누어 줄 수 있을까요?",
                    answer = g,
                    hint = "$a 와 $b 의 최대공약수를 구하면 나누어 줄 수 있는 최대 학생 수가 나와요!",
                    spread = 4
                )
            }
            3 -> {
                val pair = listOf(4 to 6, 6 to 8, 6 to 9, 8 to 12, 9 to 12, 10 to 15)[random.nextInt(6)]
                val lcm = (pair.first * pair.second) / gcd(pair.first, pair.second)
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "A 버스는 ${pair.first}분마다, B 버스는 ${pair.second}분마다 출발합니다. 오전 9시에 두 버스가 동시에 출발했다면 몇 분 뒤에 다시 동시에 출발할까요?",
                    answer = lcm,
                    hint = "${pair.first}과 ${pair.second}의 최소공배수를 구하면 다시 만나는 시간이 나와요!",
                    spread = 6
                )
            }
            4 -> {
                val base = random.nextInt(8, 20)
                val height = random.nextInt(6, 16) * 2
                val area = (base * height) / 2
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "밑변이 ${base}m이고 높이가 ${height}m인 삼각형 모양의 꽃밭을 만들었습니다. 이 꽃밭의 넓이는 몇 m²일까요?",
                    answer = area,
                    hint = "삼각형의 넓이 = (밑변 × 높이) ÷ 2 = ($base × $height) ÷ 2 예요!",
                    spread = 15
                )
            }
            else -> {
                val w = random.nextInt(4, 10)
                val d = random.nextInt(3, 8)
                val h = random.nextInt(3, 8)
                val edgeSum = (w + d + h) * 4
                buildIntProblem(
                    grade = 5,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "가로 ${w}cm, 세로 ${d}cm, 높이 ${h}cm인 직육면체 모양의 선물 상자가 있습니다. 이 상자의 모든 모서리 길이의 합은 몇 cm일까요?",
                    answer = edgeSum,
                    hint = "직육면체는 가로·세로·높이가 각각 4개씩 있으므로 ($w + $d + $h) × 4 를 계산해요!",
                    spread = 12
                )
            }
        }
        else -> when (random.nextInt(6)) {
            0 -> {
                val speed = if (isBoss) random.nextInt(60, 90) else random.nextInt(40, 75)
                val hours = random.nextInt(2, 6)
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "시속 ${speed}km로 달리는 자동차가 ${hours}시간 동안 멈추지 않고 달렸습니다. 이동한 거리는 몇 km일까요?",
                    answer = speed * hours,
                    hint = "거리 = 속력 × 시간이에요! $speed × $hours 를 계산해 보세요.",
                    spread = 20
                )
            }
            1 -> {
                val price = listOf(1000, 2000, 3000, 4000, 5000)[random.nextInt(5)]
                val discount = listOf(10, 20, 25, 30)[random.nextInt(4)]
                val ans = price - (price * discount / 100)
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "정가가 ${price}원인 공책을 ${discount}% 할인하여 살 때, 지불해야 할 금액은 얼마일까요? (원)",
                    answer = ans,
                    hint = "할인 금액(${price * discount / 100}원)을 정가에서 빼거나, 정가 × ${100 - discount}%를 계산해요!",
                    spread = 100
                )
            }
            2 -> {
                val ratioA = random.nextInt(2, 6)
                val ratioB = random.nextInt(2, 6)
                val unit = random.nextInt(4, 12)
                val total = (ratioA + ratioB) * unit
                val ans = ratioA * unit
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "사탕 ${total}개를 형과 동생이 ${ratioA} : ${ratioB}의 비로 나누어 가지려고 합니다. 형이 받게 될 사탕은 몇 개일까요?",
                    answer = ans,
                    hint = "비례배분이에요! 전체 ${total}개 × ${ratioA}/(${ratioA} + ${ratioB}) 를 계산해 보세요.",
                    spread = 8
                )
            }
            3 -> {
                val x = random.nextInt(6, 22)
                val mult = random.nextInt(2, 5)
                val add = random.nextInt(4, 18)
                val result = x * mult + add
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "어떤 수에 ${mult}를 곱한 뒤 ${add}을(를) 더했더니 ${result}이(가) 되었습니다. 어떤 수는 얼마일까요?",
                    answer = x,
                    hint = "거꾸로 계산해 보세요! ($result - $add) ÷ $mult",
                    spread = 5
                )
            }
            4 -> {
                val r = random.nextInt(3, 10)
                val area = r * r * 3
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "반지름이 ${r}m인 원 모양의 호수 공원이 있습니다. 원주율을 3으로 계산할 때 이 공원의 넓이는 몇 m²일까요?",
                    answer = area,
                    hint = "원의 넓이 = 반지름 × 반지름 × 원주율 = $r × $r × 3 이에요!",
                    spread = 18
                )
            }
            else -> {
                val totalShots = listOf(20, 25, 40, 50)[random.nextInt(4)]
                val rate = listOf(40, 60, 75, 80)[random.nextInt(4)]
                val made = (totalShots * rate) / 100
                buildIntProblem(
                    grade = 6,
                    topic = MathTopic.WORD_PROBLEM,
                    question = "농구 선수가 자유투 ${totalShots}번 중 ${made}번을 성공했습니다. 이 선수의 자유투 성공률은 몇 %일까요?",
                    answer = rate,
                    hint = "백분율 = (성공 횟수 ÷ 전체 횟수) × 100 = ($made ÷ $totalShots) × 100 이에요!",
                    spread = 10
                )
            }
        }
    }

    // ===== 시계와 시간 문제 (1~6학년) =====
    private fun generateClockProblem(grade: Int): MathProblem = when (grade) {
        1 -> {
            val clockItems = listOf(
                Triple("🕒 시계 짧은바늘이 3, 긴바늘이 12를 가리키면 몇 시일까요?", "3시", listOf("12시", "3시 30분", "6시")),
                Triple("🕖 시계 짧은바늘이 7, 긴바늘이 12를 가리키면 몇 시일까요?", "7시", listOf("7시 30분", "12시", "5시")),
                Triple("🕜 시계 짧은바늘이 1과 2 사이, 긴바늘이 6을 가리키면 몇 시 몇 분일까요?", "1시 30분", listOf("1시", "2시 30분", "6시 10분")),
                Triple("🕟 시계 짧은바늘이 4와 5 사이, 긴바늘이 6을 가리키면 몇 시 몇 분일까요?", "4시 30분", listOf("4시", "5시", "6시 20분")),
                Triple("🕘 시계 짧은바늘이 9, 긴바늘이 12를 가리키면 몇 시일까요?", "9시", listOf("9시 30분", "12시 9분", "3시"))
            )
            val (q, ans, dist) = clockItems[random.nextInt(clockItems.size)]
            buildTextProblem(
                grade = 1,
                topic = MathTopic.CLOCK_TIME,
                question = q,
                correct = ans,
                distractors = dist,
                hint = "긴바늘이 12에 있으면 정각, 6에 있으면 30분이에요!"
            )
        }
        2 -> {
            val h = random.nextInt(1, 10)
            val m = listOf(10, 15, 20, 25, 35, 40)[random.nextInt(6)]
            val addM = listOf(10, 15, 20)[random.nextInt(3)]
            val totalM = m + addM
            val ansH = h + totalM / 60
            val ansM = totalM % 60
            val ansText = if (ansM == 0) "${ansH}시" else "${ansH}시 ${ansM}분"
            val d1 = "${ansH}시 ${(ansM + 10) % 60}분"
            val d2 = "${ansH + 1}시 ${ansM}분"
            val d3 = "${h}시 ${(m + 5) % 60}분"
            val distractors = listOf(d1, d2, d3, "${ansH}시 ${(ansM + 15) % 60}분").filter { it != ansText }.distinct().take(3)
            buildTextProblem(
                grade = 2,
                topic = MathTopic.CLOCK_TIME,
                question = "⏰ 지금 시각이 ${h}시 ${m}분입니다. ${addM}분 뒤에는 몇 시 몇 분일까요?",
                correct = ansText,
                distractors = distractors,
                hint = "분끼리 더해 보세요! 60분이 되면 1시간이 올라가요."
            )
        }
        3 -> {
            val startH = random.nextInt(1, 7)
            val startM = listOf(20, 30, 40, 45)[random.nextInt(4)]
            val addH = random.nextInt(1, 3)
            val addM = listOf(25, 30, 35, 40)[random.nextInt(4)]
            val sumM = startM + addM
            val resH = startH + addH + sumM / 60
            val resM = sumM % 60
            val ansText = "${resH}시 ${resM}분"
            val distractors = listOf(
                "${resH - 1}시 ${resM}분",
                "${resH}시 ${(resM + 10) % 60}분",
                "${resH + 1}시 ${resM}분",
                "${resH}시 ${(resM + 20) % 60}분"
            ).filter { it != ansText }.distinct().take(3)
            buildTextProblem(
                grade = 3,
                topic = MathTopic.CLOCK_TIME,
                question = "🕒 오후 ${startH}시 ${startM}분에 공부를 시작해 ${addH}시간 ${addM}분 동안 했습니다. 끝난 시각은?",
                correct = ansText,
                distractors = distractors,
                hint = "시와 분을 나누어 더한 뒤, 분이 60을 넘으면 1시간을 올려 주세요!"
            )
        }
        4 -> {
            val items = listOf(
                Triple("⏰ 3분 25초는 모두 몇 초일까요?", "205초", listOf("185초", "215초", "325초")),
                Triple("🕒 시계가 정확히 3시 정각을 가리킬 때, 시침과 분침이 이루는 작은 쪽 각도는?", "90°", listOf("60°", "120°", "180°")),
                Triple("🕕 시계가 정확히 6시 정각을 가리킬 때, 시침과 분침이 이루는 각도는?", "180°", listOf("90°", "120°", "150°")),
                Triple("🕑 시계가 정확히 2시 정각을 가리킬 때, 시침과 분침이 이루는 작은 쪽 각도는?", "60°", listOf("30°", "90°", "120°")),
                Triple("⏱️ 1시간 40분은 모두 몇 분일까요?", "100분", listOf("80분", "90분", "140분"))
            )
            val (q, ans, dist) = items[random.nextInt(items.size)]
            buildTextProblem(
                grade = 4,
                topic = MathTopic.CLOCK_TIME,
                question = q,
                correct = ans,
                distractors = dist,
                hint = "1분=60초, 1시간=60분이고 시계 한 칸(1시간)은 360° ÷ 12 = 30°예요!"
            )
        }
        5 -> {
            val items = listOf(
                Triple("⏱️ 오전 9시 40분부터 오전 11시 15분까지 걸린 시간은?", "1시간 35분", listOf("1시간 25분", "1시간 45분", "2시간 15분")),
                Triple("⏰ 2시간 15분 30초 + 1시간 50분 40초는 얼마일까요?", "4시간 6분 10초", listOf("3시간 5분 10초", "4시간 5분 10초", "4시간 16분 10초")),
                Triple("🕓 시계가 4시 정각을 가리킬 때, 시침과 분침이 이루는 작은 쪽 각도는?", "120°", listOf("90°", "150°", "100°")),
                Triple("⏰ 하루(24시간)의 1/4은 몇 시간일까요?", "6시간", listOf("4시간", "8시간", "12시간"))
            )
            val (q, ans, dist) = items[random.nextInt(items.size)]
            buildTextProblem(
                grade = 5,
                topic = MathTopic.CLOCK_TIME,
                question = q,
                correct = ans,
                distractors = dist,
                hint = "시간은 60진법(60초=1분, 60분=1시간)으로 받아올림·내림을 계산해요!"
            )
        }
        else -> {
            val items = listOf(
                Triple("🕒 시침은 1시간에 30° 움직입니다. 1시 30분에 시침과 분침이 이루는 작은 쪽 각도는?", "135°", listOf("120°", "150°", "105°")),
                Triple("✈️ 서울이 오후 3시일 때, 서울보다 9시간 느린 런던은 같은 날 몇 시일까요?", "오전 6시", listOf("오전 7시", "오후 12시", "오전 5시")),
                Triple("🚆 기차가 180km 거리를 2시간 30분(2.5시간) 만에 갔다면 평균 속력은 시속 몇 km일까요?", "72km", listOf("60km", "80km", "90km")),
                Triple("⏱️ 1분 동안 150m를 걷는 사람이 1.2km를 걷는 데 걸리는 시간은?", "8분", listOf("6분", "10분", "12분"))
            )
            val (q, ans, dist) = items[random.nextInt(items.size)]
            buildTextProblem(
                grade = 6,
                topic = MathTopic.CLOCK_TIME,
                question = q,
                correct = ans,
                distractors = dist,
                hint = "시간과 거리·속력 관계, 또는 시침의 1분당 이동 각도(0.5°)를 생각해 보세요!"
            )
        }
    }

    // ===== 도형 문제 (1~6학년) =====
    private fun generateGeometryProblem(grade: Int): MathProblem = when (grade) {
        1 -> {
            val items = listOf(
                Triple("🔺 뾰족한 꼭짓점이 3개 있고 곧은 선이 3개인 도형은?", "세모(삼각형)", listOf("네모(사각형)", "동그라미(원)", "오각형")),
                Triple("🟦 곧은 선 4개로 둘러싸여 있고 네 귀퉁이가 반듯한 도형은?", "네모(사각형)", listOf("세모(삼각형)", "동그라미(원)", "별 모양")),
                Triple("⭕ 뾰족한 부분이 하나도 없고 어느 쪽으로 굴려도 잘 굴러가는 모양은?", "동그라미(원)", listOf("세모(삼각형)", "네모(사각형)", "상자 모양")),
                Triple("📦 주사위처럼 네모난 면으로 둘러싸여 잘 쌓을 수 있는 입체 모양은?", "상자 모양", listOf("공 모양", "고깔 모양", "원기둥 모양"))
            )
            val (q, ans, dist) = items[random.nextInt(items.size)]
            buildTextProblem(grade = 1, topic = MathTopic.GEOMETRY, question = q, correct = ans, distractors = dist, hint = "도형의 뾰족한 부분과 선의 개수를 떠올려 보세요!")
        }
        2 -> {
            val items = listOf(
                Triple("🔺 삼각형의 변과 꼭짓점은 각각 몇 개일까요?", "변 3개, 꼭짓점 3개", listOf("변 4개, 꼭짓점 4개", "변 3개, 꼭짓점 4개", "변 5개, 꼭짓점 5개")),
                Triple("🔷 오각형에는 꼭짓점이 모두 몇 개 있을까요?", "5개", listOf("4개", "6개", "3개")),
                Triple("🟦 육각형에는 변이 모두 몇 개 있을까요?", "6개", listOf("4개", "5개", "8개")),
                Triple("📐 사각형 2개에 있는 꼭짓점은 모두 합쳐 몇 개일까요?", "8개", listOf("6개", "4개", "10개"))
            )
            val (q, ans, dist) = items[random.nextInt(items.size)]
            buildTextProblem(grade = 2, topic = MathTopic.GEOMETRY, question = q, correct = ans, distractors = dist, hint = "도형 이름 속 숫자(삼=3, 사=4, 오=5, 육=6)가 변과 꼭짓점의 개수예요!")
        }
        3 -> {
            val r = random.nextInt(4, 15)
            when (random.nextInt(3)) {
                0 -> buildIntProblem(
                    grade = 3,
                    topic = MathTopic.GEOMETRY,
                    question = "⭕ 반지름이 ${r}cm인 원의 지름은 몇 cm일까요?",
                    answer = r * 2,
                    hint = "원의 지름은 반지름의 2배예요! $r × 2",
                    spread = 4
                )
                1 -> buildTextProblem(
                    grade = 3,
                    topic = MathTopic.GEOMETRY,
                    question = "🟦 네 각이 모두 직각(90°)이고 네 변의 길이가 모두 같은 사각형은?",
                    correct = "정사각형",
                    distractors = listOf("직각삼각형", "사다리꼴", "오각형"),
                    hint = "네 변의 길이가 모두 같고 네 각이 모두 직각인 완벽한 사각형이에요!"
                )
                else -> buildTextProblem(
                    grade = 3,
                    topic = MathTopic.GEOMETRY,
                    question = "📐 직사각형에는 직각(90°)이 모두 몇 개 있을까요?",
                    correct = "4개",
                    distractors = listOf("1개", "2개", "3개"),
                    hint = "공책이나 칠판의 네 귀퉁이를 생각해 보세요!"
                )
            }
        }
        4 -> {
            when (random.nextInt(3)) {
                0 -> {
                    val a = random.nextInt(35, 75)
                    val b = random.nextInt(35, 75)
                    val ans = 180 - a - b
                    buildIntProblem(
                        grade = 4,
                        topic = MathTopic.GEOMETRY,
                        question = "🔺 삼각형의 두 각이 ${a}°와 ${b}°일 때, 나머지 한 각은 몇 도(°)일까요?",
                        answer = ans,
                        hint = "삼각형 세 각의 합은 언제나 180°예요! 180 - ($a + $b)",
                        spread = 10
                    )
                }
                1 -> buildTextProblem(
                    grade = 4,
                    topic = MathTopic.GEOMETRY,
                    question = "📐 90°보다 크고 180°보다 작은 각을 무엇이라고 할까요?",
                    correct = "둔각",
                    distractors = listOf("예각", "직각", "평각"),
                    hint = "0°~90° 사이는 예각, 90°는 직각, 90°~180° 사이는 둔각이에요!"
                )
                else -> buildTextProblem(
                    grade = 4,
                    topic = MathTopic.GEOMETRY,
                    question = "🔷 사각형 네 각의 크기의 합은 언제나 몇 도(°)일까요?",
                    correct = "360°",
                    distractors = listOf("180°", "270°", "540°"),
                    hint = "사각형은 삼각형 2개로 나눌 수 있으므로 180° × 2 = 360°예요!"
                )
            }
        }
        5 -> {
            when (random.nextInt(3)) {
                0 -> {
                    val w = random.nextInt(6, 15)
                    val h = random.nextInt(4, 12)
                    buildIntProblem(
                        grade = 5,
                        topic = MathTopic.GEOMETRY,
                        question = "🟦 가로가 ${w}cm, 세로가 ${h}cm인 직사각형의 둘레는 몇 cm일까요?",
                        answer = (w + h) * 2,
                        hint = "직사각형 둘레 = (가로 + 세로) × 2 예요!",
                        spread = 6
                    )
                }
                1 -> {
                    val base = random.nextInt(6, 16)
                    val height = random.nextInt(4, 12)
                    buildIntProblem(
                        grade = 5,
                        topic = MathTopic.GEOMETRY,
                        question = "🔷 밑변이 ${base}cm, 높이가 ${height}cm인 평행사변형의 넓이는 몇 cm²일까요?",
                        answer = base * height,
                        hint = "평행사변형의 넓이 = 밑변 × 높이예요!",
                        spread = 10
                    )
                }
                else -> buildTextProblem(
                    grade = 5,
                    topic = MathTopic.GEOMETRY,
                    question = "📦 직육면체의 면, 모서리, 꼭짓점의 개수를 바르게 짝지은 것은?",
                    correct = "면 6개, 모서리 12개, 꼭짓점 8개",
                    distractors = listOf(
                        "면 6개, 모서리 8개, 꼭짓점 12개",
                        "면 4개, 모서리 12개, 꼭짓점 8개",
                        "면 8개, 모서리 12개, 꼭짓점 6개"
                    ),
                    hint = "주사위(정육면체)를 떠올려 면·모서리·꼭짓점을 세어 보세요!"
                )
            }
        }
        else -> {
            when (random.nextInt(3)) {
                0 -> {
                    val r = random.nextInt(3, 10)
                    buildIntProblem(
                        grade = 6,
                        topic = MathTopic.GEOMETRY,
                        question = "⭕ 원주율을 3으로 계산할 때, 반지름이 ${r}cm인 원의 넓이는 몇 cm²일까요?",
                        answer = r * r * 3,
                        hint = "원의 넓이 = 반지름 × 반지름 × 원주율($r × $r × 3)이에요!",
                        spread = 9
                    )
                }
                1 -> {
                    val a = random.nextInt(3, 8)
                    val b = random.nextInt(3, 7)
                    val c = random.nextInt(2, 6)
                    buildIntProblem(
                        grade = 6,
                        topic = MathTopic.GEOMETRY,
                        question = "📦 가로 ${a}cm, 세로 ${b}cm, 높이 ${c}cm인 직육면체의 부피는 몇 cm³일까요?",
                        answer = a * b * c,
                        hint = "직육면체의 부피 = 가로 × 세로 × 높이예요!",
                        spread = 12
                    )
                }
                else -> buildTextProblem(
                    grade = 6,
                    topic = MathTopic.GEOMETRY,
                    question = "🔺 밑면이 오각형인 '오각기둥'의 모서리는 모두 몇 개일까요?",
                    correct = "15개",
                    distractors = listOf("10개", "12개", "7개"),
                    hint = "각기둥의 모서리 수 = (밑면의 변의 수) × 3 = 5 × 3 = 15개예요!"
                )
            }
        }
    }

    private fun buildTextProblem(
        grade: Int,
        topic: MathTopic,
        question: String,
        correct: String,
        distractors: List<String>,
        hint: String
    ): MathProblem {
        val uniqueChoices = (distractors.filter { it != correct }.distinct().take(3) + correct).shuffled(random)
        return MathProblem(
            grade = grade,
            topic = topic,
            question = question,
            choices = uniqueChoices,
            correctAnswer = correct,
            hint = hint
        )
    }
}
