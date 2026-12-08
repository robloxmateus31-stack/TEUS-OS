package com.mateus.os

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.input.key.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.random.Random

private val Gold = Color(0xFFFFC84A)
private val DeepGold = Color(0xFF9B6815)
private val Black = Color(0xFF050505)
private val Panel = Color(0xE6100D08)

data class AppEntry(val label: String, val packageName: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility = (
            android.view.View.SYSTEM_UI_FLAG_FULLSCREEN or
            android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        )
        setContent { MateusOS() }
    }
}

@Composable
fun MateusOS() {
    val context = LocalContext.current
    var page by remember { mutableStateOf("home") }
    var zoom by remember { mutableIntStateOf(0) }
    var selectedPackage by remember { mutableStateOf("") }

    val pinned = remember {
        listOf(
            AppEntry("YouTube", "com.google.android.youtube.tv"),
            AppEntry("Netflix", "com.netflix.ninja"),
            AppEntry("Google Play Store", "com.android.vending"),
            AppEntry("Prime Video", "com.amazon.amazonvideo.livingroom")
        )
    }

    fun launchApp(pkg: String) {
        val intent = context.packageManager.getLaunchIntentForPackage(pkg)
        if (intent != null) context.startActivity(intent)
        else android.widget.Toast.makeText(context, "Aplicativo não encontrado. Verifique se está instalado.", android.widget.Toast.LENGTH_SHORT).show()
    }

    BackHandler(enabled = page != "home") { page = "home" }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Gold,
            background = Black,
            surface = Panel,
            onPrimary = Black,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Box(Modifier.fillMaxSize().background(Black)) {
            Image(
                painter = painterResource(id = R.drawable.gold_wallpaper),
                contentDescription = "Papel de parede dourado MATEUS OS",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alpha = 0.78f
            )
            Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.18f)))
            MatrixRain()
            when (page) {
                "apps" -> AppsPage(
                    onBack = { page = "home" },
                    onLaunch = { launchApp(it) }
                )
                "settings" -> SettingsPage(
                    zoom = zoom,
                    onZoom = { zoom = (zoom + 1) % 3 },
                    onBack = { page = "home" }
                )
                else -> HomePage(
                    pinned = pinned,
                    zoom = zoom,
                    onLaunch = { launchApp(it) },
                    onApps = { page = "apps" },
                    onSettings = { page = "settings" },
                    onZoom = { zoom = (zoom + 1) % 3 }
                )
            }
        }
    }
}

@Composable
fun MatrixRain() {
    val symbols = remember { listOf("한", "글", "字", "あ", "カ", "マ", "龍", "天", "月", "金", "星", "水", "火") }
    val drops = remember {
        List(54) { index ->
            RainDrop(
                x = index / 54f,
                y = Random.nextFloat(),
                speed = Random.nextFloat() * 0.18f + 0.06f,
                symbol = symbols.random()
            )
        }
    }
    var tick by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(45)
            tick += 0.012f
        }
    }
    Canvas(Modifier.fillMaxSize()) {
        drops.forEachIndexed { index, drop ->
            val y = (drop.y + tick * drop.speed * 12f) % 1.15f
            drawContext.canvas.nativeCanvas.drawText(
                drop.symbol,
                drop.x * size.width,
                y * size.height,
                android.graphics.Paint().apply {
                    color = android.graphics.Color.argb(
                        if (index % 4 == 0) 220 else 105,
                        255, 190, 55
                    )
                    textSize = if (index % 5 == 0) 22f else 16f
                    isAntiAlias = true
                    setShadowLayer(9f, 0f, 0f, android.graphics.Color.rgb(255, 170, 20))
                }
            )
        }
    }
}

private data class RainDrop(val x: Float, val y: Float, val speed: Float, val symbol: String)

