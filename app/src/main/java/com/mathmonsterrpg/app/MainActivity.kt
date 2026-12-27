package com.mathmonsterrpg.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mathmonsterrpg.app.ui.screens.BattleScreen
import com.mathmonsterrpg.app.ui.screens.DexScreen
import com.mathmonsterrpg.app.ui.screens.HomeScreen
import com.mathmonsterrpg.app.ui.screens.MemoryGameScreen
import com.mathmonsterrpg.app.ui.screens.ParentScreen
import com.mathmonsterrpg.app.ui.screens.RankingScreen
import com.mathmonsterrpg.app.ui.screens.SettingsScreen
import com.mathmonsterrpg.app.ui.screens.ShopScreen
import com.mathmonsterrpg.app.ui.theme.MathMonsterTheme
import com.mathmonsterrpg.app.ui.theme.SurfaceBg
import com.mathmonsterrpg.app.viewmodel.AppScreen
import com.mathmonsterrpg.app.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MathMonsterTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = SurfaceBg
                ) {
                    MathMonsterRpgApp()
                }
            }
        }
    }
}

@Composable
fun MathMonsterRpgApp(viewModel: GameViewModel = viewModel()) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val battle by viewModel.battle.collectAsState()
    val memoryGame by viewModel.memoryGame.collectAsState()
    val feedbackPosts by viewModel.feedbackPosts.collectAsState()

    if (currentScreen == AppScreen.BATTLE) {
        BattleScreen(
            heroName = progress.displayHeroName,
            hero = progress.selectedHero,
            hat = progress.equippedHat,
            faceAccessory = progress.equippedFaceAccessory,
            capeColor = progress.equippedCapeColor,
            equippedWeaponId = progress.equippedWeaponId,
            potionCount = progress.potionCount,
            battle = battle,
            onSubmitAnswer = { viewModel.submitAnswer(it) },
            onConfirmNext = { viewModel.proceedToNextProblem() },
            onUsePotion = { viewModel.useHeartPotion() },
            onRevealHint = { viewModel.revealHint() },
            onNextStage = { viewModel.startBattle(battle.mode) },
            onRetry = { viewModel.startBattle(battle.mode, customStage = battle.stageNumber) },
            onExitToHome = { viewModel.navigateTo(AppScreen.HOME) }
        )
        return
    }

    if (currentScreen == AppScreen.MEMORY_GAME) {
        MemoryGameScreen(
            grade = progress.selectedGrade,
            state = memoryGame,
            onFlipCard = { viewModel.flipMemoryCard(it) },
            onPlayAgain = { viewModel.startMemoryGame() },
            onExitToHome = { viewModel.navigateTo(AppScreen.HOME) }
        )
        return
    }

    Scaffold(
        containerColor = SurfaceBg,
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentScreen == AppScreen.HOME,
                    onClick = { viewModel.navigateTo(AppScreen.HOME) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "홈") },
                    label = { Text("홈") }
                )
                NavigationBarItem(
                    selected = currentScreen == AppScreen.SHOP,
                    onClick = { viewModel.navigateTo(AppScreen.SHOP) },
                    icon = { Icon(Icons.Default.Storefront, contentDescription = "상점") },
                    label = { Text("꾸미기") }
                )
                NavigationBarItem(
                    selected = currentScreen == AppScreen.RANKING,
                    onClick = { viewModel.navigateTo(AppScreen.RANKING) },
                    icon = { Icon(Icons.Default.EmojiEvents, contentDescription = "랭킹") },
                    label = { Text("랭킹") }
                )
                NavigationBarItem(
                    selected = currentScreen == AppScreen.DEX,
                    onClick = { viewModel.navigateTo(AppScreen.DEX) },
                    icon = { Icon(Icons.Default.AutoStories, contentDescription = "도감") },
                    label = { Text("도감") }
                )
                NavigationBarItem(
                    selected = currentScreen == AppScreen.PARENT,
                    onClick = { viewModel.navigateTo(AppScreen.PARENT) },
                    icon = { Icon(Icons.Default.AdminPanelSettings, contentDescription = "부모") },
                    label = { Text("부모") }
                )
            }
        }
    ) { innerPadding ->
        when (currentScreen) {
            AppScreen.HOME -> HomeScreen(
                progress = progress,
                onUpdateHeroName = { viewModel.updateHeroName(it) },
                onSelectHero = { viewModel.selectHero(it) },
                onSelectSubject = { viewModel.selectSubject(it) },
                onSelectGrade = { viewModel.selectGrade(it) },
                onStartMode = { viewModel.startBattle(it) },
                onStartMemoryGame = { viewModel.startMemoryGame() },
                onOpenRanking = { viewModel.navigateTo(AppScreen.RANKING) },
                onToggleSound = { viewModel.toggleSound() },
                onOpenSettings = { viewModel.navigateTo(AppScreen.SETTINGS) },
                onHeroTap = { viewModel.playHeroSurpriseSound() },
                modifier = Modifier.padding(innerPadding)
            )
            AppScreen.SHOP -> ShopScreen(
                progress = progress,
                onSelectHero = { viewModel.selectHero(it) },
                onHeroTap = { viewModel.playHeroSurpriseSound() },
                onEnhanceHero = { viewModel.enhanceActiveHero() },
                onFuseMythicalHero = { viewModel.fuseToMythicalHero(it) },
                onBuyPotion = { viewModel.buyHeartPotion() },
                onBuyOrEquipWeapon = { viewModel.buyOrEquipWeapon(it) },
                onEnhanceWeapon = { viewModel.enhanceWeapon(it) },
                onBuyOrEquipHat = { viewModel.buyOrEquipHat(it) },
                onBuyOrEquipFaceAccessory = { viewModel.buyOrEquipFaceAccessory(it) },
                onSelectCapeColor = { viewModel.selectCapeColor(it) },
                modifier = Modifier.padding(innerPadding)
            )
            AppScreen.RANKING -> RankingScreen(
                progress = progress,
                onSaveMyRanking = { viewModel.saveCurrentRanking() },
                modifier = Modifier.padding(innerPadding)
            )
            AppScreen.DEX -> DexScreen(
                progress = progress,
                modifier = Modifier.padding(innerPadding)
            )
            AppScreen.PARENT -> ParentScreen(
                progress = progress,
                onUpdateTimeLimit = { viewModel.updateTimeLimitMinutes(it) },
                onResetProgress = { viewModel.resetAllProgress() },
                modifier = Modifier.padding(innerPadding)
            )
            AppScreen.SETTINGS -> SettingsScreen(
                progress = progress,
                feedbackPosts = feedbackPosts,
                onToggleSound = { viewModel.toggleSound() },
                onSelectGrade = { viewModel.selectGrade(it) },
                onUpdateHeroName = { viewModel.updateHeroName(it) },
                onUpdateTimeLimit = { viewModel.updateTimeLimitMinutes(it) },
                onResetProgress = { viewModel.resetAllProgress() },
                onAddFeedback = { cat, author, title, content ->
                    viewModel.addFeedbackPost(cat, author, title, content)
                },
                onToggleFeedbackResolved = { viewModel.toggleFeedbackResolved(it) },
                onDeleteFeedback = { viewModel.deleteFeedbackPost(it) },
                onBack = { viewModel.navigateTo(AppScreen.HOME) },
                modifier = Modifier.padding(innerPadding)
            )
            AppScreen.BATTLE, AppScreen.MEMORY_GAME -> Unit
        }
    }
}
