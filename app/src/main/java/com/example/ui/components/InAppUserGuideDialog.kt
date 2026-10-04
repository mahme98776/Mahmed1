package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

data class GuideTabItem(
    val title: String,
    val icon: ImageVector,
    val badge: String
)

@Composable
fun InAppUserGuideDialog(
    isVisible: Boolean,
    onDismiss: () -> Unit
) {
    if (!isVisible) return

    var selectedTabIndex by remember { mutableIntStateOf(0) }

    val tabs = listOf(
        GuideTabItem("نظرة عامة والمستوى 3", Icons.Default.Movie, "الأساس 🎬"),
        GuideTabItem("خطوات الدبلجة", Icons.Default.AutoAwesome, "خطوة بخطوة 🚀"),
        GuideTabItem("اللغات والأصوات", Icons.Default.Translate, "120+ لغة 🌐"),
        GuideTabItem("المساعد الصوتي (أليكسا)", Icons.Default.Mic, "صوتي 🎙️"),
        GuideTabItem("الأمان والملكية", Icons.Default.Security, "حماية 🛡️")
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.88f)
                .testTag("in_app_user_guide_dialog"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(42.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("📖", fontSize = 22.sp)
                            }
                        }
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "دليل الاستخدام الشامل",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "شرح دبلجة وتحويل الفيديو من لغة لأخرى 🎬",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(36.dp).testTag("close_guide_dialog")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق الدليل",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                // Scrollable Tabs
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(tabs) { index, tab ->
                        val isSelected = selectedTabIndex == index
                        Surface(
                            onClick = { selectedTabIndex = index },
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                            ),
                            modifier = Modifier.testTag("guide_tab_$index")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = null,
                                    tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = tab.title,
                                    fontSize = 11.5.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                Spacer(Modifier.height(10.dp))

                // Tab Content
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    when (selectedTabIndex) {
                        0 -> {
                            // Overview & Level 3 Concept
                            item {
                                GuideCardSection(
                                    title = "ما هو المستوى الثالث (Level 3 Dubbing)؟ 🌟",
                                    subtitle = "الدبلجة الصوتية الكاملة تختلف جذرياً عن مجرد ترجمة النصوص (Subtitles):"
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        GuidePoint(
                                            icon = "❌",
                                            title = "الترجمة العادية (Subtitles):",
                                            description = "مجرد كتابة نصوص أسفل الفيديو مع بقاء الصوت الأجنبي كما هو بدون أي تغيير."
                                        )
                                        GuidePoint(
                                            icon = "✅",
                                            title = "دبلجة المستوى الثالث (Full Video Dubbing):",
                                            description = "استبدال كامل للمسار الصوتي الأصلي؛ استخراج كلام المتحدثين، وترجمة الحوار سياقياً، وتوليد أصوات بشرية طبيعية مطابقة لجنس المتحدث وتوقيت النطق، ودمجها مع مؤثرات الفيديو الأصلية لإنتاج فيديو ناطق باللغة الجديدة."
                                        )
                                        GuidePoint(
                                            icon = "🧬",
                                            title = "فصل المسارات (Stem Separation):",
                                            description = "عزل صوت الكلام عن الموسيقى التصويرية والمؤثرات البيئية الأصلية للحفاظ على نقاء الأجواء السينمائية."
                                        )
                                        GuidePoint(
                                            icon = "👄",
                                            title = "مزامنة التوقيت وحركة الشفاه (Lip-Sync Timing):",
                                            description = "ضبط سرعة نطق الحوار الجديد ليتوافق بدقة مع بداية ونهاية كلام الممثل في كادر الكاميرا."
                                        )
                                    }
                                }
                            }
                        }
                        1 -> {
                            // Step by Step Dubbing
                            item {
                                GuideCardSection(
                                    title = "خطوات دبلجة الفيديو خطوة بخطوة 🎬",
                                    subtitle = "اتبع هذه الخطوات البسيطة لتحويل أي فيديو من لغة لأخرى:"
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        StepGuideRow(
                                            number = "1",
                                            title = "استيراد الفيديو",
                                            description = "اضغط على زر «استيراد فيديو من الهاتف» واختر أي ملف فيديو (MP4, MKV, MOV) من جهازك، أو اختر أحد المقاطع الجاهزة للتجربة."
                                        )
                                        StepGuideRow(
                                            number = "2",
                                            title = "اختيار اللغة المستهدفة والنبرة",
                                            description = "حدد اللغة التي تريد أن ينطق بها الفيديو (العربية الفصحى، الإنجليزية، الفرنسية، الإسبانية، الألمانية، التركية...) واختر النمط الصوتي المناسب (أنمي، وثائقي، درامي، كرتون)."
                                        )
                                        StepGuideRow(
                                            number = "3",
                                            title = "بدء التحويل الشامل (المستوى 3)",
                                            description = "اضغط على «بدء الدبلجة التلقائية الشاملة ⚡»؛ سيقوم المحرك الذكي بتفريغ الصوت، والترجمة، وتوليد نبرات الأصوات، ودمج المسارات في الفيديو تلقائياً."
                                        )
                                        StepGuideRow(
                                            number = "4",
                                            title = "المعاينة، التصدير والمشاركة",
                                            description = "شاهد الفيديو المدبلج مباشرة داخل مشغل الفيديو المدمج، واضغط على «تصدير وحفظ» أو «مشاركة» لإرسال الفيديو لأصدقائك أو نشره على منصات التواصل."
                                        )
                                    }
                                }
                            }
                        }
                        2 -> {
                            // Languages & Voices
                            item {
                                GuideCardSection(
                                    title = "اللغات ونبرات الأصوات المدعومة 🌐",
                                    subtitle = "يدعم التطبيق منظومة دبلجة واسعة تشمل:"
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        GuidePoint("🇸🇦", "العربية الفصحى ومختلف اللهجات:", "نطق سليم لمخارج الحروف مع دعم اللهجات المصرية، الخليجية، الشامية، والمغاربية.")
                                        GuidePoint("🇺🇸", "الإنجليزية (English):", "لهجات أمريكية وبريطانية واضحة بنبرات سينمائية ووثائقية.")
                                        GuidePoint("🇫🇷", "الفرنسية (Français):", "أسلوب سينمائي راقٍ يناسب المشاهد الدرامية والقصصية.")
                                        GuidePoint("🇪🇸", "الإسبانية (Español):", "نبرات حيوية ومعبرة لأفلام الأكشن والمسلسلات.")
                                        GuidePoint("🇩🇪", "الألمانية (Deutsch):", "مخارج دقيقة تناسب الشروحات التقنية والوثائقيات.")
                                        GuidePoint("🇹🇷", "التركية (Türkçe):", "طابع درامي مميز للأفلام والمسلسلات الدرامية.")
                                        GuidePoint("⚡", "التعرف التلقائي على الجنس:", "تحويل صوت الرجل إلى رجل وصوت المرأة إلى امرأة وصوت الطفل إلى طفل تلقائياً.")
                                    }
                                }
                            }
                        }
                        3 -> {
                            // Voice Assistant (Alexa & Gemini)
                            item {
                                GuideCardSection(
                                    title = "المساعد الصوتي الذكي (أليكسا وجيمناي) 🎙️",
                                    subtitle = "تحكم في التطبيق بالكامل بصوتك دون لمس الشاشة:"
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        GuidePoint("🔵", "كيفية التفعيل:", "اضغط على الزر الدائري العائم المضيء باللون السماوي أسفل يمين الشاشة، أو قل «أليكسا» أو «جيمناي».")
                                        GuidePoint("🗣️", "أمثلة على الأوامر الصوتية:", "«ابدأ دبلجة الفيديو»، «افتح المشاريع»، «انتقل إلى مركز الأمان»، «شغل الفيديو»، «اقفل الصوت الأصلي».")
                                        GuidePoint("🔊", "رد صوتي فوري:", "المساعد يرد عليك بصوت طبيعي ويؤكد تنفيذ الأمر فوراً وبدون أي أخطاء.")
                                    }
                                }
                            }
                        }
                        4 -> {
                            // Security & Copyright
                            item {
                                GuideCardSection(
                                    title = "الأمان، التحقق وحقوق الملكية 🛡️",
                                    subtitle = "حماية كاملة وحفظ الحقوق للمبتكر:"
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        GuidePoint("🔒", "التحقق الصارم من الحسابات (AccountManager):", "التطبيق يتحقق تلقائياً من وجود الحساب الفعلي داخل إعدادات هاتف أندرويد لفك قفل كلمة المرور والبصمة لمنع أي اختراق أو دخول غير مصرح به.")
                                        GuidePoint("🛡️", "المصادقة الحيوية المشفرة:", "تشفير محلي عسكري (AES-256) للبصمة وقفل الشاشة.")
                                        GuidePoint("👑", "حقوق الملكية الفكرية:", "حفظ جميع الحقوق والملكية الفكرية وحقوق النشر للناشر محمد سليمه والمكان فكريه. محمد رضا محمود محمود سليمه من أسس هذا التطبيق.")
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))

                // Footer Action
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("btn_guide_understood")
                    ) {
                        Text("فهمت، ابدأ الاستخدام 🚀", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun GuideCardSection(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.5.sp
            )
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun GuidePoint(
    icon: String,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Text(icon, fontSize = 16.sp)
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = description,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 15.sp
            )
        }
    }
}

@Composable
private fun StepGuideRow(
    number: String,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = number,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 12.5.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = description,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 15.sp
            )
        }
    }
}
