package com.mino.poolliner

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF0B1017)
private val Panel = Color(0xFF151E29)
private val Neon = Color(0xFF35E6A2)
private val Cyan = Color(0xFF35C8E8)
private val Muted = Color(0xFF9BAAB8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MinoApp(
            hasOverlayPermission = { Settings.canDrawOverlays(this) },
            requestOverlayPermission = {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            }
        ) }
    }

    override fun onResume() {
        super.onResume()
        // Permission status is refreshed by Compose when the screen resumes.
    }
}

@Composable
private fun MinoApp(
    hasOverlayPermission: () -> Boolean,
    requestOverlayPermission: () -> Unit
) {
    var isPersian by rememberSaveable { mutableStateOf(true) }
    var opacity by rememberSaveable { mutableFloatStateOf(0.75f) }
    var thickness by rememberSaveable { mutableFloatStateOf(3f) }
    var guideEnabled by rememberSaveable { mutableStateOf(true) }
    var showInfo by rememberSaveable { mutableStateOf(false) }
    var permissionGranted by remember { mutableStateOf(hasOverlayPermission()) }

    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = Background) {
            Column(
                Modifier.fillMaxSize().padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("MINO", color = Neon, fontSize = 17.sp, fontWeight = FontWeight.Black)
                    OutlinedButton(onClick = { isPersian = !isPersian }) {
                        Text(if (isPersian) "EN" else "FA", color = Cyan)
                    }
                }

                Spacer(Modifier.height(28.dp))
                Text("POOL LINER", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold)
                Text(
                    if (isPersian) "دستیار تصویری و تنظیم خطوط راهنما"
                    else "Visual assistant and aiming-guide controls",
                    color = Muted,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(24.dp))

                PanelCard {
                    Text(
                        if (isPersian) "نمایش روی برنامه بازی" else "Display over the game",
                        color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        if (permissionGranted)
                            (if (isPersian) "مجوز نمایش روی برنامه‌های دیگر فعال است." else "Display-over-other-apps permission is enabled.")
                        else
                            (if (isPersian) "برای نمایش پنل شناور، باید مجوز اندروید را فعال کنی." else "Android permission is required for a floating panel."),
                        color = Muted, fontSize = 12.sp
                    )
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = {
                            requestOverlayPermission()
                            showInfo = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Neon)
                    ) {
                        Text(
                            if (isPersian) "تنظیم مجوز نمایش شناور" else "Configure overlay permission",
                            color = Background, fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))
                PanelCard {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(if (isPersian) "خط راهنما" else "Aiming guide", color = Color.White, fontWeight = FontWeight.Bold)
                        Switch(checked = guideEnabled, onCheckedChange = { guideEnabled = it })
                    }
                    Text(if (isPersian) "شفافیت خط" else "Line opacity", color = Muted, fontSize = 12.sp)
                    Slider(value = opacity, onValueChange = { opacity = it }, valueRange = 0.1f..1f)
                    Text("${(opacity * 100).toInt()}%", color = Cyan, fontSize = 12.sp)
                    Spacer(Modifier.height(8.dp))
                    Text(if (isPersian) "ضخامت خط" else "Line thickness", color = Muted, fontSize = 12.sp)
                    Slider(value = thickness, onValueChange = { thickness = it }, valueRange = 1f..8f)
                    Text("${thickness.toInt()} px", color = Cyan, fontSize = 12.sp)
                }

                Spacer(Modifier.height(14.dp))
                PanelCard {
                    Text(if (isPersian) "حالت‌ها" else "Modes", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    OutlinedButton(onClick = { showInfo = true }, modifier = Modifier.fillMaxWidth()) {
                        Text(if (isPersian) "ورود به حالت تمرین تصاویر" else "Open screenshot training mode")
                    }
                    Text(
                        if (isPersian) "تنظیمات این نسخه فعلاً در خود برنامه ذخیره می‌شوند؛ اتصال واقعی پنل شناور و تحلیل تصویر در مرحله توسعه بعدی انجام می‌شود."
                        else "Settings are currently held in the app UI. The actual floating panel and image analysis will be implemented in the next development phase.",
                        color = Muted, fontSize = 11.sp
                    )
                }

                Spacer(Modifier.weight(1f))
                Text(
                    if (isPersian) "نسخه 0.2.0 • بدون سیستم لایسنس در این مرحله"
                    else "Version 0.2.0 • No licensing system in this phase",
                    color = Muted, fontSize = 11.sp, textAlign = TextAlign.Center
                )

                if (showInfo) {
                    AlertDialog(
                        onDismissRequest = { showInfo = false },
                        title = { Text(if (isPersian) "توضیح نسخه فعلی" else "Current build information") },
                        text = {
                            Text(
                                if (isPersian) "این نسخه برای آماده‌سازی رابط و تنظیمات اولیه است. هنوز خطوط روی بازی رسم نمی‌شوند و مجوز اندروید به‌تنهایی قابلیت Overlay را پیاده‌سازی نمی‌کند."
                                else "This build prepares the UI and initial controls. It does not yet draw guides over the game; Android permission alone does not implement the overlay service."
                            )
                        },
                        confirmButton = {
                            TextButton(onClick = { showInfo = false }) {
                                Text(if (isPersian) "متوجه شدم" else "OK")
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun PanelCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Column(Modifier.padding(17.dp), content = content)
    }
}