@Composable
fun HomePage(
    pinned: List<AppEntry>,
    zoom: Int,
    onLaunch: (String) -> Unit,
    onApps: () -> Unit,
    onSettings: () -> Unit,
    onZoom: () -> Unit
) {
    val scale = when (zoom) { 1 -> 1.12f; 2 -> 1.24f; else -> 1f }
    Column(
        Modifier.fillMaxSize().padding(horizontal = 42.dp, vertical = 26.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("♛  MATEUS OS", color = Gold, fontSize = (34 * scale).sp, fontWeight = FontWeight.Black)
                Text("GOLD EDITION  •  SEJA BEM-VINDO", color = Gold.copy(alpha = .85f), fontSize = 12.sp, letterSpacing = 5.sp)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(java.util.Date()), color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(28.dp))
                GoldAction("⚙", "Configurações", onSettings)
            }
        }

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            pinned.forEachIndexed { index, app ->
                AppTile(
                    app = app,
                    modifier = Modifier.weight(1f),
                    featured = index == 0,
                    onClick = { onLaunch(app.packageName) }
                )
            }
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            GoldAction("▦", "Ver mais aplicativos", onApps)
            Text("♛", color = Gold, fontSize = 38.sp)
            GoldAction("⌕", "Zoom  $zoom", onZoom)
        }
    }
}

@Composable
fun AppTile(app: AppEntry, modifier: Modifier = Modifier, featured: Boolean, onClick: () -> Unit) {
    var focused by remember { mutableStateOf(false) }
    Column(
        modifier
            .height(158.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xE90B0906))
            .border(if (focused || featured) 2.dp else 1.dp, if (focused || featured) Gold else DeepGold.copy(alpha = .5f), RoundedCornerShape(18.dp))
            .onFocusChanged { focused = it.isFocused }
            .clickable(onClick = onClick)
            .focusable()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            when (app.label) {
                "YouTube" -> "▶"
                "Netflix" -> "N"
                "Google Play Store" -> "▶"
                else -> "prime"
            },
            color = when (app.label) {
                "YouTube" -> Color(0xFFFF3333)
                "Netflix" -> Color(0xFFE50914)
                "Google Play Store" -> Color(0xFF44C6A5)
                else -> Color(0xFF55B8FF)
            },
            fontSize = if (app.label == "Netflix") 55.sp else 42.sp,
            fontWeight = FontWeight.Black
        )
        Spacer(Modifier.height(8.dp))
        Text(app.label, color = Color.White, fontSize = 15.sp, textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun GoldAction(symbol: String, label: String, onClick: () -> Unit) {
    Row(
        Modifier.clip(RoundedCornerShape(14.dp))
            .background(Panel)
            .border(1.dp, DeepGold, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .focusable()
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(symbol, color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(10.dp))
        Text(label, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun AppsPage(onBack: () -> Unit, onLaunch: (String) -> Unit) {
    val context = LocalContext.current
    val apps = remember {
        val pm = context.packageManager
        pm.getInstalledApplications(0)
            .mapNotNull { info ->
                val launch = pm.getLaunchIntentForPackage(info.packageName)
                if (launch != null && info.packageName != context.packageName)
                    AppEntry(pm.getApplicationLabel(info).toString(), info.packageName)
                else null
            }
            .distinctBy { it.packageName }
            .sortedBy { it.label.lowercase() }
    }
    Column(Modifier.fillMaxSize().padding(30.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("TODOS OS APLICATIVOS", color = Gold, fontSize = 27.sp, fontWeight = FontWeight.Bold)
            GoldAction("←", "Voltar", onBack)
        }
        Spacer(Modifier.height(18.dp))
        if (apps.isEmpty()) {
            Text("Nenhum aplicativo disponível para abrir.", color = Color.White)
        } else {
            LazyVerticalGrid(columns = GridCells.Adaptive(150.dp), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(apps) { app ->
                    Column(
                        Modifier.height(100.dp).clip(RoundedCornerShape(14.dp))
                            .background(Panel).border(1.dp, DeepGold, RoundedCornerShape(14.dp))
                            .clickable { onLaunch(app.packageName) }.focusable().padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("◇", color = Gold, fontSize = 25.sp)
                        Text(app.label, color = Color.White, textAlign = TextAlign.Center, maxLines = 2)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsPage(zoom: Int, onZoom: () -> Unit, onBack: () -> Unit) {
    val context = LocalContext.current
    Column(Modifier.fillMaxSize().padding(36.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("CONFIGURAÇÕES", color = Gold, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            GoldAction("←", "Voltar", onBack)
        }
        GoldAction("＋", "Aumentar zoom  •  nível atual: $zoom", onZoom)
        GoldAction("⚙", "Configurações do Android", {
            context.startActivity(Intent(Settings.ACTION_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        })
        Text("MATEUS OS GOLD EDITION  •  Versão 1.0", color = Gold.copy(alpha = .7f), fontSize = 12.sp)
    }
}
