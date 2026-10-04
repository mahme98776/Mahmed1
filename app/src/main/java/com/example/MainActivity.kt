/**
 * تطبيق فويس ماستر برو | VoiceMaster Pro
 * استوديو الدبلجة وهندسة الصوت بالذكاء الاصطناعي
 * 
 * المالك والمبتكر ومؤسس هذا التطبيق:
 * محمد رضا محمود محمود سليمه
 * محمد رضا محمود محمود سليمه من أسس هذا التطبيق
 * جميع الحقوق محفوظة © 2026
 */
package com.example

import android.app.Activity
import android.os.Bundle
import android.util.Log
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.FragmentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.update.play.PlayInAppUpdateManager
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.example.ui.components.OnboardingHelpDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Headphones
import androidx.compose.material.icons.outlined.Help
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.localization.AppLanguage
import com.example.localization.AppStrings
import com.example.ui.DubbingViewModel
import com.example.ui.components.AlexaVoiceAssistantModal
import com.example.ui.components.ExtractGeminiApiKeyDialog
import com.example.ui.components.PersistentAiChatOverlay
import com.example.ui.screens.AladLiveDubbingScreen
import com.example.ui.screens.AiDubbingScreen
import com.example.ui.screens.AppGuideAndPdfScreen
import com.example.ui.screens.HumanVoiceLibraryScreen
import com.example.ui.screens.InstantDubbingScreen
import com.example.ui.screens.ProjectsListScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StudioScreen
import com.example.ui.screens.VideoAutoDubberScreen
import com.example.ui.screens.VideoProcessingPreviewScreen
import com.example.ui.screens.VideoAudioSyncLayoutScreen
import com.example.ui.screens.AppUpdateCenterScreen
import com.example.ui.screens.AudioDubbingScreen
import com.example.ui.screens.DeveloperPortalScreen
import com.example.ui.screens.GeminiOneClickDubbingScreen
import com.example.ui.screens.SecurityDashboardScreen
import com.example.ui.screens.AiFeaturesSuiteScreen
import com.example.ui.screens.GoogleSignInGateScreen
import com.example.ui.screens.UserProfileScreen
import com.example.ui.screens.YouTubeAutoDubbingScreen
import com.example.ui.theme.MyApplicationTheme
import android.content.Intent
import android.net.Uri
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material.icons.outlined.SystemUpdate
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.outlined.Security

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.text.style.TextAlign
import com.example.security.AppShieldDefenseEngine
import androidx.compose.material.icons.filled.GppBad
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import kotlin.system.exitProcess

