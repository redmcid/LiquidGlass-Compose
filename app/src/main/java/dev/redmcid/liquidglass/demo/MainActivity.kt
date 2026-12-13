package dev.redmcid.liquidglass.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.redmcid.liquidglass.GlassThemeMode
import dev.redmcid.liquidglass.GlassTier
import dev.redmcid.liquidglass.LiquidGlassButton
import dev.redmcid.liquidglass.LiquidGlassCard
import dev.redmcid.liquidglass.LiquidGlassConfig
import dev.redmcid.liquidglass.LiquidGlassSlider
import dev.redmcid.liquidglass.LiquidGlassTheme
import dev.redmcid.liquidglass.LiquidGlassTopBar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppLogger.event(this, "MainActivity.onCreate")
        if (savedInstanceState == null && AppLogger.hasCrash(this)) {
            startActivity(android.content.Intent(this, CrashActivity::class.java))
            finish()
            return
        }
        setContent { LiquidGlassDemo(onOpenLogs = {
            AppLogger.event(this, "Buka log aplikasi")
            startActivity(android.content.Intent(this, CrashActivity::class.java))
        }) }
    }

    override fun onResume() {
        super.onResume()
        AppLogger.event(this, "MainActivity.onResume")
    }
}

@androidx.compose.runtime.Composable
private fun LiquidGlassDemo(onOpenLogs: () -> Unit) {
    val context = LocalContext.current
    var tier by remember { mutableStateOf(GlassTier.AUTO) }
    var themeMode by remember { mutableStateOf(GlassThemeMode.SYSTEM) }
    var isPlaying by remember { mutableStateOf(false) }
    var volume by remember { mutableFloatStateOf(0.68f) }
    val useDarkBackground = when (themeMode) {
        GlassThemeMode.SYSTEM -> isSystemInDarkTheme()
        GlassThemeMode.LIGHT -> false
        GlassThemeMode.DARK -> true
    }

    LiquidGlassTheme(LiquidGlassConfig(tier = tier, themeMode = themeMode)) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        if (useDarkBackground) {
                            listOf(Color(0xFF202226), Color(0xFF3C3F44), Color(0xFF25272B))
                        } else {
                            listOf(Color(0xFFD9DADD), Color(0xFFF1F1F2), Color(0xFFD3D5D8))
                        },
                    ),
                ),
        ) {
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 80.dp, end = 18.dp)
                    .background(
                        (if (useDarkBackground) Color.White else Color.Black).copy(alpha = 0.08f),
                        MaterialTheme.shapes.extraLarge,
                    )
                    .padding(52.dp),
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 28.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                LiquidGlassTopBar(title = "Liquid Glass")
                Text(
                    text = "Pilih tier",
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleSmall,
                )
                SelectorRow(
                    options = GlassTier.entries.toList(),
                    selected = tier,
                    label = { it.name.lowercase().replaceFirstChar(Char::uppercase) },
                    onSelected = {
                        tier = it
                        AppLogger.event(context, "Tier dipilih: ${it.name}")
                    },
                )
                Text(
                    text = "Tema",
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleSmall,
                )
                SelectorRow(
                    options = GlassThemeMode.entries.toList(),
                    selected = themeMode,
                    label = { it.name.lowercase().replaceFirstChar(Char::uppercase) },
                    onSelected = {
                        themeMode = it
                        AppLogger.event(context, "Tema dipilih: ${it.name}")
                    },
                )

                LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Kartu kaca", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "Permukaan transparan dan kilau tepi menyesuaikan tier serta tema yang dipilih.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Now playing", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Box(
                            Modifier
                                .background(
                                    Brush.linearGradient(listOf(Color(0xFF7E8CFF), Color(0xFFECA4D1))),
                                    MaterialTheme.shapes.large,
                                )
                                .padding(22.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Glass Waves", style = MaterialTheme.typography.titleSmall)
                            Text(
                                "Compose Collective",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        LiquidGlassButton(onClick = { isPlaying = !isPlaying }) {
                            Text(if (isPlaying) "Pause" else "Play")
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text("Volume ${(volume * 100).toInt()}%", fontSize = 13.sp)
                    LiquidGlassSlider(
                        value = volume,
                        onValueChange = { volume = it },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                LiquidGlassButton(
                    onClick = { isPlaying = !isPlaying },
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                ) {
                    Text(if (isPlaying) "Sedang diputar" else "Coba komponen")
                }
                LiquidGlassButton(
                    onClick = onOpenLogs,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                ) {
                    Text("Buka log aplikasi")
                }
            }
        }
    }
}

@androidx.compose.runtime.Composable
private fun <T> SelectorRow(
    options: List<T>,
    selected: T,
    label: (T) -> String,
    onSelected: (T) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        options.forEach { option ->
            LiquidGlassButton(
                onClick = { onSelected(option) },
                modifier = Modifier.weight(1f),
                enabled = true,
            ) {
                Text(
                    text = label(option),
                    fontSize = 12.sp,
                    color = if (option == selected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}
