package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.HeroCapeColor
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.HeroFaceAccessory
import com.mathmonsterrpg.app.model.HeroHat
import com.mathmonsterrpg.app.model.HeroSpecies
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
    fun heroBreedsNameAccessoriesAndRankingWork() {
        val defaultProgress = PlayerProgress()
        assertEquals(HeroCharacter.CAT_CHEESE, defaultProgress.selectedHero)
        assertEquals("치즈 고양이", defaultProgress.displayHeroName)
        assertEquals(6, HeroCharacter.bySpecies(HeroSpecies.CAT).size)
        assertEquals(12, HeroCharacter.bySpecies(HeroSpecies.DOG).size)
        assertEquals(4, HeroCharacter.bySpecies(HeroSpecies.RABBIT).size)
        assertEquals(14, HeroCharacter.bySpecies(HeroSpecies.SPECIAL).size)
        assertEquals(6, HeroCharacter.bySpecies(HeroSpecies.MYTHICAL).size)
        assertEquals(54, HeroCharacter.entries.size)
        assertEquals(6, GameData.heroFusionRecipes.size)
        assertEquals(HeroCharacter.DOG_SHIBA, HeroCharacter.fromId("dog_shiba"))
        assertEquals(HeroCharacter.DOG_BICHON, HeroCharacter.fromId("dog_bichon"))
        assertEquals(HeroCharacter.DOG_SAMOYED, HeroCharacter.fromId("dog_samoyed"))
        assertEquals(HeroCharacter.RABBIT_WHITE, HeroCharacter.fromId("rabbit"))
        assertEquals(HeroCharacter.SPEC_PANDA, HeroCharacter.fromId("spec_panda"))
        assertEquals(HeroCharacter.SPEC_CAPYBARA, HeroCharacter.fromId("spec_capybara"))
        assertEquals(HeroCharacter.FOOD_PIZZA_CAT, HeroCharacter.fromId("food_pizza_cat"))
        assertEquals(12, HeroCharacter.bySpecies(HeroSpecies.FOOD_MIX).size)
        assertEquals(HeroCharacter.MYTH_UNICORN, HeroCharacter.fromId("myth_unicorn"))
        assertTrue(!defaultProgress.isHeroUnlocked(HeroCharacter.MYTH_UNICORN))
        val fused = defaultProgress.copy(
            selectedHero = HeroCharacter.MYTH_UNICORN,
            unlockedMythicalHeroIds = setOf(HeroCharacter.MYTH_UNICORN.id)
        )
        assertTrue(fused.isHeroUnlocked(HeroCharacter.MYTH_UNICORN))
        assertEquals(defaultProgress.totalAttack + HeroCharacter.MYTH_UNICORN.mythicalBonusAttack, fused.totalAttack)
        assertEquals(HeroHat.NONE, defaultProgress.equippedHat)
        assertEquals(HeroHat.ANGEL_HALO, HeroHat.fromId("angel_halo"))
        assertEquals(HeroFaceAccessory.SUNGLASSES, HeroFaceAccessory.fromId("sunglasses"))
        assertEquals(HeroCapeColor.GRAY, defaultProgress.equippedCapeColor)
        assertEquals(setOf(HeroCapeColor.GRAY.id), defaultProgress.ownedCapeColorIds)
        assertTrue(defaultProgress.soundEnabled)

        val named = defaultProgress.copy(heroName = "보리", level = 3, totalCorrect = 10, bestCombo = 4)
        assertEquals("보리", named.displayHeroName)
        assertEquals(3 * 100 + 10 * 15 + 4 * 25, named.rankingScore)
    }

    @Test
    fun allTwelveSubjectGeneratorsProduceValidProblemsForAllGrades() {
        val math = MathProblemGenerator(Random(0))
        val sci = ScienceProblemGenerator(Random(1))
        val eng = EnglishProblemGenerator(Random(2))
        val hanja = HanjaProblemGenerator(Random(3))
        val ani = AnimalProblemGenerator(Random(4))
        val cap = CapitalProblemGenerator(Random(5))
        val hist = HistoryProblemGenerator(Random(6))
        val kor = KoreanProblemGenerator(Random(7))
        val idiom = IdiomProverbProblemGenerator(Random(8))
        val social = SocialProblemGenerator(Random(9))
        val arts = ArtsProblemGenerator(Random(10))
        val ethicsTech = EthicsTechProblemGenerator(Random(11))

        val seenMathTopics = mutableSetOf<com.mathmonsterrpg.app.model.MathTopic>()
        for (grade in 1..6) {
            repeat(80) {
                val mathProblem = math.generate(grade)
                seenMathTopics.add(mathProblem.topic)
                val capProblem = cap.generate(grade)
                assertTrue(
                    "Capital question must show flag on first line: ${capProblem.question}",
                    capProblem.question.contains("\n")
                )
                assertTrue(
                    "Capital hint must reveal country name: ${capProblem.hint}",
                    capProblem.hint.startsWith("이 국기는 '")
                )
                listOf(
                    mathProblem,
                    sci.generate(grade),
                    eng.generate(grade),
                    hanja.generate(grade),
                    ani.generate(grade),
                    capProblem,
                    hist.generate(grade),
                    kor.generate(grade),
                    idiom.generate(grade),
                    social.generate(grade),
                    arts.generate(grade),
                    ethicsTech.generate(grade)
                ).forEach { p ->
                    assertEquals(grade, p.grade)
                    assertEquals(4, p.choices.size)
                    assertEquals("Duplicate choice in: ${p.question} -> ${p.choices}", 4, p.choices.toSet().size)
                    assertTrue(p.correctAnswer in p.choices)
                    assertTrue(p.question.isNotBlank())
                    assertTrue(p.hint.isNotBlank())
                }
            }
        }
        assertTrue(com.mathmonsterrpg.app.model.MathTopic.WORD_PROBLEM in seenMathTopics)
        assertTrue(com.mathmonsterrpg.app.model.MathTopic.CLOCK_TIME in seenMathTopics)
        assertTrue(com.mathmonsterrpg.app.model.MathTopic.GEOMETRY in seenMathTopics)
        assertEquals(95, GameData.allMonsters.size)
        assertEquals(12, GameData.weapons.size)
        assertEquals(20, HeroHat.entries.size)
        assertEquals(15, HeroFaceAccessory.entries.size)
        assertEquals(18, HeroCapeColor.entries.size)
        assertEquals(10, com.mathmonsterrpg.app.model.EquipmentDyeColor.entries.size)
    }

    @Test
    fun levelTieredItemsAndHeroWeaponEnhancementWork() {
        val wood = GameData.weapons.first { it.id == "wood_sword" }
        val wand = GameData.weapons.first { it.id == "star_wand" }
        val mythic = GameData.weapons.first { it.id == "mythic_galaxy_sword" }
        val prism = GameData.weapons.first { it.id == "rainbow_prism_staff" }

        assertEquals(1, wood.requiredLevel)
        assertEquals(3, wand.requiredLevel)
        assertEquals(10, mythic.requiredLevel)
        assertEquals(12, prism.requiredLevel)
        assertTrue(mythic.maxEnhanceLevel > wand.maxEnhanceLevel)
        assertTrue(prism.attackPerEnhance > mythic.attackPerEnhance)

        val base = PlayerProgress(
            level = 3,
            equippedWeaponId = wand.id,
            ownedWeaponIds = setOf(wood.id, wand.id),
            equippedHat = HeroHat.STAR_BAND,
            equippedFaceAccessory = HeroFaceAccessory.SUNGLASSES
        )
        assertEquals(5, base.heroMaxHearts)
        assertEquals(wand.bonusAttack, base.effectiveWeaponAttack(wand))
        assertEquals(wand.baseEnhanceCost, base.nextEnhanceCost(wand))

        val enhanced = base.copy(
            heroEnhanceLevel = 5,
            weaponEnhancements = mapOf(wand.id to 2)
        )
        assertEquals(5, enhanced.heroMaxHearts)
        assertEquals(20, enhanced.heroEnhanceAttackBonus)
        assertEquals(wand.bonusAttack + 2 * wand.attackPerEnhance, enhanced.effectiveWeaponAttack(wand))
        assertEquals(wand.baseEnhanceCost * 3, enhanced.nextEnhanceCost(wand))
        assertEquals(
            base.totalAttack + 20 + 2 * wand.attackPerEnhance,
            enhanced.totalAttack
        )
        assertEquals(5, enhanced.copy(heroEnhanceLevel = 10).heroMaxHearts)
    }
}
