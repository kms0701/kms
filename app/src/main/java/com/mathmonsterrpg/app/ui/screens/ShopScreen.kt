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
import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.HeroCapeColor
import com.mathmonsterrpg.app.model.HeroFaceAccessory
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
    onBuyOrEquipWeapon: (Weapon) -> String,
    onBuyOrEquipHat: (HeroHat) -> String,
    onBuyOrEquipFaceAccessory: (HeroFaceAccessory) -> String,
    onSelectCapeColor: (HeroCapeColor) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = 무기 상점, 1 = 캐릭터 꾸미기
    var message by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Header summary card with live Hero preview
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
                    size = 72.dp
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${progress.displayHeroName} 상점",
                        color = Color.White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        "공격력 ${progress.totalAttack} • ${progress.equippedHat.displayName}",
                        color = Color(0xFFE0E7FF),
                        fontSize = 12.sp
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

        // Tab Switcher: 무기 상점 / 캐릭터 꾸미기
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            TabPill(
                text = "⚔️ 무기 상점",
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                modifier = Modifier.weight(1f)
            )
            TabPill(
                text = "🎀 캐릭터 꾸미기",
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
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

        if (selectedTab == 0) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 24.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(GameData.weapons, key = { it.id }) { weapon ->
                    val isOwned = weapon.id in progress.ownedWeaponIds
                    val isEquipped = weapon.id == progress.equippedWeaponId
                    val canAfford = progress.gold >= weapon.cost

                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isEquipped) Color(0xFFEEF2FF) else Color.White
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
                            Text(weapon.iconEmoji, fontSize = 30.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${weapon.name} (공격력 +${weapon.bonusAttack})",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = TextDark
                                )
                                Text(
                                    text = weapon.description,
                                    fontSize = 12.sp,
                                    color = TextMuted
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = { message = onBuyOrEquipWeapon(weapon) },
                                enabled = !isEquipped && (isOwned || canAfford),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = when {
                                        isEquipped -> AccentEmerald
                                        isOwned -> PrimaryIndigo
                                        else -> SecondaryAmber
                                    }
                                )
                            ) {
                                Text(
                                    text = when {
                                        isEquipped -> "장착중"
                                        isOwned -> "장착"
                                        else -> "${weapon.cost}G"
                                    },
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        } else {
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
                    val canAfford = progress.gold >= face.cost

                    AccessoryRowCard(
                        emoji = face.emoji,
                        title = face.displayName,
                        subtitle = if (face == HeroFaceAccessory.NONE) "얼굴 장식 없이 깔끔하게!" else "캐릭터 얼굴을 귀엽게 꾸며요!",
                        cost = face.cost,
                        isOwned = isOwned,
                        isEquipped = isEquipped,
                        canAfford = canAfford,
                        onClick = { message = onBuyOrEquipFaceAccessory(face) }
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
                    val canAfford = progress.gold >= hat.cost

                    AccessoryRowCard(
                        emoji = hat.emoji,
                        title = hat.displayName,
                        subtitle = if (hat == HeroHat.NONE) "모자 없이 깔끔하게!" else "캐릭터 머리에 멋지게 착용해요!",
                        cost = hat.cost,
                        isOwned = isOwned,
                        isEquipped = isEquipped,
                        canAfford = canAfford,
                        onClick = { message = onBuyOrEquipHat(hat) }
                    )
                }
            }
        }
    }
}

@Composable
private fun AccessoryRowCard(
    emoji: String,
    title: String,
    subtitle: String,
    cost: Int,
    isOwned: Boolean,
    isEquipped: Boolean,
    canAfford: Boolean,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isEquipped) Color(0xFFEEF2FF) else Color.White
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
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = TextDark
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = onClick,
                enabled = !isEquipped && (isOwned || canAfford),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = when {
                        isEquipped -> AccentEmerald
                        isOwned -> PrimaryIndigo
                        else -> SecondaryAmber
                    }
                )
            ) {
                Text(
                    text = when {
                        isEquipped -> "착용중"
                        isOwned -> "착용"
                        else -> "${cost}G"
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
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
            fontSize = 14.sp
        )
    }
}
