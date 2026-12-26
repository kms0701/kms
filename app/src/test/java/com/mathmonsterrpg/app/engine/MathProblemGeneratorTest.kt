package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.PlayerProgress
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class MathProblemGeneratorTest {

    @Test
    fun generatesValidFourUniqueChoicesAcrossAllGrades() {
        val generator = MathProblemGenerator(Random(42))
        for (grade in 1..6) {
            repeat(40) { idx ->
                val problem = generator.generate(grade = grade, isBoss = idx % 5 == 0)
                assertEquals("Grade mismatch", grade, problem.grade)
                assertEquals("Must have 4 choices", 4, problem.choices.size)
                assertEquals("Choices must be unique", 4, problem.choices.toSet().size)
                assertTrue(
                    "Correct answer ${problem.correctAnswer} must be in choices ${problem.choices}",
                    problem.correctAnswer in problem.choices
                )
                assertTrue("Question must not be blank", problem.question.isNotBlank())
                assertTrue("Hint must not be blank", problem.hint.isNotBlank())
            }
        }
    }

    @Test
    fun bossAppearsEveryFifthStageAndHpScalesUp() {
        val stage1 = GameData.monsterForStage(1)
        val stage5 = GameData.monsterForStage(5)
        val stage10 = GameData.monsterForStage(10)

        assertTrue(!stage1.isBoss)
        assertTrue(stage5.isBoss)
        assertTrue(stage10.isBoss)

        val hpLv1 = GameData.scaledHpForStage(stage1, stage = 1, playerLevel = 1)
        val hpLv5 = GameData.scaledHpForStage(stage1, stage = 5, playerLevel = 5)
        assertTrue("Scaled HP should increase with stage and level", hpLv5 > hpLv1)
    }

    @Test
    fun heroCharacterDefaultsToCatAndSupportsRabbit() {
        val defaultProgress = PlayerProgress()
        assertEquals(HeroCharacter.CAT, defaultProgress.selectedHero)
        assertEquals(HeroCharacter.RABBIT, HeroCharacter.fromId("rabbit"))
        assertEquals(HeroCharacter.CAT, HeroCharacter.fromId("unknown"))
        assertEquals(com.mathmonsterrpg.app.model.HeroHat.NONE, defaultProgress.equippedHat)
        assertEquals(com.mathmonsterrpg.app.model.HeroHat.CROWN, com.mathmonsterrpg.app.model.HeroHat.fromId("crown"))
        assertEquals(com.mathmonsterrpg.app.model.HeroCapeColor.INDIGO, defaultProgress.equippedCapeColor)
        assertTrue(defaultProgress.soundEnabled)
    }
}
