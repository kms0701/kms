package com.mathmonsterrpg.app.model

enum class MathTopic(val displayName: String) {
    ADDITION("덧셈"),
    SUBTRACTION("뺄셈"),
    MULTIPLICATION("곱셈"),
    DIVISION("나눗셈"),
    MIXED("혼합 계산"),
    DECIMALS("소수"),
    FACTORS_MULTIPLES("약수와 배수"),
    RATIO_PERCENT("비와 백분율"),
    EQUATION("방정식")
}

data class MathProblem(
    val grade: Int,
    val topic: MathTopic,
    val question: String,
    val choices: List<String>,
    val correctAnswer: String,
    val hint: String
)
