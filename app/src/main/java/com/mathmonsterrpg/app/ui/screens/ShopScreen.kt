package com.mathmonsterrpg.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.CharacterProfile
import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.HeroCapeColor
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.HeroFaceAccessory
import com.mathmonsterrpg.app.model.HeroFusionRecipe
import com.mathmonsterrpg.app.model.HeroHat
import com.mathmonsterrpg.app.model.PlayerProgress
import com.mathmonsterrpg.app.model.Weapon
import com.mathmonsterrpg.app.ui.components.HeroAvatar
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted

@Composable
fun ShopScreen(
    progress: PlayerProgress,
    onSelectHero: (HeroCharacter) -> Unit,
    onHeroTap: (Int) -> Unit,
    onEnhanceHero: () -> String,
    onFuseMythicalHero: (HeroFusionRecipe) -> String,
    onBuyPotion: () -> String,
    onBuyOrEquipWeapon: (Weapon) -> String,
    onEnhanceWeapon: (Weapon) -> String,
    onBuyOrEquipHat: (HeroHat) -> String,
    onBuyOrEquipFaceAccessory: (HeroFaceAccessory) -> String,
    onSelectCapeColor: (HeroCapeColor) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = 무기&강화, 1 = 꾸미기, 2 = 창고·합성
    var message by remember { mutableStateOf("") }
    var equipTrigger by remember { mutableIntStateOf(0) }
    var surpriseTrigger by remember { mutableIntStateOf(0) }
    var reactionType by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Header summary card with live Hero preview + Equip Sparkle & 24 Random Dynamic Tap Reactions
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryIndigo),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                HeroAvatar(
                    hero = progress.selectedHero,
                    hat = progress.equippedHat,
                    faceAccessory = progress.equippedFaceAccessory,
                    capeColor = progress.equippedCapeColor,
                    equippedWeaponId = progress.equippedWeaponId,
                    equipEffectTrigger = equipTrigger,
                    surpriseTrigger = surpriseTrigger,
                    reactionType = reactionType,
                    size = 76.dp,
                    modifier = Modifier.clickable {
                        val nextReaction = (0 until com.mathmonsterrpg.app.ui.components.HeroReactions.COUNT)
                            .filter { it != reactionType }
                            .random()
                        reactionType = nextReaction
                        surpriseTrigger++
                        onHeroTap(nextReaction)
                        message = com.mathmonsterrpg.app.ui.components.HeroReactions.shortMessage(nextReaction)
                    }
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    val enhBadge = if (progress.heroEnhanceLevel > 0) " ⚡+${progress.heroEnhanceLevel}" else ""
                    Text(
                        text = "Lv.${progress.level} ${progress.displayHeroName}$enhBadge",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        "${progress.heroEnhanceTitle} • 공격력 ${progress.totalAttack} • ❤️${progress.heroMaxHearts}",
                        color = Color(0xFFE0E7FF),
                        fontSize = 11.sp
                    )
                }
                Text(
                    text = "💰 ${progress.gold}G",
                    color = Color(0xFFFDE68A),
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 3 Tabs: 무기 & 강화 / 꾸미기 / 창고·합성
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TabPill(
                text = "⚔️ 상점·강화",
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                modifier = Modifier.weight(1f)
            )
            TabPill(
                text = "🎀 꾸미기",
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                modifier = Modifier.weight(1f)
            )
            TabPill(
                text = "🧬 창고·합성",
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                modifier = Modifier.weight(1f)
            )
        }

        if (message.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                color = PrimaryIndigo,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        when (selectedTab) {
            0 -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Character Enhancement Card (캐릭터 강화: 공격력 +4, +5강 하트 4개, +10강 하트 5개)
                    item {
                        val isMaxHeroEnh = progress.heroEnhanceLevel >= progress.maxHeroEnhanceLevel
                        val canAffordHeroEnh = progress.gold >= progress.nextHeroEnhanceCost
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("⚡", fontSize = 30.sp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "캐릭터 강화 (${progress.displayHeroName} +${progress.heroEnhanceLevel}/${progress.maxHeroEnhanceLevel})",
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 14.sp,
                                        color = Color(0xFF92400E)
                                    )
                                    Text(
                                        text = "1강당 공격력 +4 (현재 +${progress.heroEnhanceAttackBonus}) • +5강 ❤️4 / +10강 ❤️5",
                                        fontSize = 11.sp,
                                        color = Color(0xFFB45309)
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(
                                    onClick = {
                                        message = onEnhanceHero()
                                        equipTrigger++
                                    },
                                    enabled = !isMaxHeroEnh && canAffordHeroEnh,
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isMaxHeroEnh) AccentEmerald else Color(0xFFD97706)
                                    ),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                                ) {
                                    Text(
                                        text = if (isMaxHeroEnh) "✨ MAX" else "${progress.nextHeroEnhanceCost}G",
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }

                    // Heart Potion Consumable Card
                    item {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFECFDF5)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("🧪", fontSize = 30.sp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "회복 포션 (보유 ${progress.potionCount}개)",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = TextDark
                                    )
                                    Text(
                                        text = "전투 중 하트 ❤️ 1개를 바로 회복해요!",
                                        fontSize = 12.sp,
                                        color = TextMuted
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(
                                    onClick = { message = onBuyPotion() },
                                    enabled = progress.gold >= 20,
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald)
                                ) {
                                    Text("20G", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                }
                            }
                        }
                    }

                    items(GameData.weapons, key = { it.id }) { weapon ->
                        val isOwned = weapon.id in progress.ownedWeaponIds
                        val isEquipped = weapon.id == progress.equippedWeaponId
                        val isLevelUnlocked = progress.level >= weapon.requiredLevel
                        val canAfford = progress.gold >= weapon.cost
                        val enhanceLv = progress.weaponEnhanceLevel(weapon.id)
                        val isMaxEnhance = enhanceLv >= weapon.maxEnhanceLevel
                        val enhanceCost = progress.nextEnhanceCost(weapon)
                        val canAffordEnhance = progress.gold >= enhanceCost
                        val effectiveAtk = progress.effectiveWeaponAttack(weapon)

                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = when {
                                    !isLevelUnlocked -> Color(0xFFF1F5F9)
                                    isEquipped -> Color(0xFFEEF2FF)
                                    else -> Color.White
                                }
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(weapon.iconEmoji, fontSize = 30.sp)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = if (enhanceLv > 0) "${weapon.name} +$enhanceLv" else weapon.name,
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 15.sp,
                                                color = if (isLevelUnlocked) TextDark else TextMuted
                                            )
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(8.dp))
                                                    .background(
                                                        if (isLevelUnlocked) Color(0xFFE0E7FF) else Color(0xFFFEE2E2)
                                                    )
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                            ) {
                                                Text(
                                                    text = if (isLevelUnlocked) "Lv.${weapon.requiredLevel} ${weapon.tierLabel}" else "🔒 Lv.${weapon.requiredLevel}",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isLevelUnlocked) PrimaryIndigo else Color(0xFFDC2626)
                                                )
                                            }
                                        }
                                        Text(
                                            text = "공격력 +$effectiveAtk (강화 $enhanceLv/${weapon.maxEnhanceLevel}, 1강당 +${weapon.attackPerEnhance})",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = if (isLevelUnlocked) PrimaryIndigo else TextMuted
                                        )
                                        Text(
                                            text = weapon.description,
                                            fontSize = 11.sp,
                                            color = TextMuted
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Button(
                                        onClick = {
                                            message = onBuyOrEquipWeapon(weapon)
                                            if (isLevelUnlocked) equipTrigger++
                                        },
                                        enabled = isLevelUnlocked && !isEquipped && (isOwned || canAfford),
                                        shape = RoundedCornerShape(14.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = when {
                                                !isLevelUnlocked -> Color(0xFF94A3B8)
                                                isEquipped -> AccentEmerald
                                                isOwned -> PrimaryIndigo
                                                else -> SecondaryAmber
                                            }
                                        ),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Text(
                                            text = when {
                                                !isLevelUnlocked -> "🔒 Lv.${weapon.requiredLevel}"
                                                isEquipped -> "장착중"
                                                isOwned -> "장착"
                                                else -> "${weapon.cost}G"
                                            },
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp
                                        )
                                    }
                                }

                                // Owned & Unlocked Weapon Enhancement Bar
                                if (isOwned && isLevelUnlocked) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(Color(0xFFFFFBEB))
                                            .padding(horizontal = 10.dp, vertical = 8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = if (isMaxEnhance) {
                                                    "✨ 최고 강화 달성! (+${weapon.maxEnhanceLevel} MAX)"
                                                } else {
                                                    "🔨 +${enhanceLv + 1} 강화 시 공격력 +${weapon.attackPerEnhance} 증가"
                                                },
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFFB45309)
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Button(
                                            onClick = {
                                                message = onEnhanceWeapon(weapon)
                                                equipTrigger++
                                            },
                                            enabled = !isMaxEnhance && canAffordEnhance,
                                            shape = RoundedCornerShape(12.dp),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if (isMaxEnhance) AccentEmerald else Color(0xFFD97706)
                                            ),
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                        ) {
                                            Text(
                                                text = if (isMaxEnhance) "✨ MAX" else "🔨 강화 ${enhanceCost}G",
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            1 -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Cape Color Picker (7 colors)
                    item {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "🧣 망토 색상 (7종 무료 변경)",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = TextDark
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    items(HeroCapeColor.entries, key = { it.id }) { cape ->
                                        val selected = progress.equippedCapeColor == cape
                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            modifier = Modifier.clickable {
                                                onSelectCapeColor(cape)
                                                equipTrigger++
                                                message = "${cape.displayName} 망토로 갈아입었어요!"
                                            }
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(38.dp)
                                                    .clip(CircleShape)
                                                    .background(Color(cape.colorHex))
                                                    .border(
                                                        width = if (selected) 3.dp else 1.dp,
                                                        color = if (selected) TextDark else Color.LightGray,
                                                        shape = CircleShape
                                                    )
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = cape.displayName.substringAfter(" "),
                                                fontSize = 11.sp,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                                color = if (selected) PrimaryIndigo else TextMuted
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Face Accessories Header
                    item {
                        Text(
                            text = "👓 안경 & 얼굴 꾸미기",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            color = TextDark,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    items(HeroFaceAccessory.entries, key = { "face_${it.id}" }) { face ->
                        val isOwned = face.id in progress.ownedFaceAccessoryIds
                        val isEquipped = face == progress.equippedFaceAccessory
                        val isLevelUnlocked = progress.level >= face.requiredLevel
                        val canAfford = progress.gold >= face.cost

                        AccessoryRowCard(
                            emoji = face.emoji,
                            title = face.displayName,
                            subtitle = if (face == HeroFaceAccessory.NONE) {
                                "얼굴 장식 없이 깔끔하게!"
                            } else {
                                "공격력 +${face.bonusAttack} • 캐릭터 얼굴을 귀엽게 꾸며요!"
                            },
                            requiredLevel = face.requiredLevel,
                            isLevelUnlocked = isLevelUnlocked,
                            cost = face.cost,
                            isOwned = isOwned,
                            isEquipped = isEquipped,
                            canAfford = canAfford,
                            onClick = {
                                message = onBuyOrEquipFaceAccessory(face)
                                if (isLevelUnlocked) equipTrigger++
                            }
                        )
                    }

                    // Hats Header
                    item {
                        Text(
                            text = "👑 모자 & 머리 장신구",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            color = TextDark,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }

                    items(HeroHat.entries, key = { "hat_${it.id}" }) { hat ->
                        val isOwned = hat.id in progress.ownedHatIds
                        val isEquipped = hat == progress.equippedHat
                        val isLevelUnlocked = progress.level >= hat.requiredLevel
                        val canAfford = progress.gold >= hat.cost

                        AccessoryRowCard(
                            emoji = hat.emoji,
                            title = hat.displayName,
                            subtitle = if (hat == HeroHat.NONE) {
                                "모자 없이 깔끔하게!"
                            } else {
                                "공격력 +${hat.bonusAttack} • 캐릭터 머리에 멋지게 착용해요!"
                            },
                            requiredLevel = hat.requiredLevel,
                            isLevelUnlocked = isLevelUnlocked,
                            cost = hat.cost,
                            isOwned = isOwned,
                            isEquipped = isEquipped,
                            canAfford = canAfford,
                            onClick = {
                                message = onBuyOrEquipHat(hat)
                                if (isLevelUnlocked) equipTrigger++
                            }
                        )
                    }
                }
            }

            else -> {
                // TAB 2: 🎒 개인 창고 (캐릭터별 성장 현황 + 보유 아이템 빠른 장착 창고)
                val ownedWeapons = remember(progress.ownedWeaponIds) {
                    GameData.weapons.filter { it.id in progress.ownedWeaponIds }
                }
                val ownedHats = remember(progress.ownedHatIds) {
                    HeroHat.entries.filter { it.id in progress.ownedHatIds }
                }
                val ownedFaces = remember(progress.ownedFaceAccessoryIds) {
                    HeroFaceAccessory.entries.filter { it.id in progress.ownedFaceAccessoryIds }
                }
                val roster = remember(progress.selectedHero, progress.characterProfiles, progress.unlockedMythicalHeroIds) {
                    HeroCharacter.entries
                        .filter { progress.isHeroUnlocked(it) }
                        .sortedWith(
                            compareByDescending<HeroCharacter> { it == progress.selectedHero }
                                .thenByDescending { progress.characterProfiles[it.id]?.level ?: 1 }
                                .thenByDescending { progress.characterProfiles[it.id]?.exp ?: 0 }
                        )
                }

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    // 🧬 캐릭터 합치기 → 상상속 동물 업그레이드 (6종)
                    item {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFFAF5FF)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "🧬 캐릭터 합치기 → 상상속 동물 업그레이드 (${progress.unlockedMythicalHeroIds.size}/6)",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 14.sp,
                                    color = Color(0xFF6B21A8)
                                )
                                Text(
                                    text = "두 동물 친구를 합쳐서 강력한 전설의 상상속 동물로 업그레이드하세요!",
                                    fontSize = 11.sp,
                                    color = Color(0xFF7E22CE)
                                )
                                GameData.heroFusionRecipes.forEach { recipe ->
                                    val unlocked = recipe.result.id in progress.unlockedMythicalHeroIds
                                    val isCurrent = progress.selectedHero == recipe.result
                                    val canAfford = progress.gold >= recipe.costGold
                                    Card(
                                        shape = RoundedCornerShape(14.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (unlocked) Color(0xFFF3E8FF) else Color.White
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                                ) {
                                                    HeroAvatar(hero = recipe.parentA, size = 34.dp, animate = false)
                                                    Text("+", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = Color(0xFF9333EA))
                                                    HeroAvatar(hero = recipe.parentB, size = 34.dp, animate = false)
                                                    Text("→", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = Color(0xFF9333EA))
                                                    HeroAvatar(hero = recipe.result, size = 40.dp, animate = false)
                                                }
                                                Button(
                                                    onClick = {
                                                        message = onFuseMythicalHero(recipe)
                                                        equipTrigger++
                                                    },
                                                    enabled = !isCurrent && (unlocked || canAfford),
                                                    shape = RoundedCornerShape(12.dp),
                                                    colors = ButtonDefaults.buttonColors(
                                                        containerColor = when {
                                                            isCurrent -> AccentEmerald
                                                            unlocked -> Color(0xFF7E22CE)
                                                            else -> Color(0xFF9333EA)
                                                        }
                                                    ),
                                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                                                ) {
                                                    Text(
                                                        text = when {
                                                            isCurrent -> "출전중"
                                                            unlocked -> "🦄 교대"
                                                            else -> "🧬 ${recipe.costGold}G"
                                                        },
                                                        fontSize = 11.sp,
                                                        fontWeight = FontWeight.ExtraBold
                                                    )
                                                }
                                            }
                                            Text(
                                                text = "🦄 ${recipe.result.displayName} (공격력 +${recipe.result.mythicalBonusAttack}) · ${recipe.parentA.displayName} + ${recipe.parentB.displayName}",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = TextDark
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Quick Owned Items Locker for Active Hero
                    item {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    text = "🎒 ${progress.displayHeroName}의 보유 아이템 창고",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = TextDark
                                )
                                // Owned Weapons quick row
                                Text("보유 무기 (${ownedWeapons.size}개)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextMuted)
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(ownedWeapons, key = { "inv_w_${it.id}" }) { weapon ->
                                        val eq = weapon.id == progress.equippedWeaponId
                                        val enh = progress.weaponEnhanceLevel(weapon.id)
                                        val labelName = if (enh > 0) "${weapon.name} +$enh" else weapon.name
                                        LockerChip(
                                            label = "${weapon.iconEmoji} $labelName",
                                            selected = eq,
                                            onClick = {
                                                message = onBuyOrEquipWeapon(weapon)
                                                equipTrigger++
                                            }
                                        )
                                    }
                                }
                                // Owned Hats quick row
                                Text("보유 모자 (${ownedHats.size}개)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextMuted)
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(ownedHats, key = { "inv_h_${it.id}" }) { hat ->
                                        val eq = hat == progress.equippedHat
                                        LockerChip(
                                            label = "${hat.emoji} ${hat.displayName}",
                                            selected = eq,
                                            onClick = {
                                                message = onBuyOrEquipHat(hat)
                                                equipTrigger++
                                            }
                                        )
                                    }
                                }
                                // Owned Face accessories quick row
                                Text("보유 안경·얼굴 (${ownedFaces.size}개)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextMuted)
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(ownedFaces, key = { "inv_f_${it.id}" }) { face ->
                                        val eq = face == progress.equippedFaceAccessory
                                        LockerChip(
                                            label = "${face.emoji} ${face.displayName}",
                                            selected = eq,
                                            onClick = {
                                                message = onBuyOrEquipFaceAccessory(face)
                                                equipTrigger++
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Per-Character Growth Roster Header
                    item {
                        Text(
                            text = "🐾 캐릭터별 독립 성장 & 장비 보관함",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            color = TextDark
                        )
                        Text(
                            text = "각 동물 친구마다 따로 레벨업하고 아이템을 장착해 키울 수 있어요!",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }

                    items(roster, key = { "roster_${it.id}" }) { hero ->
                        val isSelected = hero == progress.selectedHero
                        val profile = if (isSelected) {
                            CharacterProfile(
                                customName = progress.heroName,
                                level = progress.level,
                                exp = progress.exp,
                                equippedWeaponId = progress.equippedWeaponId,
                                equippedHat = progress.equippedHat,
                                equippedFaceAccessory = progress.equippedFaceAccessory,
                                equippedCapeColor = progress.equippedCapeColor
                            )
                        } else {
                            progress.characterProfiles[hero.id] ?: CharacterProfile()
                        }
                        val weaponObj = GameData.weaponById(profile.equippedWeaponId)
                        val displayName = profile.customName.ifBlank { hero.displayName }
                        val expTarget = profile.level * 50

                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) Color(0xFFEEF2FF) else Color.White
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 3.dp else 1.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                HeroAvatar(
                                    hero = hero,
                                    hat = profile.equippedHat,
                                    faceAccessory = profile.equippedFaceAccessory,
                                    capeColor = profile.equippedCapeColor,
                                    equippedWeaponId = profile.equippedWeaponId,
                                    size = 56.dp,
                                    animate = false
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Lv.${profile.level} $displayName",
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 14.sp,
                                        color = if (isSelected) PrimaryIndigo else TextDark
                                    )
                                    Text(
                                        text = "${weaponObj.iconEmoji} ${weaponObj.name} • ${profile.equippedHat.emoji} ${profile.equippedHat.displayName}",
                                        fontSize = 11.sp,
                                        color = TextMuted
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    LinearProgressIndicator(
                                        progress = { (profile.exp.toFloat() / expTarget.toFloat()).coerceIn(0f, 1f) },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(6.dp)
                                            .clip(RoundedCornerShape(3.dp)),
                                        color = SecondaryAmber,
                                        trackColor = Color(0xFFE2E8F0)
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(
                                    onClick = {
                                        onSelectHero(hero)
                                        equipTrigger++
                                        message = "🐾 $displayName(으)로 교대했어요!"
                                    },
                                    enabled = !isSelected,
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isSelected) AccentEmerald else PrimaryIndigo
                                    ),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = if (isSelected) "출전중" else "교대",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LockerChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (selected) AccentEmerald else Color(0xFFEEF2FF))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 7.dp)
    ) {
        Text(
            text = if (selected) "✓ $label" else label,
            color = if (selected) Color.White else PrimaryIndigo,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun AccessoryRowCard(
    emoji: String,
    title: String,
    subtitle: String,
    requiredLevel: Int,
    isLevelUnlocked: Boolean,
    cost: Int,
    isOwned: Boolean,
    isEquipped: Boolean,
    canAfford: Boolean,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                !isLevelUnlocked -> Color(0xFFF1F5F9)
                isEquipped -> Color(0xFFEEF2FF)
                else -> Color.White
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, fontSize = 30.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = if (isLevelUnlocked) TextDark else TextMuted
                    )
                    if (requiredLevel > 1) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (isLevelUnlocked) Color(0xFFE0E7FF) else Color(0xFFFEE2E2)
                                )
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isLevelUnlocked) "Lv.$requiredLevel" else "🔒 Lv.$requiredLevel",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isLevelUnlocked) PrimaryIndigo else Color(0xFFDC2626)
                            )
                        }
                    }
                }
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = onClick,
                enabled = isLevelUnlocked && !isEquipped && (isOwned || canAfford),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = when {
                        !isLevelUnlocked -> Color(0xFF94A3B8)
                        isEquipped -> AccentEmerald
                        isOwned -> PrimaryIndigo
                        else -> SecondaryAmber
                    }
                )
            ) {
                Text(
                    text = when {
                        !isLevelUnlocked -> "🔒 Lv.$requiredLevel"
                        isEquipped -> "착용중"
                        isOwned -> "착용"
                        else -> "${cost}G"
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun TabPill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) PrimaryIndigo else Color.White)
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (selected) Color.White else TextDark,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp
        )
    }
}
