package com.mathmonsterrpg.app

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mathmonsterrpg.app.model.BattleResult
import com.mathmonsterrpg.app.ui.screens.BattleScreen
import com.mathmonsterrpg.app.ui.screens.DexScreen
import com.mathmonsterrpg.app.ui.screens.HomeScreen
import com.mathmonsterrpg.app.ui.screens.MemoryGameScreen
import com.mathmonsterrpg.app.ui.screens.MiniGameScreen
import com.mathmonsterrpg.app.ui.screens.ParentScreen
import com.mathmonsterrpg.app.ui.screens.RankingScreen
import com.mathmonsterrpg.app.ui.screens.SettingsScreen
import com.mathmonsterrpg.app.ui.screens.ShopScreen
import com.mathmonsterrpg.app.ui.screens.SplashLoadingScreen
import com.mathmonsterrpg.app.ui.theme.DangerRose
import com.mathmonsterrpg.app.ui.theme.MathMonsterTheme
import com.mathmonsterrpg.app.ui.theme.SurfaceBg
import com.mathmonsterrpg.app.viewmodel.AppScreen
import com.mathmonsterrpg.app.viewmodel.GameViewModel
import androidx.compose.runtime.saveable.rememberSaveable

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
    val activeMiniGame by viewModel.activeMiniGame.collectAsState()
    val feedbackPosts by viewModel.feedbackPosts.collectAsState()
    val context = LocalContext.current

    var showSplash by rememberSaveable { mutableStateOf(true) }
    var showExitAppDialog by remember { mutableStateOf(false) }
    var showLeaveActivityDialog by remember { mutableStateOf(false) }

    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    androidx.compose.runtime.DisposableEffect(lifecycleOwner) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            when (event) {
                androidx.lifecycle.Lifecycle.Event.ON_PAUSE -> viewModel.setAppPaused(true)
                androidx.lifecycle.Lifecycle.Event.ON_RESUME -> viewModel.setAppPaused(false)
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    if (showSplash) {
        SplashLoadingScreen(
            progress = progress,
            onFinished = { showSplash = false }
        )
        return
    }

    val handleLeaveBattleOrMiniGame: () -> Unit = {
        when (currentScreen) {
            AppScreen.BATTLE -> {
                if (battle.battleResult == BattleResult.ONGOING) {
                    showLeaveActivityDialog = true
                } else {
                    viewModel.navigateTo(AppScreen.HOME)
                }
            }
            AppScreen.MEMORY_GAME -> {
                if (!memoryGame.isCompleted) {
                    showLeaveActivityDialog = true
                } else {
                    viewModel.navigateTo(AppScreen.HOME)
                }
            }
            AppScreen.MINI_GAME -> showLeaveActivityDialog = true
            else -> viewModel.navigateTo(AppScreen.HOME)
        }
    }

    BackHandler(enabled = true) {
        when (currentScreen) {
            AppScreen.HOME -> showExitAppDialog = true
            AppScreen.BATTLE, AppScreen.MEMORY_GAME, AppScreen.MINI_GAME -> handleLeaveBattleOrMiniGame()
            else -> viewModel.navigateTo(AppScreen.HOME)
        }
    }

    if (showExitAppDialog) {
        AlertDialog(
            onDismissRequest = { showExitAppDialog = false },
            title = { Text("정말 나갈까요?", fontWeight = FontWeight.ExtraBold) },
            text = { Text("지금까지의 학습 기록은 자동으로 저장되었어요.\n에듀몬스터를 종료할까요?") },
            confirmButton = {
                Button(
                    onClick = {
                        showExitAppDialog = false
                        (context as? Activity)?.finish()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DangerRose)
                ) {
                    Text("나가기", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitAppDialog = false }) {
                    Text("계속하기", fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    if (showLeaveActivityDialog) {
        val isBattle = currentScreen == AppScreen.BATTLE
        AlertDialog(
            onDismissRequest = { showLeaveActivityDialog = false },
            title = {
                Text(
                    text = if (isBattle) "전투에서 나갈까요?" else "미니게임에서 나갈까요?",
                    fontWeight = FontWeight.ExtraBold
                )
            },
            text = {
                Text(
                    text = if (isBattle) {
                        "진행 중인 전투가 종료되고 홈 화면으로 돌아갑니다.\n정말 나갈까요?"
                    } else {
                        "진행 중인 미니게임이 종료되고 홈 화면으로 돌아갑니다.\n정말 나갈까요?"
                    }
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showLeaveActivityDialog = false
                        viewModel.navigateTo(AppScreen.HOME)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DangerRose)
                ) {
                    Text("나가기", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLeaveActivityDialog = false }) {
                    Text("계속하기", fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    if (currentScreen == AppScreen.BATTLE) {
        BattleScreen(
            heroName = progress.displayHeroName,
            hero = progress.selectedHero,
            hat = progress.equippedHat,
            faceAccessory = progress.equippedFaceAccessory,
            capeColor = progress.equippedCapeColor,
            capeEnhanceLevel = progress.capeEnhanceLevel,
            weaponDyeColor = progress.weaponDyeColor,
            shieldDyeColor = progress.shieldDyeColor,
            necklaceDyeColor = progress.necklaceDyeColor,
            hatDyeColor = progress.hatDyeColor,
            equippedWeaponId = progress.equippedWeaponId,
            currentSubject = progress.selectedSubject,
            potionCount = progress.potionCount,
            battle = battle,
            onSubmitAnswer = { viewModel.submitAnswer(it) },
            onConfirmNext = { viewModel.proceedToNextProblem() },
            onUsePotion = { viewModel.useHeartPotion() },
            onRevealHint = { viewModel.revealHint() },
            onNextStage = { viewModel.startBattle(battle.mode) },
            onRetry = { viewModel.startBattle(battle.mode, customStage = battle.stageNumber) },
            onSwitchSubject = { viewModel.switchSubjectAndStartBattle(it) },
            onLaunchMiniGame = { viewModel.startMiniGame(it) },
            onHeroTap = { viewModel.playHeroReactionSound(it) },
            onMonsterTap = { viewModel.playMonsterActionSound(it) },
            onDefeatCrySound = { viewModel.playCrySadSound() },
            onExitToHome = handleLeaveBattleOrMiniGame
        )
        return
    }

    if (currentScreen == AppScreen.MEMORY_GAME) {
        MemoryGameScreen(
            grade = progress.selectedGrade,
            state = memoryGame,
            onFlipCard = { viewModel.flipMemoryCard(it) },
            onPlayAgain = { viewModel.startMemoryGame() },
            onExitToHome = handleLeaveBattleOrMiniGame
        )
        return
    }

    if (currentScreen == AppScreen.MINI_GAME) {
        MiniGameScreen(
            gameType = activeMiniGame,
            onSelectMiniGame = { viewModel.startMiniGame(it) },
            onWinMiniGame = { g, e, p -> viewModel.completeMiniGame(g, e, p) },
            onTapSound = { viewModel.playMiniGameTap() },
            onCorrectSound = { viewModel.playMiniGameCorrect() },
            onWrongSound = { viewModel.playMiniGameWrong() },
            onCrySound = { viewModel.playColoringCrySound(it) },
            coloringDrafts = progress.coloringDrafts,
            savedColoringWorks = progress.savedColoringWorks,
            completedColoringTemplateIds = progress.completedColoringTemplateIds,
            onSaveColoringDraft = { tplId, hexes -> viewModel.saveColoringDraft(tplId, hexes) },
            onClaimColoringReward = { tpl, hexes, diff, sid ->
                viewModel.claimColoringReward(tpl, hexes, diff, sid)
            },
            onClaimColoringQuizBonus = { tplId, sid ->
                viewModel.claimColoringQuizBonus(tplId, sid)
            },
            onBackToAdventure = { viewModel.startBattle(com.mathmonsterrpg.app.model.GameMode.ADVENTURE) },
            onExitToHome = handleLeaveBattleOrMiniGame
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
                onUpdateProfile = { name, school, bio -> viewModel.updatePlayerProfile(name, school, bio) },
                onSelectHero = { viewModel.selectHero(it) },
                onSelectSubject = { viewModel.selectSubject(it) },
                onSelectGrade = { viewModel.selectGrade(it) },
                onStartMode = { viewModel.startBattle(it) },
                onStartMemoryGame = { viewModel.startMemoryGame() },
                onLaunchMiniGame = { viewModel.startMiniGame(it) },
                onOpenRanking = { viewModel.navigateTo(AppScreen.RANKING) },
                onToggleSound = { viewModel.toggleSound() },
                onOpenSettings = { viewModel.navigateTo(AppScreen.SETTINGS) },
                onOpenWrongNotes = { viewModel.navigateTo(AppScreen.WRONG_NOTES) },
                onStartRecommendedSubject = { viewModel.switchSubjectAndStartBattle(it) },
                onHeroTap = { viewModel.playHeroReactionSound(it) },
                modifier = Modifier.padding(innerPadding)
            )
            AppScreen.SHOP -> ShopScreen(
                progress = progress,
                onSelectHero = { viewModel.selectHero(it) },
                onHeroTap = { viewModel.playHeroReactionSound(it) },
                onHeroCry = { viewModel.playHeroAnimalCrySound(it) },
                onEnhanceHero = { viewModel.enhanceActiveHero() },
                onFuseMythicalHero = { viewModel.fuseToMythicalHero(it) },
                onBuyPotion = { viewModel.buyHeartPotion() },
                onBuyOrEquipWeapon = { viewModel.buyOrEquipWeapon(it) },
                onEnhanceWeapon = { viewModel.enhanceWeapon(it) },
                onBuyOrEquipHat = { viewModel.buyOrEquipHat(it) },
                onBuyOrEquipFaceAccessory = { viewModel.buyOrEquipFaceAccessory(it) },
                onBuyOrEquipCapeColor = { viewModel.buyOrEquipCapeColor(it) },
                onEnhanceCape = { viewModel.enhanceCape() },
                onBuyOrEquipWeaponDye = { viewModel.buyOrEquipWeaponDye(it) },
                onBuyOrEquipShieldDye = { viewModel.buyOrEquipShieldDye(it) },
                onBuyOrEquipNecklaceDye = { viewModel.buyOrEquipNecklaceDye(it) },
                onBuyOrEquipHatDye = { viewModel.buyOrEquipHatDye(it) },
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
                onToggleBgm = { viewModel.toggleBgm() },
                onToggleAdaptiveDifficulty = { viewModel.toggleAdaptiveDifficulty() },
                onToggleReviewReminder = { viewModel.toggleReviewReminder(it) },
                onSelectGrade = { viewModel.selectGrade(it) },
                onUpdateProfile = { name, school, bio -> viewModel.updatePlayerProfile(name, school, bio) },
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
            AppScreen.WRONG_NOTES -> com.mathmonsterrpg.app.ui.screens.WrongNoteScreen(
                wrongNotes = progress.wrongNotes,
                masteredCount = progress.masteredWrongNoteCount,
                onSubmitReview = { id, choice -> viewModel.submitWrongNoteReview(id, choice) },
                onDeleteEntry = { viewModel.deleteWrongNote(it) },
                onBack = { viewModel.navigateTo(AppScreen.HOME) },
                modifier = Modifier.padding(innerPadding)
            )
            AppScreen.BATTLE, AppScreen.MEMORY_GAME, AppScreen.MINI_GAME -> Unit
        }
    }
}
