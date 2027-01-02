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
        assertEquals(15, HeroCharacter.bySpecies(HeroSpecies.SPECIAL).size)
        assertEquals(6, HeroCharacter.bySpecies(HeroSpecies.MYTHICAL).size)
        assertEquals(57, HeroCharacter.entries.size)
        assertEquals(6, GameData.heroFusionRecipes.size)
        assertEquals(HeroCharacter.DOG_SHIBA, HeroCharacter.fromId("dog_shiba"))
        assertEquals(HeroCharacter.DOG_BICHON, HeroCharacter.fromId("dog_bichon"))
        assertEquals(HeroCharacter.DOG_SAMOYED, HeroCharacter.fromId("dog_samoyed"))
        assertEquals(HeroCharacter.RABBIT_WHITE, HeroCharacter.fromId("rabbit"))
        assertEquals(HeroCharacter.SPEC_PANDA, HeroCharacter.fromId("spec_panda"))
        assertEquals(HeroCharacter.SPEC_CAPYBARA, HeroCharacter.fromId("spec_capybara"))
        assertEquals(HeroCharacter.SPEC_FLYING_SQUIRREL, HeroCharacter.fromId("spec_flying_squirrel"))
        assertEquals(HeroCharacter.FOOD_PIZZA_CAT, HeroCharacter.fromId("food_pizza_cat"))
        assertEquals(HeroCharacter.FOOD_MANDU, HeroCharacter.fromId("food_mandu"))
        assertEquals(HeroCharacter.FOOD_MANDU_SQUIRREL, HeroCharacter.fromId("food_mandu_squirrel"))
        assertEquals(14, HeroCharacter.bySpecies(HeroSpecies.FOOD_MIX).size)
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

    @Test
    fun allCustomizationIdsAndDyeBonusesWorkCleanly() {
        // Every hero, hat, face, cape, dye, and subject must have a unique id and O(1) round-trip
        assertEquals(HeroCharacter.entries.size, HeroCharacter.entries.map { it.id }.toSet().size)
        assertEquals(HeroHat.entries.size, HeroHat.entries.map { it.id }.toSet().size)
        assertEquals(HeroFaceAccessory.entries.size, HeroFaceAccessory.entries.map { it.id }.toSet().size)
        assertEquals(HeroCapeColor.entries.size, HeroCapeColor.entries.map { it.id }.toSet().size)
        assertEquals(
            com.mathmonsterrpg.app.model.EquipmentDyeColor.entries.size,
            com.mathmonsterrpg.app.model.EquipmentDyeColor.entries.map { it.id }.toSet().size
        )
        HeroCharacter.entries.forEach { assertEquals(it, HeroCharacter.fromId(it.id)) }
        HeroCapeColor.entries.forEach { assertEquals(it, HeroCapeColor.fromId(it.id)) }
        com.mathmonsterrpg.app.model.EquipmentDyeColor.entries.forEach {
            assertEquals(it, com.mathmonsterrpg.app.model.EquipmentDyeColor.fromId(it.id))
        }

        // Verify cape enhance & 4-part dye bonuses add cleanly to totalAttack
        val base = PlayerProgress()
        val rainbow = base.copy(
            equippedCapeColor = HeroCapeColor.RAINBOW,
            capeEnhanceLevel = 3,
            weaponDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.GOLD,
            shieldDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.CRIMSON,
            necklaceDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.AMETHYST,
            hatDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.RAINBOW
        )
        val expectedBonus = HeroCapeColor.RAINBOW.bonusAttack +
            (3 * 2) +
            com.mathmonsterrpg.app.model.EquipmentDyeColor.GOLD.bonusAttack +
            com.mathmonsterrpg.app.model.EquipmentDyeColor.CRIMSON.bonusAttack +
            com.mathmonsterrpg.app.model.EquipmentDyeColor.AMETHYST.bonusAttack +
            com.mathmonsterrpg.app.model.EquipmentDyeColor.RAINBOW.bonusAttack
        assertEquals(base.totalAttack + expectedBonus, rainbow.totalAttack)

        // Verify HeroReactions.nextRandom never repeats immediately across 100 taps
        var prev = 0
        repeat(100) {
            val next = com.mathmonsterrpg.app.ui.components.HeroReactions.nextRandom(prev)
            assertTrue(next in 0 until com.mathmonsterrpg.app.ui.components.HeroReactions.COUNT)
            assertTrue(next != prev)
            prev = next
        }
    }

    @Test
    fun playerProfileSchoolAndBioFieldsWork() {
        val defaultProgress = PlayerProgress()
        assertEquals("default schoolName should be blank", "", defaultProgress.schoolName)
        assertEquals("default heroBio should be blank", "", defaultProgress.heroBio)
        assertEquals("default accuracy should be 0", 0, defaultProgress.overallAccuracyPercent)

        val profiled = defaultProgress.copy(
            heroName = "하늘용사",
            schoolName = "서울하늘초등학교",
            heroBio = "수학과 과학을 좋아해요!",
            totalSolved = 20,
            totalCorrect = 17
        )
        assertEquals("displayHeroName mismatch", "하늘용사", profiled.displayHeroName)
        assertEquals("schoolName mismatch", "서울하늘초등학교", profiled.schoolName)
        assertEquals("heroBio mismatch", "수학과 과학을 좋아해요!", profiled.heroBio)
        assertEquals("accuracy mismatch for 17/20", 85, profiled.overallAccuracyPercent)
    }

    @Test
    fun dailyPlayTimeLimitEdgeCasesWork() {
        val defaultProgress = PlayerProgress()
        assertTrue("default progress must not hit time limit", !defaultProgress.isTimeLimitReached)

        val exactBoundary = defaultProgress.copy(dailyTimeLimitMinutes = 30, todayPlaySeconds = 1800)
        assertTrue("30 minutes (1800s) should hit 30-min limit", exactBoundary.isTimeLimitReached)

        val oneSecondBelow = defaultProgress.copy(dailyTimeLimitMinutes = 30, todayPlaySeconds = 1799)
        assertTrue("1799s should remain under 30-min limit", !oneSecondBelow.isTimeLimitReached)

        val unlimited = defaultProgress.copy(dailyTimeLimitMinutes = 0, todayPlaySeconds = 99999)
        assertTrue("0 minutes must mean unlimited play time", !unlimited.isTimeLimitReached)
    }

    @Test
    fun allTwelveSubjectsHaveValidMonstersAndStageScaling() {
        com.mathmonsterrpg.app.model.LearningSubject.entries.forEach { subject ->
            val normals = GameData.normalMonstersFor(subject)
            val bosses = GameData.bossMonstersFor(subject)
            assertTrue("subject=${subject.name} must have normal monsters", normals.isNotEmpty())
            assertTrue("subject=${subject.name} must have boss monsters", bosses.isNotEmpty())
            for (stage in 1..30) {
                val m = GameData.monsterForStage(stage, subject)
                assertEquals("subject=${subject.name}, stage=$stage boss flag mismatch", stage % 5 == 0, m.isBoss)
                val hp = GameData.scaledHpForStage(m, stage, playerLevel = 1)
                assertTrue("subject=${subject.name}, stage=$stage scaled HP must be positive ($hp)", hp > 0)
            }
        }
    }

    @Test
    fun monsterReactionsAreNonBlankAndNeverImmediatelyRepeat() {
        var prevMonsterAction = 0
        repeat(80) { step ->
            val next = com.mathmonsterrpg.app.ui.components.MonsterReactions.nextRandom(prevMonsterAction)
            assertTrue(
                "step=$step action=$next out of range",
                next in 0 until com.mathmonsterrpg.app.ui.components.MonsterReactions.COUNT
            )
            assertTrue("step=$step action repeated ($next == $prevMonsterAction)", next != prevMonsterAction)
            val msg = com.mathmonsterrpg.app.ui.components.MonsterReactions.message(next, "슬라임")
            assertTrue("action=$next message must not be blank", msg.isNotBlank())
            prevMonsterAction = next
        }
    }

    @Test
    fun midnightRolloverSyncPreservesOrResetsStreakWithoutDoubleIncrement() {
        // Case 1: Same day -> keeps play time, daily count, and streak untouched
        val sameDay = PlayerProgress(
            lastPlayDate = "2027-01-01",
            todayPlaySeconds = 300,
            dailySolvedDate = "2027-01-01",
            dailySolvedCount = 10,
            dailyCompletedToday = true,
            dailyStreak = 4
        )
        val afterSameDay = com.mathmonsterrpg.app.viewmodel.GameViewModel.syncDateFieldsForDate(
            sameDay, today = "2027-01-01", yesterday = "2026-12-31"
        )
        assertEquals("same-day streak must not change", 4, afterSameDay.dailyStreak)
        assertEquals("same-day play seconds must not reset", 300, afterSameDay.todayPlaySeconds)
        assertTrue("same-day completion must remain true", afterSameDay.dailyCompletedToday)

        // Case 2: Next day after completing yesterday -> keeps streak (no double increment!), resets daily counters
        val afterMidnight = com.mathmonsterrpg.app.viewmodel.GameViewModel.syncDateFieldsForDate(
            sameDay, today = "2027-01-02", yesterday = "2027-01-01"
        )
        assertEquals("midnight rollover must preserve streak without incrementing", 4, afterMidnight.dailyStreak)
        assertEquals("midnight rollover must reset play seconds", 0, afterMidnight.todayPlaySeconds)
        assertEquals("midnight rollover must reset dailySolvedCount", 0, afterMidnight.dailySolvedCount)
        assertTrue("midnight rollover must reset dailyCompletedToday", !afterMidnight.dailyCompletedToday)

        // Case 3: Skipped a day -> streak resets to 0
        val afterGap = com.mathmonsterrpg.app.viewmodel.GameViewModel.syncDateFieldsForDate(
            sameDay, today = "2027-01-03", yesterday = "2027-01-02"
        )
        assertEquals("gap of 2+ days must reset streak to 0", 0, afterGap.dailyStreak)
    }

    @Test
    fun coloringBookTemplatesAndHitTestAreValid() {
        val templates = com.mathmonsterrpg.app.model.ColoringTemplate.entries
        assertEquals("Should have 8 coloring templates", 8, templates.size)
        val charCount = templates.count { it.category == com.mathmonsterrpg.app.model.ColoringCategory.CHARACTER }
        val natureCount = templates.count { it.category == com.mathmonsterrpg.app.model.ColoringCategory.NATURE }
        assertEquals("Should have 4 character templates", 4, charCount)
        assertEquals("Should have 4 nature templates", 4, natureCount)

        templates.forEach { tpl ->
            assertEquals("template=${tpl.id} must have 6 colorable parts", 6, tpl.partNames.size)
            assertTrue("template=${tpl.id} cryId must not be blank", tpl.cryId.isNotBlank())
            assertTrue("template=${tpl.id} crySpeech must not be blank", tpl.crySpeech.isNotBlank())
            for (ix in 0..10) {
                for (iy in 0..10) {
                    val part = com.mathmonsterrpg.app.ui.screens.hitTestColoringPart(tpl, ix / 10f, iy / 10f)
                    assertTrue(
                        "template=${tpl.id} hitTest($ix,$iy) returned out-of-range $part",
                        part in 0 until tpl.partNames.size
                    )
                }
            }
        }
    }

    @Test
    fun coloringProgressPercentCalculatesAccuratelyFrom0To100() {
        assertEquals("0/6 must be 0%", 0, com.mathmonsterrpg.app.ui.screens.coloringProgressPercent(0, 6))
        assertEquals("3/6 must be 50%", 50, com.mathmonsterrpg.app.ui.screens.coloringProgressPercent(3, 6))
        assertEquals("4/6 must be 66%", 66, com.mathmonsterrpg.app.ui.screens.coloringProgressPercent(4, 6))
        assertEquals("5/6 must be 83%", 83, com.mathmonsterrpg.app.ui.screens.coloringProgressPercent(5, 6))
        assertEquals("6/6 must be 100%", 100, com.mathmonsterrpg.app.ui.screens.coloringProgressPercent(6, 6))
        assertEquals("over-counted must clamp to 100%", 100, com.mathmonsterrpg.app.ui.screens.coloringProgressPercent(9, 6))
        assertEquals("0 totalParts must return 0%", 0, com.mathmonsterrpg.app.ui.screens.coloringProgressPercent(2, 0))
    }

    @Test
    fun coloringMinPartsThresholdAllowsEarlyCompletionWithoutStress() {
        assertEquals("6-part template requires 5 parts (83%+)", 5, com.mathmonsterrpg.app.viewmodel.GameViewModel.minPartsForCompletion(6))
        assertEquals("1-part template requires 1 part", 1, com.mathmonsterrpg.app.viewmodel.GameViewModel.minPartsForCompletion(1))
    }

    @Test
    fun coloringRewardDifferentiatesFirstCompletionAndRepeat() {
        val diff = com.mathmonsterrpg.app.model.MiniGameDifficulty.NORMAL
        val first = com.mathmonsterrpg.app.viewmodel.GameViewModel.calculateColoringReward(true, diff)
        assertEquals("first gold must match difficulty", diff.goldReward, first.first)
        assertEquals("first exp must match difficulty", diff.expReward, first.second)
        assertEquals("first potion must match difficulty", diff.potionReward, first.third)

        val repeat = com.mathmonsterrpg.app.viewmodel.GameViewModel.calculateColoringReward(false, diff)
        assertEquals("repeat gold must be 15G", 15, repeat.first)
        assertEquals("repeat exp must be 10 EXP", 10, repeat.second)
        assertEquals("repeat potion must be 0", 0, repeat.third)
        assertTrue("first completion reward must exceed repeat reward", first.first > repeat.first)
    }

    @Test
    fun coloringTemplatesHaveValidEduFactsAndBonusQuizzes() {
        com.mathmonsterrpg.app.model.ColoringTemplate.entries.forEach { tpl ->
            assertTrue("template=${tpl.id} eduFact must not be blank", tpl.eduFact.isNotBlank())
            val q = tpl.bonusQuiz
            assertTrue("template=${tpl.id} quiz question must not be blank", q.question.isNotBlank())
            assertEquals("template=${tpl.id} quiz must have 3 choices", 3, q.choices.size)
            assertEquals("template=${tpl.id} quiz choices must be unique", 3, q.choices.toSet().size)
            assertTrue("template=${tpl.id} correctIndex out of range", q.correctIndex in q.choices.indices)
        }
    }

    @Test
    fun coloringTemplateFromIdRoundTripsAndFallsBackSafely() {
        com.mathmonsterrpg.app.model.ColoringTemplate.entries.forEach { tpl ->
            assertEquals("fromId mismatch for ${tpl.id}", tpl, com.mathmonsterrpg.app.model.ColoringTemplate.fromId(tpl.id))
        }
        assertEquals(
            "unknown id must fall back to CAT",
            com.mathmonsterrpg.app.model.ColoringTemplate.CAT,
            com.mathmonsterrpg.app.model.ColoringTemplate.fromId("unknown_template_xyz")
        )
    }

    @Test
    fun repeatedColoringOfSamePartDoesNotInflatePartCount() {
        val painted = mutableMapOf<Int, Long>()
        painted[0] = 0xFFEF4444
        painted[0] = 0xFFF97316
        painted[0] = 0xFF38BDF8
        assertEquals("re-painting same part index must keep count at 1", 1, painted.size)
        assertEquals("latest color must overwrite previous color", 0xFF38BDF8, painted[0])
    }

    @Test
    fun playerProgressStoresColoringDraftsAndGalleryWorksCleanly() {
        val work = com.mathmonsterrpg.app.model.SavedColoringWork(
            id = "cw_1",
            templateId = com.mathmonsterrpg.app.model.ColoringTemplate.OCEAN_REEF.id,
            partColorHexes = mapOf(0 to 0xFF3B82F6, 1 to 0xFF38BDF8, 4 to 0xFFA855F7),
            completedDate = "2027-01-02"
        )
        val p = PlayerProgress(
            coloringDrafts = mapOf("color_cat" to mapOf(0 to 0xFFF97316, 1 to 0xFFFACC15)),
            savedColoringWorks = listOf(work),
            completedColoringTemplateIds = setOf("color_ocean_reef")
        )
        assertEquals(2, p.coloringDrafts["color_cat"]?.size)
        assertEquals(1, p.savedColoringWorks.size)
        assertEquals("color_ocean_reef", p.savedColoringWorks.first().templateId)
        assertTrue("color_ocean_reef" in p.completedColoringTemplateIds)
    }

    @Test
    fun allMiniGameTypesHaveUniqueIdsAndLabels() {
        val types = com.mathmonsterrpg.app.model.MiniGameType.entries
        assertEquals("Should have 8 mini-game types", 8, types.size)
        assertEquals("Mini-game IDs must be unique", types.size, types.map { it.id }.toSet().size)
        types.forEach { t ->
            assertTrue("MiniGameType ${t.name} displayName blank", t.displayName.isNotBlank())
            assertTrue("MiniGameType ${t.name} shortDesc blank", t.shortDesc.isNotBlank())
        }
    }

    @Test
    fun dogTemplateHitTestMapsAllSixPartsAccurately() {
        val dog = com.mathmonsterrpg.app.model.ColoringTemplate.DOG
        assertEquals("left ear -> 0", 0, com.mathmonsterrpg.app.ui.screens.hitTestColoringPart(dog, 0.28f, 0.32f))
        assertEquals("face -> 1", 1, com.mathmonsterrpg.app.ui.screens.hitTestColoringPart(dog, 0.50f, 0.34f))
        assertEquals("cheeks/nose -> 2", 2, com.mathmonsterrpg.app.ui.screens.hitTestColoringPart(dog, 0.50f, 0.46f))
        assertEquals("body -> 3", 3, com.mathmonsterrpg.app.ui.screens.hitTestColoringPart(dog, 0.50f, 0.74f))
        assertEquals("tail -> 4", 4, com.mathmonsterrpg.app.ui.screens.hitTestColoringPart(dog, 0.74f, 0.66f))
        assertEquals("scarf -> 5", 5, com.mathmonsterrpg.app.ui.screens.hitTestColoringPart(dog, 0.50f, 0.58f))
    }

    @Test
    fun adaptiveDifficultyAdjustsGradeByRecentAccuracy() {
        // Fewer than 4 attempts -> keep base grade
        assertEquals(
            "fewer than 4 answers keeps base grade",
            3,
            com.mathmonsterrpg.app.viewmodel.GameViewModel.computeAdaptiveGrade(3, listOf(true, true, true), true)
        )
        // >= 85% accuracy -> +1 challenge grade (clamped at 6)
        assertEquals(
            "90% accuracy should bump grade 3 -> 4",
            4,
            com.mathmonsterrpg.app.viewmodel.GameViewModel.computeAdaptiveGrade(
                3,
                listOf(true, true, true, true, true, true, true, true, true, false),
                true
            )
        )
        assertEquals(
            "grade 6 must clamp at 6",
            6,
            com.mathmonsterrpg.app.viewmodel.GameViewModel.computeAdaptiveGrade(6, List(10) { true }, true)
        )
        // <= 45% accuracy -> -1 foundation grade (clamped at 1)
        assertEquals(
            "30% accuracy should lower grade 3 -> 2",
            2,
            com.mathmonsterrpg.app.viewmodel.GameViewModel.computeAdaptiveGrade(
                3,
                listOf(true, false, false, true, false, false, true, false, false, false),
                true
            )
        )
        assertEquals(
            "grade 1 must clamp at 1",
            1,
            com.mathmonsterrpg.app.viewmodel.GameViewModel.computeAdaptiveGrade(1, List(10) { false }, true)
        )
        // Disabled -> always keep base grade
        assertEquals(
            "disabled adaptive must keep base grade",
            3,
            com.mathmonsterrpg.app.viewmodel.GameViewModel.computeAdaptiveGrade(3, List(10) { true }, false)
        )
    }

    @Test
    fun spacedRepetitionReviewIntervalsFollow1_3_7Days() {
        assertEquals("1st review -> +1 day", 1L, com.mathmonsterrpg.app.viewmodel.GameViewModel.nextReviewDaysForCount(1))
        assertEquals("2nd review -> +3 days", 3L, com.mathmonsterrpg.app.viewmodel.GameViewModel.nextReviewDaysForCount(2))
        assertEquals("3rd+ review -> +7 days", 7L, com.mathmonsterrpg.app.viewmodel.GameViewModel.nextReviewDaysForCount(3))
    }

    @Test
    fun recommendedWeakSubjectTargetsLowestAccuracySubject() {
        val p = PlayerProgress(
            subjectStats = mapOf(
                com.mathmonsterrpg.app.model.LearningSubject.MATH.id to com.mathmonsterrpg.app.model.TopicStats(10, 9), // 90%
                com.mathmonsterrpg.app.model.LearningSubject.SCIENCE.id to com.mathmonsterrpg.app.model.TopicStats(10, 4), // 40%
                com.mathmonsterrpg.app.model.LearningSubject.ENGLISH.id to com.mathmonsterrpg.app.model.TopicStats(10, 7) // 70%
            )
        )
        assertEquals(
            "must recommend SCIENCE (40%) as weakest subject",
            com.mathmonsterrpg.app.model.LearningSubject.SCIENCE,
            p.recommendedWeakSubject
        )
    }

    @Test
    fun wrongAnswerEntryAndRecentAccuracyWorkCleanly() {
        val entry = com.mathmonsterrpg.app.model.WrongAnswerEntry(
            id = "wn_1",
            subjectId = "math",
            grade = 3,
            question = "7 × 8 = ?",
            choices = listOf("54", "56", "58", "64"),
            correctAnswer = "56",
            userWrongAnswer = "54",
            hint = "7을 8번 더해 보세요!",
            wrongDate = "2027-01-02"
        )
        val p = PlayerProgress(
            recentAnswerResults = listOf(true, true, false, true, true),
            wrongNotes = listOf(entry)
        )
        assertEquals("4/5 recent accuracy must be 80%", 80, p.recentAccuracyPercent)
        assertEquals(1, p.wrongNotes.size)
        assertEquals("56", p.wrongNotes.first().correctAnswer)
    }

    @Test
    fun pruneWrongNotesPreservesHighReviewCountEntriesOverFifo() {
        val newest = com.mathmonsterrpg.app.model.WrongAnswerEntry(
            id = "newest", subjectId = "math", grade = 3, question = "Q_new",
            choices = listOf("1", "2", "3", "4"), correctAnswer = "1",
            userWrongAnswer = "2", hint = "h", wrongDate = "2027-01-02", reviewCount = 0
        )
        val unreviewedOld = (1..50).map { i ->
            com.mathmonsterrpg.app.model.WrongAnswerEntry(
                id = "old_$i", subjectId = "math", grade = 3, question = "Q_$i",
                choices = listOf("1", "2", "3", "4"), correctAnswer = "1",
                userWrongAnswer = "2", hint = "h", wrongDate = "2027-01-01", reviewCount = 0
            )
        }
        val almostMastered = com.mathmonsterrpg.app.model.WrongAnswerEntry(
            id = "almost_mastered", subjectId = "science", grade = 4, question = "Q_master",
            choices = listOf("A", "B", "C", "D"), correctAnswer = "A",
            userWrongAnswer = "B", hint = "h", wrongDate = "2026-12-28", reviewCount = 2
        )
        // Put almostMastered at the very end (index 51) where naive FIFO would evict it!
        val combined = listOf(newest) + unreviewedOld + listOf(almostMastered)
        val pruned = com.mathmonsterrpg.app.viewmodel.GameViewModel.pruneWrongNotes(combined, maxSize = 50)

        assertEquals("pruned size must equal 50", 50, pruned.size)
        assertEquals("newest entry must always stay first", "newest", pruned.first().id)
        assertTrue(
            "2/3 reviewCount entry must be preserved over 0/3 entries",
            pruned.any { it.id == "almost_mastered" }
        )
    }

    @Test
    fun pruneWrongNotesKeepsListUntouchedWhenUnderCap() {
        val entries = (1..5).map { i ->
            com.mathmonsterrpg.app.model.WrongAnswerEntry(
                id = "e_$i", subjectId = "math", grade = 1, question = "Q$i",
                choices = listOf("1", "2"), correctAnswer = "1",
                userWrongAnswer = "2", hint = "h", wrongDate = "2027-01-02"
            )
        }
        val pruned = com.mathmonsterrpg.app.viewmodel.GameViewModel.pruneWrongNotes(entries, maxSize = 50)
        assertEquals("under-cap list must remain unchanged", entries, pruned)
    }

    @Test
    fun recordDailyAccuracyTracksRollingSevenDayWindow() {
        var history = emptyMap<String, com.mathmonsterrpg.app.model.TopicStats>()
        val days = listOf(
            "2027-01-01", "2027-01-02", "2027-01-03", "2027-01-04",
            "2027-01-05", "2027-01-06", "2027-01-07", "2027-01-08", "2027-01-09"
        )
        days.forEach { d ->
            history = com.mathmonsterrpg.app.viewmodel.GameViewModel.recordDailyAccuracy(history, d, true)
            history = com.mathmonsterrpg.app.viewmodel.GameViewModel.recordDailyAccuracy(history, d, false)
        }
        assertEquals("rolling history must keep at most 7 days", 7, history.size)
        assertTrue("oldest days must be trimmed", "2027-01-01" !in history && "2027-01-02" !in history)
        assertEquals("latest day must have 50% accuracy (1/2)", 50, history["2027-01-09"]?.accuracyPercent)
    }

    @Test
    fun adaptiveLevelLabelDescribesChallengeFoundationAndStandard() {
        val up = com.mathmonsterrpg.app.viewmodel.GameViewModel.adaptiveLevelLabel(3, 4)
        val down = com.mathmonsterrpg.app.viewmodel.GameViewModel.adaptiveLevelLabel(3, 2)
        val same = com.mathmonsterrpg.app.viewmodel.GameViewModel.adaptiveLevelLabel(3, 3)
        assertTrue("up label must mention 도전", up.contains("도전"))
        assertTrue("down label must mention 기초", down.contains("기초"))
        assertTrue("same label must mention 맞춤", same.contains("맞춤"))
    }

    @Test
    fun playerProgressMasteredCountAndReminderDefaultWork() {
        val defaultP = PlayerProgress()
        assertEquals("default masteredWrongNoteCount must be 0", 0, defaultP.masteredWrongNoteCount)
        assertTrue("default reviewReminderEnabled must be false (opt-in)", !defaultP.reviewReminderEnabled)
        assertTrue("default dailyAccuracyHistory must be empty", defaultP.dailyAccuracyHistory.isEmpty())
    }
}