enum class AppTab(
    val titleArabic: String,
    val filledIcon: ImageVector,
    val outlinedIcon: ImageVector,
    val testTag: String
) {
    VIDEO_DUB("دبلجة الفيديو (3) 🎬", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_video_dub"),
    PROJECTS("مشاريعي 📁", Icons.Filled.Folder, Icons.Outlined.Folder, "nav_projects"),
    SECURITY_DASHBOARD("مركز الأمان 🛡️", Icons.Filled.Security, Icons.Outlined.Security, "nav_security_dashboard"),
    UPDATE_CENTER("التحديثات 🚀", Icons.Filled.SystemUpdate, Icons.Outlined.SystemUpdate, "nav_update_center"),
    SETTINGS("الإعدادات ⚙️", Icons.Filled.Settings, Icons.Outlined.Settings, "nav_settings"),
    STUDIO("استوديو التعديل", Icons.Filled.Movie, Icons.Outlined.Movie, "nav_studio"),
    PROFILE("حسابي", Icons.Filled.Person, Icons.Outlined.Person, "nav_profile"),
    HELP_GUIDE("دليل الاستخدام", Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_help_guide"),
    DEVELOPER_PORTAL("بوابة المطور 🔐", Icons.Filled.Security, Icons.Outlined.Security, "nav_developer_portal"),
    ALAD_LIVE_DUB("دبلجة التطبيقات ALAD 🔴", Icons.Filled.RecordVoiceOver, Icons.Outlined.RecordVoiceOver, "nav_alad_live_dub"),
    AI_SUITE("استوديو الذكاء الاصطناعي 🚀", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_ai_suite"),
    YOUTUBE_AUTO_DUB("دبلجة يوتيوب 🔴", Icons.Filled.PlayArrow, Icons.Filled.PlayArrow, "nav_youtube_auto_dub"),
    VOICE_LIBRARY("مكتبة الأصوات", Icons.Filled.RecordVoiceOver, Icons.Outlined.RecordVoiceOver, "nav_voice_library"),
    SYNC_STUDIO("مزامنة دقيقة", Icons.Filled.Sync, Icons.Outlined.Sync, "nav_video_sync"),
    PROCESSING_PREVIEW("معاينة ومعالجة", Icons.Filled.Movie, Icons.Outlined.Movie, "nav_processing_preview"),
    INSTANT_DUB("دبلجة فورية AI", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_instant_dub"),
    AI_DUB("نص لصوت AI", Icons.Filled.GraphicEq, Icons.Outlined.GraphicEq, "nav_ai_dub"),
    GEMINI_ONE_CLICK("دبلجة Gemini بضغطة ⚡", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_gemini_one_click"),
    AUDIO_DUB("دبلجة وهندسة الصوت 🎚️", Icons.Filled.GraphicEq, Icons.Outlined.GraphicEq, "nav_audio_dub"),
    ASSET_MANAGER("إدارة أصول الصوت و ExoPlayer 🎚️", Icons.Filled.Folder, Icons.Outlined.Folder, "nav_asset_manager")
}

class MainActivity : FragmentActivity() {
    private val dubbingViewModel: DubbingViewModel by viewModels()

    lateinit var playInAppUpdateManager: PlayInAppUpdateManager
        private set

    private val playUpdateResultLauncher = registerForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode != Activity.RESULT_OK) {
            Log.w("MainActivity", "Play in-app update flow canceled or failed with code: ${result.resultCode}")
        }
    }

    companion object {
        const val EXTRA_AUTO_OPEN_ALEXA = "com.example.action.AUTO_OPEN_ALEXA"
        val globalAlexaTriggerFlow = kotlinx.coroutines.flow.MutableStateFlow(false)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (intent.getBooleanExtra(EXTRA_AUTO_OPEN_ALEXA, false)) {
            globalAlexaTriggerFlow.value = true
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // محمد رضا محمود محمود سليمه من أسس هذا التطبيق
        if (intent?.getBooleanExtra(EXTRA_AUTO_OPEN_ALEXA, false) == true) {
            globalAlexaTriggerFlow.value = true
        }

        // Initialize Google Play Core In-App Update API
        playInAppUpdateManager = PlayInAppUpdateManager(this)
        playInAppUpdateManager.checkAndStartUpdate(
            activity = this,
            launcher = playUpdateResultLauncher,
            preferImmediate = false
        )

        enableEdgeToEdge()
        setContent {
            val isDarkMode by dubbingViewModel.isDarkMode.collectAsStateWithLifecycle()
            val appLanguage by dubbingViewModel.currentAppLanguage.collectAsStateWithLifecycle()

            MyApplicationTheme(darkTheme = isDarkMode) {
                // Dynamic LayoutDirection support: RTL for Arabic, Persian, Urdu; LTR for other languages
                val layoutDirection = if (appLanguage.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
                CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                    MainScreen(
                        viewModel = dubbingViewModel,
                        playUpdateManager = playInAppUpdateManager,
                        isDarkMode = isDarkMode,
                        appLanguage = appLanguage
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (::playInAppUpdateManager.isInitialized) {
            playInAppUpdateManager.resumeUpdateIfNeeded(this)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::playInAppUpdateManager.isInitialized) {
            playInAppUpdateManager.onDestroy()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: DubbingViewModel,
    playUpdateManager: PlayInAppUpdateManager? = null,
    isDarkMode: Boolean = true,
    appLanguage: AppLanguage = AppLanguage.ARABIC
) {
    val context = LocalContext.current
    val securityStatus by AppShieldDefenseEngine.securityFlow.collectAsStateWithLifecycle()
    val remoteConfigUpdate by viewModel.updateManager.firebaseConfigManager.realtimeUpdateResult.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        AppShieldDefenseEngine.performComprehensiveIntegrityCheck(context)
    }

    var selectedTab by remember { mutableStateOf(AppTab.VIDEO_DUB) }
    var showAlexaVoiceAssistant by remember { mutableStateOf(false) }
    val showExtractApiKeyDialog by viewModel.showExtractApiKeyDialog.collectAsStateWithLifecycle()
    val geminiApiKey by viewModel.geminiApiKey.collectAsStateWithLifecycle()

    val globalWakeTrigger by MainActivity.globalAlexaTriggerFlow.collectAsStateWithLifecycle()
    LaunchedEffect(globalWakeTrigger) {
        if (globalWakeTrigger) {
            showAlexaVoiceAssistant = true
            MainActivity.globalAlexaTriggerFlow.value = false
        }
    }

    val userProfile by viewModel.authService.userProfile.collectAsStateWithLifecycle()
    var hasPassedGate by remember { mutableStateOf(userProfile.isSignedIn) }

    val userSettings by viewModel.userSettings.collectAsStateWithLifecycle()
    var showFirstTimeOnboardingDialog by remember { mutableStateOf(false) }

    LaunchedEffect(userSettings.hasSeenOnboarding, hasPassedGate, userProfile.isSignedIn) {
        if ((hasPassedGate || userProfile.isSignedIn) && !userSettings.hasSeenOnboarding) {
            showFirstTimeOnboardingDialog = true
        }
    }

    // Gate Screen: Require authentication with verification before entering
    if (!hasPassedGate && !userProfile.isSignedIn) {
        GoogleSignInGateScreen(
            authService = viewModel.authService,
            onSignInSuccess = {
                hasPassedGate = true
            }
        )
        return
    }

    // Primary 5 tabs focused on Level 3 video translation, projects, device security, updates, and settings
    val primaryTabs = listOf(
        AppTab.VIDEO_DUB,
        AppTab.PROJECTS,
        AppTab.SECURITY_DASHBOARD,
        AppTab.UPDATE_CENTER,
        AppTab.SETTINGS
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        floatingActionButton = {
            androidx.compose.material3.FloatingActionButton(
                onClick = {
                    showAlexaVoiceAssistant = true
                    viewModel.ttsManager.speakText("أنا أستمع إليك الآن، تفضل بالأمر الصوتي.", utteranceId = "alexa_wake_prompt")
                },
                shape = CircleShape,
                containerColor = Color(0xFF00E5FF),
                contentColor = Color(0xFF0D47A1),
                elevation = androidx.compose.material3.FloatingActionButtonDefaults.elevation(defaultElevation = 8.dp),
                modifier = Modifier
                    .padding(bottom = 54.dp)
                    .testTag("floating_alexa_assistant_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Mic,
                    contentDescription = "المساعد الصوتي الذكي أليكسا وجيمناي",
                    modifier = Modifier.size(28.dp)
                )
            }
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .imePadding()
                    .windowInsetsPadding(WindowInsets.navigationBars)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp,
                    shadowElevation = 12.dp,
                    border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("bottom_navigation_bar")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Primary Main Tabs
                        primaryTabs.forEach { tab ->
                            val isSelected = selectedTab == tab
                            Surface(
                                onClick = {
                                    selectedTab = tab
                                    viewModel.ttsManager.speakText("تبويب ${tab.titleArabic}", utteranceId = "nav_tab_speak")
                                },
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                                modifier = Modifier
                                    .weight(1f)
                                    .semantics {
                                        contentDescription = "تبويب ${tab.titleArabic}${if (isSelected) "، محدد حالياً" else ""}"
                                    }
                                    .testTag(tab.testTag)
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 5.dp, horizontal = 2.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = if (isSelected) tab.filledIcon else tab.outlinedIcon,
                                        contentDescription = tab.titleArabic,
                                        tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(Modifier.height(2.dp))
                                    val tabLabel = when (tab) {
                                        AppTab.VIDEO_DUB -> "تحويل الفيديو (3)"
                                        AppTab.PROJECTS -> "المشاريع"
                                        AppTab.SECURITY_DASHBOARD -> "الأمان"
                                        AppTab.UPDATE_CENTER -> "التحديثات"
                                        AppTab.SETTINGS -> "الإعدادات"
                                        else -> tab.titleArabic
                                    }
                                    Text(
                                        text = tabLabel,
                                        fontSize = 10.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1
                                    )
                                }
                            }
                        }

                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                AppTab.VIDEO_DUB -> VideoAutoDubberScreen(
                    viewModel = viewModel,
                    onNavigateToStudio = { selectedTab = AppTab.VIDEO_DUB },
                    onNavigateToYouTubeDub = { selectedTab = AppTab.VIDEO_DUB }
                )
                AppTab.PROJECTS -> ProjectsListScreen(
                    viewModel = viewModel,
                    onOpenProject = { selectedTab = AppTab.VIDEO_DUB }
                )
                AppTab.SECURITY_DASHBOARD -> SecurityDashboardScreen(
                    viewModel = viewModel,
                    onBack = { selectedTab = AppTab.SETTINGS }
                )
                AppTab.UPDATE_CENTER -> AppUpdateCenterScreen(
                    viewModel = viewModel,
                    onBack = { selectedTab = AppTab.SETTINGS }
                )
                AppTab.SETTINGS -> SettingsScreen(
                    viewModel = viewModel,
                    onNavigateToUpdateCenter = { selectedTab = AppTab.UPDATE_CENTER },
                    onNavigateToDeveloperPortal = { selectedTab = AppTab.SECURITY_DASHBOARD },
                    onNavigateToSecurityDashboard = { selectedTab = AppTab.SECURITY_DASHBOARD },
                    onNavigateToProfile = { selectedTab = AppTab.SECURITY_DASHBOARD },
                    onSignOut = {
                        viewModel.authService.signOut()
                        hasPassedGate = false
                    }
                )
                else -> VideoAutoDubberScreen(
                    viewModel = viewModel,
                    onNavigateToStudio = { selectedTab = AppTab.VIDEO_DUB },
                    onNavigateToYouTubeDub = { selectedTab = AppTab.VIDEO_DUB }
                )
            }

            // Realtime Firebase Remote Config Update Dialog Prompt
            if (remoteConfigUpdate != null && remoteConfigUpdate!!.isUpdateAvailable) {
                val release = remoteConfigUpdate!!.latestRelease
                AlertDialog(
                    onDismissRequest = {
                        if (!remoteConfigUpdate!!.isCritical) {
                            viewModel.updateManager.firebaseConfigManager.dismissUpdatePrompt()
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Default.SystemUpdate,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(36.dp)
                        )
                    },
                    title = {
                        Text(
                            text = release?.releaseTitle ?: "تحديث جديد متوفر عبر السحابة 🚀",
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp,
                            textAlign = TextAlign.Center
                        )
                    },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("الإصدار المتوفر:", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("v${release?.versionName ?: "2.8.0"}", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                                }
                            }

                            Text(
                                text = release?.releaseNotesArabic ?: "يتوفر تحديث جديد لتطبيق فويس ماستر برو يتضمن أحدث تحسينات الذكاء الاصطناعي والأمان.",
                                fontSize = 12.5.sp,
                                lineHeight = 17.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                val url = release?.downloadUrl?.ifBlank { "https://github.com/mahme98776/VoiceMasterPro/releases/latest" }
                                    ?: "https://github.com/mahme98776/VoiceMasterPro/releases/latest"
                                try {
                                    val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                                        flags = Intent.FLAG_ACTIVITY_NEW_TASK
                                    }
                                    context.startActivity(browserIntent)
                                } catch (_: Exception) {}
                                viewModel.updateManager.firebaseConfigManager.dismissUpdatePrompt()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Icon(Icons.Default.SystemUpdate, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("تحديث الآن 🚀", fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton = {
                        if (!remoteConfigUpdate!!.isCritical) {
                            OutlinedButton(
                                onClick = { viewModel.updateManager.firebaseConfigManager.dismissUpdatePrompt() }
                            ) {
                                Text("تذكيري لاحقاً")
                            }
                        }
                    }
                )
            }

            // Google Play Flexible In-App Update Download Complete Notification
            if (playUpdateManager != null) {
                val isPlayDownloaded by playUpdateManager.isUpdateDownloaded.collectAsStateWithLifecycle()
                if (isPlayDownloaded) {
                    AlertDialog(
                        onDismissRequest = { },
                        icon = { Icon(Icons.Filled.SystemUpdate, contentDescription = null, tint = Color(0xFF00E676)) },
                        title = { Text("اكتمل تنزيل تحديث Google Play 🚀", fontWeight = FontWeight.Bold) },
                        text = {
                            Text("تم تنزيل الإصدار الأحدث من فويس ماستر برو في الخلفية وهو جاهز الآن للتثبيت الفوري والانتقال السلس من القديم للجديد.")
                        },
                        confirmButton = {
                            Button(
                                onClick = { playUpdateManager.completeUpdate() },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E676))
                            ) {
                                Text("إعادة التشغيل وتطبيق التحديث الآن ⚡", color = Color.Black, fontWeight = FontWeight.Bold)
                            }
                        }
                    )
                }
            }

            // Interactive Onboarding & Help Walkthrough Dialog for New Users
            if (showFirstTimeOnboardingDialog) {
                OnboardingHelpDialog(
                    onDismiss = { showFirstTimeOnboardingDialog = false },
                    onComplete = { dontShowAgain ->
                        showFirstTimeOnboardingDialog = false
                        if (dontShowAgain) {
                            viewModel.viewModelScope.launch {
                                viewModel.userSettingsDataStore.updateHasSeenOnboarding(true)
                            }
                        }
                    }
                )
            }

            // Extract & Manage Gemini API Key Dialog (Global)
            if (showExtractApiKeyDialog) {
                ExtractGeminiApiKeyDialog(
                    currentSavedKey = geminiApiKey,
                    onSaveKey = { newKey ->
                        viewModel.updateGeminiApiKey(newKey)
                        viewModel.setShowExtractApiKeyDialog(false)
                    },
                    onClearKey = {
                        viewModel.clearGeminiApiKey()
                    },
                    onDismiss = {
                        viewModel.setShowExtractApiKeyDialog(false)
                    },
                    aiClient = viewModel.geminiUnifiedClient
                )
            }

            // Alexa & Gemini Smart Voice Assistant Modal with Media3 Audio Processing
            AlexaVoiceAssistantModal(
                isVisible = showAlexaVoiceAssistant,
                onDismiss = { showAlexaVoiceAssistant = false },
                viewModel = viewModel,
                onNavigateToTab = { targetTab -> selectedTab = targetTab },
                media3ProcessingLayer = viewModel.media3ProcessingLayer
            )
        }
    }
}
