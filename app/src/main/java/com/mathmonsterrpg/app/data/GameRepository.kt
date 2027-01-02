package com.mathmonsterrpg.app.data

import android.content.Context
import com.mathmonsterrpg.app.model.HeroCapeColor
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.HeroFaceAccessory
import com.mathmonsterrpg.app.model.HeroHat
import com.mathmonsterrpg.app.model.MathTopic
import com.mathmonsterrpg.app.model.PlayerProgress
import com.mathmonsterrpg.app.model.RankingEntry
import com.mathmonsterrpg.app.model.TopicStats
import org.json.JSONArray
import org.json.JSONObject

class GameRepository(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadProgress(): PlayerProgress {
        val raw = prefs.getString(KEY_PROGRESS, null) ?: return PlayerProgress()
        return try {
            val json = JSONObject(raw)

            val ownedWeapons = mutableSetOf<String>()
            val ownedArr = json.optJSONArray("ownedWeaponIds")
            if (ownedArr != null) {
                for (i in 0 until ownedArr.length()) {
                    ownedWeapons.add(ownedArr.getString(i))
                }
            }
            if (ownedWeapons.isEmpty()) ownedWeapons.add("wood_sword")

            val defeatedMap = mutableMapOf<String, Int>()
            val defeatedObj = json.optJSONObject("defeatedMonsterCounts")
            if (defeatedObj != null) {
                val keys = defeatedObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    defeatedMap[key] = defeatedObj.optInt(key, 0)
                }
            }

            val topicStatsMap = mutableMapOf<MathTopic, TopicStats>()
            val topicObj = json.optJSONObject("topicStats")
            if (topicObj != null) {
                for (topic in MathTopic.entries) {
                    val item = topicObj.optJSONObject(topic.name)
                    if (item != null) {
                        topicStatsMap[topic] = TopicStats(
                            attempted = item.optInt("attempted", 0),
                            correct = item.optInt("correct", 0)
                        )
                    }
                }
            }

            val ownedHats = mutableSetOf<String>()
            val hatsArr = json.optJSONArray("ownedHatIds")
            if (hatsArr != null) {
                for (i in 0 until hatsArr.length()) {
                    ownedHats.add(hatsArr.getString(i))
                }
            }
            if (ownedHats.isEmpty()) ownedHats.add(HeroHat.NONE.id)

            val ownedFaces = mutableSetOf<String>()
            val facesArr = json.optJSONArray("ownedFaceAccessoryIds")
            if (facesArr != null) {
                for (i in 0 until facesArr.length()) {
                    ownedFaces.add(facesArr.getString(i))
                }
            }
            if (ownedFaces.isEmpty()) ownedFaces.add(HeroFaceAccessory.NONE.id)

            val ownedCapes = mutableSetOf<String>()
            val capesArr = json.optJSONArray("ownedCapeColorIds")
            if (capesArr != null) {
                for (i in 0 until capesArr.length()) {
                    ownedCapes.add(capesArr.getString(i))
                }
            }
            ownedCapes.add(HeroCapeColor.GRAY.id)

            val ownedWeaponDyes = mutableSetOf<String>()
            val weaponDyeArr = json.optJSONArray("ownedWeaponDyeIds")
            if (weaponDyeArr != null) {
                for (i in 0 until weaponDyeArr.length()) {
                    ownedWeaponDyes.add(weaponDyeArr.getString(i))
                }
            }
            ownedWeaponDyes.add(com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY.id)

            val ownedShieldDyes = mutableSetOf<String>()
            val shieldDyeArr = json.optJSONArray("ownedShieldDyeIds")
            if (shieldDyeArr != null) {
                for (i in 0 until shieldDyeArr.length()) {
                    ownedShieldDyes.add(shieldDyeArr.getString(i))
                }
            }
            ownedShieldDyes.add(com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY.id)

            val ownedNecklaceDyes = mutableSetOf<String>()
            val necklaceDyeArr = json.optJSONArray("ownedNecklaceDyeIds")
            if (necklaceDyeArr != null) {
                for (i in 0 until necklaceDyeArr.length()) {
                    ownedNecklaceDyes.add(necklaceDyeArr.getString(i))
                }
            }
            ownedNecklaceDyes.add(com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY.id)

            val ownedHatDyes = mutableSetOf<String>()
            val hatDyeArr = json.optJSONArray("ownedHatDyeIds")
            if (hatDyeArr != null) {
                for (i in 0 until hatDyeArr.length()) {
                    ownedHatDyes.add(hatDyeArr.getString(i))
                }
            }
            ownedHatDyes.add(com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY.id)

            val savedRankings = mutableListOf<RankingEntry>()
            val rankArr = json.optJSONArray("savedRankings")
            if (rankArr != null) {
                for (i in 0 until rankArr.length()) {
                    val r = rankArr.optJSONObject(i) ?: continue
                    savedRankings.add(
                        RankingEntry(
                            name = r.optString("name", "용사"),
                            hero = HeroCharacter.fromId(r.optString("hero", "cat")),
                            hat = HeroHat.fromId(r.optString("hat", "none")),
                            faceAccessory = HeroFaceAccessory.fromId(r.optString("faceAccessory", "none")),
                            capeColor = HeroCapeColor.fromId(r.optString("capeColor", "gray")),
                            grade = r.optInt("grade", 1),
                            level = r.optInt("level", 1),
                            score = r.optInt("score", 0),
                            accuracyPercent = r.optInt("accuracyPercent", 0)
                        )
                    )
                }
            }

            val profilesMap = mutableMapOf<String, com.mathmonsterrpg.app.model.CharacterProfile>()
            val profilesObj = json.optJSONObject("characterProfiles")
            if (profilesObj != null) {
                val keys = profilesObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val item = profilesObj.optJSONObject(key) ?: continue
                    profilesMap[key] = com.mathmonsterrpg.app.model.CharacterProfile(
                        customName = item.optString("customName", ""),
                        level = item.optInt("level", 1).coerceAtLeast(1),
                        exp = item.optInt("exp", 0).coerceAtLeast(0),
                        enhanceLevel = item.optInt("enhanceLevel", 0).coerceAtLeast(0),
                        equippedWeaponId = item.optString("equippedWeaponId", "wood_sword"),
                        equippedHat = HeroHat.fromId(item.optString("equippedHat", "none")),
                        equippedFaceAccessory = HeroFaceAccessory.fromId(item.optString("equippedFaceAccessory", "none")),
                        equippedCapeColor = HeroCapeColor.fromId(item.optString("equippedCapeColor", "gray")),
                        capeEnhanceLevel = item.optInt("capeEnhanceLevel", 0).coerceIn(0, 5),
                        weaponDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.fromId(item.optString("weaponDyeColor", "gray")),
                        shieldDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.fromId(item.optString("shieldDyeColor", "gray")),
                        necklaceDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.fromId(item.optString("necklaceDyeColor", "gray")),
                        hatDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.fromId(item.optString("hatDyeColor", "gray"))
                    )
                }
            }

            val enhancementsMap = mutableMapOf<String, Int>()
            val enhancementsObj = json.optJSONObject("weaponEnhancements")
            if (enhancementsObj != null) {
                val keys = enhancementsObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    enhancementsMap[key] = enhancementsObj.optInt(key, 0).coerceAtLeast(0)
                }
            }

            val unlockedMythicals = mutableSetOf<String>()
            val mythArr = json.optJSONArray("unlockedMythicalHeroIds")
            if (mythArr != null) {
                for (i in 0 until mythArr.length()) {
                    unlockedMythicals.add(mythArr.getString(i))
                }
            }

            val loadedCape = HeroCapeColor.fromId(json.optString("equippedCapeColor", "gray"))
            val safeCape = if (loadedCape.id in ownedCapes) loadedCape else HeroCapeColor.GRAY
            val loadedWeaponDye = com.mathmonsterrpg.app.model.EquipmentDyeColor.fromId(json.optString("weaponDyeColor", "gray"))
            val safeWeaponDye = if (loadedWeaponDye.id in ownedWeaponDyes) loadedWeaponDye else com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY
            val loadedShieldDye = com.mathmonsterrpg.app.model.EquipmentDyeColor.fromId(json.optString("shieldDyeColor", "gray"))
            val safeShieldDye = if (loadedShieldDye.id in ownedShieldDyes) loadedShieldDye else com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY
            val loadedNecklaceDye = com.mathmonsterrpg.app.model.EquipmentDyeColor.fromId(json.optString("necklaceDyeColor", "gray"))
            val safeNecklaceDye = if (loadedNecklaceDye.id in ownedNecklaceDyes) loadedNecklaceDye else com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY
            val loadedHatDye = com.mathmonsterrpg.app.model.EquipmentDyeColor.fromId(json.optString("hatDyeColor", "gray"))
            val safeHatDye = if (loadedHatDye.id in ownedHatDyes) loadedHatDye else com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY

            PlayerProgress(
                heroName = json.optString("heroName", ""),
                schoolName = json.optString("schoolName", ""),
                heroBio = json.optString("heroBio", ""),
                selectedHero = HeroCharacter.fromId(json.optString("selectedHero", "cat")),
                equippedHat = HeroHat.fromId(json.optString("equippedHat", "none")),
                ownedHatIds = ownedHats,
                equippedFaceAccessory = HeroFaceAccessory.fromId(json.optString("equippedFaceAccessory", "none")),
                ownedFaceAccessoryIds = ownedFaces,
                equippedCapeColor = safeCape,
                ownedCapeColorIds = ownedCapes,
                capeEnhanceLevel = json.optInt("capeEnhanceLevel", 0).coerceIn(0, 5),
                weaponDyeColor = safeWeaponDye,
                ownedWeaponDyeIds = ownedWeaponDyes,
                shieldDyeColor = safeShieldDye,
                ownedShieldDyeIds = ownedShieldDyes,
                necklaceDyeColor = safeNecklaceDye,
                ownedNecklaceDyeIds = ownedNecklaceDyes,
                hatDyeColor = safeHatDye,
                ownedHatDyeIds = ownedHatDyes,
                soundEnabled = json.optBoolean("soundEnabled", true),
                bgmEnabled = json.optBoolean("bgmEnabled", true),
                selectedSubject = com.mathmonsterrpg.app.model.LearningSubject.fromId(json.optString("selectedSubject", "math")),
                selectedGrade = json.optInt("selectedGrade", 1).coerceIn(1, 6),
                level = json.optInt("level", 1).coerceAtLeast(1),
                exp = json.optInt("exp", 0).coerceAtLeast(0),
                heroEnhanceLevel = json.optInt("heroEnhanceLevel", 0).coerceAtLeast(0),
                gold = json.optInt("gold", 0).coerceAtLeast(0),
                potionCount = json.optInt("potionCount", 2).coerceAtLeast(0),
                currentStage = json.optInt("currentStage", 1).coerceAtLeast(1),
                maxStageReached = json.optInt("maxStageReached", 1).coerceAtLeast(1),
                equippedWeaponId = json.optString("equippedWeaponId", "wood_sword"),
                ownedWeaponIds = ownedWeapons,
                weaponEnhancements = enhancementsMap,
                defeatedMonsterCounts = defeatedMap,
                totalSolved = json.optInt("totalSolved", 0),
                totalCorrect = json.optInt("totalCorrect", 0),
                bestCombo = json.optInt("bestCombo", 0),
                topicStats = topicStatsMap,
                dailySolvedDate = json.optString("dailySolvedDate", ""),
                dailySolvedCount = json.optInt("dailySolvedCount", 0),
                dailyCompletedToday = json.optBoolean("dailyCompletedToday", false),
                dailyStreak = json.optInt("dailyStreak", 0),
                dailyTimeLimitMinutes = json.optInt("dailyTimeLimitMinutes", 30),
                todayPlaySeconds = json.optInt("todayPlaySeconds", 0),
                lastPlayDate = json.optString("lastPlayDate", ""),
                savedRankings = savedRankings,
                characterProfiles = profilesMap,
                unlockedMythicalHeroIds = unlockedMythicals,
                coloringDrafts = buildMap {
                    val draftsObj = json.optJSONObject("coloringDrafts")
                    if (draftsObj != null) {
                        val tplKeys = draftsObj.keys()
                        while (tplKeys.hasNext()) {
                            val tplId = tplKeys.next()
                            val partObj = draftsObj.optJSONObject(tplId) ?: continue
                            val partMap = mutableMapOf<Int, Long>()
                            val pKeys = partObj.keys()
                            while (pKeys.hasNext()) {
                                val pKey = pKeys.next()
                                pKey.toIntOrNull()?.let { idx ->
                                    partMap[idx] = partObj.optLong(pKey, 0xFFF8FAFC)
                                }
                            }
                            if (partMap.isNotEmpty()) put(tplId, partMap)
                        }
                    }
                },
                savedColoringWorks = buildList {
                    val worksArr = json.optJSONArray("savedColoringWorks")
                    if (worksArr != null) {
                        for (i in 0 until worksArr.length()) {
                            val wObj = worksArr.optJSONObject(i) ?: continue
                            val partMap = mutableMapOf<Int, Long>()
                            val pObj = wObj.optJSONObject("partColorHexes")
                            if (pObj != null) {
                                val pKeys = pObj.keys()
                                while (pKeys.hasNext()) {
                                    val pKey = pKeys.next()
                                    pKey.toIntOrNull()?.let { idx ->
                                        partMap[idx] = pObj.optLong(pKey, 0xFFF8FAFC)
                                    }
                                }
                            }
                            add(
                                com.mathmonsterrpg.app.model.SavedColoringWork(
                                    id = wObj.optString("id", "work_$i"),
                                    templateId = wObj.optString("templateId", "color_cat"),
                                    partColorHexes = partMap,
                                    completedDate = wObj.optString("completedDate", "")
                                )
                            )
                        }
                    }
                },
                completedColoringTemplateIds = buildSet {
                    val cArr = json.optJSONArray("completedColoringTemplateIds")
                    if (cArr != null) {
                        for (i in 0 until cArr.length()) {
                            add(cArr.getString(i))
                        }
                    }
                },
                recentAnswerResults = buildList {
                    val rArr = json.optJSONArray("recentAnswerResults")
                    if (rArr != null) {
                        for (i in 0 until rArr.length()) {
                            add(rArr.optBoolean(i, false))
                        }
                    }
                }.takeLast(10),
                adaptiveDifficultyEnabled = json.optBoolean("adaptiveDifficultyEnabled", true),
                wrongNotes = buildList {
                    val wArr = json.optJSONArray("wrongNotes")
                    if (wArr != null) {
                        for (i in 0 until wArr.length()) {
                            val o = wArr.optJSONObject(i) ?: continue
                            val choicesList = buildList {
                                val cArr = o.optJSONArray("choices")
                                if (cArr != null) {
                                    for (j in 0 until cArr.length()) add(cArr.getString(j))
                                }
                            }
                            add(
                                com.mathmonsterrpg.app.model.WrongAnswerEntry(
                                    id = o.optString("id", "wn_$i"),
                                    subjectId = o.optString("subjectId", "math"),
                                    grade = o.optInt("grade", 1).coerceIn(1, 6),
                                    question = o.optString("question", ""),
                                    choices = choicesList,
                                    correctAnswer = o.optString("correctAnswer", ""),
                                    userWrongAnswer = o.optString("userWrongAnswer", ""),
                                    hint = o.optString("hint", ""),
                                    wrongDate = o.optString("wrongDate", ""),
                                    reviewCount = o.optInt("reviewCount", 0).coerceAtLeast(0),
                                    nextReviewDate = o.optString("nextReviewDate", "")
                                )
                            )
                        }
                    }
                }.filter { it.question.isNotBlank() && it.choices.isNotEmpty() },
                subjectStats = buildMap {
                    val sObj = json.optJSONObject("subjectStats")
                    if (sObj != null) {
                        val keys = sObj.keys()
                        while (keys.hasNext()) {
                            val k = keys.next()
                            val item = sObj.optJSONObject(k) ?: continue
                            put(
                                k,
                                TopicStats(
                                    attempted = item.optInt("attempted", 0),
                                    correct = item.optInt("correct", 0)
                                )
                            )
                        }
                    }
                },
                masteredWrongNoteCount = json.optInt("masteredWrongNoteCount", 0).coerceAtLeast(0),
                dailyAccuracyHistory = buildMap {
                    val hObj = json.optJSONObject("dailyAccuracyHistory")
                    if (hObj != null) {
                        val keys = hObj.keys()
                        while (keys.hasNext()) {
                            val k = keys.next()
                            val item = hObj.optJSONObject(k) ?: continue
                            put(
                                k,
                                TopicStats(
                                    attempted = item.optInt("attempted", 0),
                                    correct = item.optInt("correct", 0)
                                )
                            )
                        }
                    }
                },
                reviewReminderEnabled = json.optBoolean("reviewReminderEnabled", false)
            )
        } catch (_: Exception) {
            PlayerProgress()
        }
    }

    fun saveProgress(progress: PlayerProgress) {
        val json = JSONObject().apply {
            put("heroName", progress.heroName)
            put("schoolName", progress.schoolName)
            put("heroBio", progress.heroBio)
            put("selectedHero", progress.selectedHero.id)
            put("equippedHat", progress.equippedHat.id)
            put("ownedHatIds", JSONArray(progress.ownedHatIds.toList()))
            put("equippedFaceAccessory", progress.equippedFaceAccessory.id)
            put("ownedFaceAccessoryIds", JSONArray(progress.ownedFaceAccessoryIds.toList()))
            put("equippedCapeColor", progress.equippedCapeColor.id)
            put("ownedCapeColorIds", JSONArray(progress.ownedCapeColorIds.toList()))
            put("capeEnhanceLevel", progress.capeEnhanceLevel)
            put("weaponDyeColor", progress.weaponDyeColor.id)
            put("ownedWeaponDyeIds", JSONArray(progress.ownedWeaponDyeIds.toList()))
            put("shieldDyeColor", progress.shieldDyeColor.id)
            put("ownedShieldDyeIds", JSONArray(progress.ownedShieldDyeIds.toList()))
            put("necklaceDyeColor", progress.necklaceDyeColor.id)
            put("ownedNecklaceDyeIds", JSONArray(progress.ownedNecklaceDyeIds.toList()))
            put("hatDyeColor", progress.hatDyeColor.id)
            put("ownedHatDyeIds", JSONArray(progress.ownedHatDyeIds.toList()))
            put("soundEnabled", progress.soundEnabled)
            put("bgmEnabled", progress.bgmEnabled)
            put("selectedSubject", progress.selectedSubject.id)
            put("selectedGrade", progress.selectedGrade)
            put("level", progress.level)
            put("exp", progress.exp)
            put("heroEnhanceLevel", progress.heroEnhanceLevel)
            put("gold", progress.gold)
            put("potionCount", progress.potionCount)
            put("currentStage", progress.currentStage)
            put("maxStageReached", progress.maxStageReached)
            put("equippedWeaponId", progress.equippedWeaponId)
            put("ownedWeaponIds", JSONArray(progress.ownedWeaponIds.toList()))
            put("weaponEnhancements", JSONObject().apply {
                progress.weaponEnhancements.forEach { (id, lv) -> put(id, lv) }
            })
            put("defeatedMonsterCounts", JSONObject().apply {
                progress.defeatedMonsterCounts.forEach { (id, count) -> put(id, count) }
            })
            put("totalSolved", progress.totalSolved)
            put("totalCorrect", progress.totalCorrect)
            put("bestCombo", progress.bestCombo)
            put("topicStats", JSONObject().apply {
                progress.topicStats.forEach { (topic, stats) ->
                    put(topic.name, JSONObject().apply {
                        put("attempted", stats.attempted)
                        put("correct", stats.correct)
                    })
                }
            })
            put("dailySolvedDate", progress.dailySolvedDate)
            put("dailySolvedCount", progress.dailySolvedCount)
            put("dailyCompletedToday", progress.dailyCompletedToday)
            put("dailyStreak", progress.dailyStreak)
            put("dailyTimeLimitMinutes", progress.dailyTimeLimitMinutes)
            put("todayPlaySeconds", progress.todayPlaySeconds)
            put("lastPlayDate", progress.lastPlayDate)
            put("savedRankings", JSONArray().apply {
                progress.savedRankings.forEach { entry ->
                    put(JSONObject().apply {
                        put("name", entry.name)
                        put("hero", entry.hero.id)
                        put("hat", entry.hat.id)
                        put("faceAccessory", entry.faceAccessory.id)
                        put("capeColor", entry.capeColor.id)
                        put("grade", entry.grade)
                        put("level", entry.level)
                        put("score", entry.score)
                        put("accuracyPercent", entry.accuracyPercent)
                    })
                }
            })
            put("characterProfiles", JSONObject().apply {
                progress.characterProfiles.forEach { (heroId, profile) ->
                    put(heroId, JSONObject().apply {
                        put("customName", profile.customName)
                        put("level", profile.level)
                        put("exp", profile.exp)
                        put("enhanceLevel", profile.enhanceLevel)
                        put("equippedWeaponId", profile.equippedWeaponId)
                        put("equippedHat", profile.equippedHat.id)
                        put("equippedFaceAccessory", profile.equippedFaceAccessory.id)
                        put("equippedCapeColor", profile.equippedCapeColor.id)
                        put("capeEnhanceLevel", profile.capeEnhanceLevel)
                        put("weaponDyeColor", profile.weaponDyeColor.id)
                        put("shieldDyeColor", profile.shieldDyeColor.id)
                        put("necklaceDyeColor", profile.necklaceDyeColor.id)
                        put("hatDyeColor", profile.hatDyeColor.id)
                    })
                }
            })
            put("unlockedMythicalHeroIds", JSONArray(progress.unlockedMythicalHeroIds.toList()))
            put("coloringDrafts", JSONObject().apply {
                progress.coloringDrafts.forEach { (tplId, partMap) ->
                    put(tplId, JSONObject().apply {
                        partMap.forEach { (idx, hex) -> put(idx.toString(), hex) }
                    })
                }
            })
            put("savedColoringWorks", JSONArray().apply {
                progress.savedColoringWorks.forEach { work ->
                    put(JSONObject().apply {
                        put("id", work.id)
                        put("templateId", work.templateId)
                        put("completedDate", work.completedDate)
                        put("partColorHexes", JSONObject().apply {
                            work.partColorHexes.forEach { (idx, hex) -> put(idx.toString(), hex) }
                        })
                    })
                }
            })
            put("completedColoringTemplateIds", JSONArray(progress.completedColoringTemplateIds.toList()))
            put("recentAnswerResults", JSONArray(progress.recentAnswerResults))
            put("adaptiveDifficultyEnabled", progress.adaptiveDifficultyEnabled)
            put("wrongNotes", JSONArray().apply {
                progress.wrongNotes.forEach { wn ->
                    put(JSONObject().apply {
                        put("id", wn.id)
                        put("subjectId", wn.subjectId)
                        put("grade", wn.grade)
                        put("question", wn.question)
                        put("choices", JSONArray(wn.choices))
                        put("correctAnswer", wn.correctAnswer)
                        put("userWrongAnswer", wn.userWrongAnswer)
                        put("hint", wn.hint)
                        put("wrongDate", wn.wrongDate)
                        put("reviewCount", wn.reviewCount)
                        put("nextReviewDate", wn.nextReviewDate)
                    })
                }
            })
            put("subjectStats", JSONObject().apply {
                progress.subjectStats.forEach { (subjId, st) ->
                    put(subjId, JSONObject().apply {
                        put("attempted", st.attempted)
                        put("correct", st.correct)
                    })
                }
            })
            put("masteredWrongNoteCount", progress.masteredWrongNoteCount)
            put("dailyAccuracyHistory", JSONObject().apply {
                progress.dailyAccuracyHistory.forEach { (dateKey, st) ->
                    put(dateKey, JSONObject().apply {
                        put("attempted", st.attempted)
                        put("correct", st.correct)
                    })
                }
            })
            put("reviewReminderEnabled", progress.reviewReminderEnabled)
        }
        prefs.edit().putString(KEY_PROGRESS, json.toString()).apply()
    }

    fun resetProgress() {
        prefs.edit().remove(KEY_PROGRESS).apply()
    }

    fun loadFeedbackPosts(): List<com.mathmonsterrpg.app.model.FeedbackPost> {
        val raw = prefs.getString(KEY_FEEDBACK_POSTS, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    add(
                        com.mathmonsterrpg.app.model.FeedbackPost(
                            id = obj.optString("id", "post_$i"),
                            category = com.mathmonsterrpg.app.model.FeedbackCategory.fromId(
                                obj.optString("category", "other")
                            ),
                            author = obj.optString("author", "익명"),
                            title = obj.optString("title", ""),
                            content = obj.optString("content", ""),
                            createdDate = obj.optString("createdDate", ""),
                            isResolved = obj.optBoolean("isResolved", false)
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveFeedbackPosts(posts: List<com.mathmonsterrpg.app.model.FeedbackPost>) {
        val arr = JSONArray().apply {
            posts.forEach { post ->
                put(JSONObject().apply {
                    put("id", post.id)
                    put("category", post.category.id)
                    put("author", post.author)
                    put("title", post.title)
                    put("content", post.content)
                    put("createdDate", post.createdDate)
                    put("isResolved", post.isResolved)
                })
            }
        }
        prefs.edit().putString(KEY_FEEDBACK_POSTS, arr.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "math_monster_rpg_prefs"
        private const val KEY_PROGRESS = "player_progress_v1"
        private const val KEY_FEEDBACK_POSTS = "feedback_posts_v1"
    }
}
