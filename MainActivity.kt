package com.klipin.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF151619)
private val Panel = Color(0xFF202124)
private val Orange = Color(0xFFFF5718)
private val Muted = Color(0xFFAAAAB0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KlipinApp() }
    }
}

@Composable
fun KlipinApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedVideo by remember { mutableStateOf<Uri?>(null) }
    var status by remember { mutableStateOf("Belum ada video dipilih") }
    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedVideo = uri
            status = "Video berhasil dipilih"
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Orange,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Bg,
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF111215)) {
                    val labels = listOf("Beranda", "Klip saya", "Kredit", "Akun")
                    val icons = listOf(Icons.Default.Home, Icons.Default.VideoLibrary,
                        Icons.Default.Bolt, Icons.Default.Person)
                    labels.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = { Icon(icons[index], null) },
                            label = { Text(label, fontSize = 11.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color.White,
                                selectedTextColor = Color.White,
                                indicatorColor = Color(0xFF303136),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (selectedTab) {
                0 -> HomeScreen(
                    modifier = Modifier.padding(padding),
                    status = status,
                    onPick = { picker.launch(arrayOf("video/*")) },
                    onFeature = { status = it }
                )
                1 -> SimpleScreen("Klip saya", "Hasil klip yang kamu buat akan muncul di sini.",
                    Modifier.padding(padding))
                2 -> SimpleScreen("Kredit", "Versi ini disiapkan tanpa sistem kredit berbayar.",
                    Modifier.padding(padding))
                else -> SimpleScreen("Akun", "Pengaturan akun Klipin.",
                    Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    status: String,
    onPick: () -> Unit,
    onFeature: (String) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().background(Bg),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 20.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("▶", color = Orange, fontSize = 27.sp, fontWeight = FontWeight.Black)
                Spacer(Modifier.width(9.dp))
                Text("Klipin", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.weight(1f))
                Text("⚡ 0", color = Color(0xFFFF8585),
                    modifier = Modifier.background(Panel, CircleShape).padding(horizontal = 14.dp, vertical = 8.dp))
                Spacer(Modifier.width(8.dp))
                Text("J", modifier = Modifier.background(Color(0xFF493326), CircleShape).padding(12.dp))
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Halo, Pengguna", fontSize = 23.sp, color = Muted)
                Spacer(Modifier.weight(1f))
                Text("● Belum aktif", color = Color(0xFFFFC928), fontSize = 12.sp)
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth().background(Color(0xFF24211D), RoundedCornerShape(18.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text("Belum ada kredit", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Text("Versi gratis Klipin", color = Muted, fontSize = 13.sp)
                }
                Text("GRATIS", color = Color.White, fontWeight = FontWeight.Bold,
                    modifier = Modifier.background(Orange, RoundedCornerShape(12.dp)).padding(horizontal = 15.dp, vertical = 11.dp))
            }
        }
        item {
            Column(
                Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(22.dp)).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Buat klip baru", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Pilih video dari galeri untuk mulai membuat klip.", color = Muted)
                Row(
                    Modifier.fillMaxWidth().background(Bg, RoundedCornerShape(14.dp)).padding(13.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Link, null, tint = Muted)
                    Spacer(Modifier.width(8.dp))
                    Text("Link Google Drive (segera hadir)", color = Muted, fontSize = 13.sp)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = onPick, modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Orange),
                        shape = RoundedCornerShape(14.dp)) {
                        Icon(Icons.Default.AutoAwesome, null)
                        Spacer(Modifier.width(6.dp))
                        Text("Upload video")
                    }
                }
                Text(status, color = Muted, fontSize = 12.sp)
            }
        }
        item { Text("Pilih cara membuat klip", fontWeight = FontWeight.Bold, fontSize = 18.sp) }
        item {
            Column(Modifier.background(Panel, RoundedCornerShape(20.dp))) {
                FeatureRow("▣", "Auto Klip AI", "AI mencari momen menarik secara otomatis.", onClick = { onFeature("Auto Klip AI dipilih. Mesin analisis AI akan ditambahkan pada tahap berikutnya.") })
                HorizontalDivider(color = Color(0xFF303136))
                FeatureRow("▤", "Klip Sesuai Brief", "Buat klip berdasarkan instruksi dan kebutuhan.", onClick = { onFeature("Klip Sesuai Brief dipilih. Fitur brief akan ditambahkan berikutnya.") })
                HorizontalDivider(color = Color(0xFF303136))
                FeatureRow("✂", "Potong Klip", "Tentukan sendiri bagian video yang ingin dipotong.", onClick = { onFeature("Potong Klip dipilih. Pemotongan video akan diaktifkan pada tahap berikutnya.") })
            }
        }
        item {
            Row(
                Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.MenuBook, null, tint = Muted)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Baru pertama kali?", fontWeight = FontWeight.Bold)
                    Text("Panduan menggunakan Klipin.", color = Muted, fontSize = 13.sp)
                }
            }
        }
        item {
            Text("Klipin • versi awal 1.0", color = Color.Gray,
                modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                fontSize = 12.sp)
        }
    }
}

@Composable
fun FeatureRow(icon: String, title: String, subtitle: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, fontSize = 25.sp, modifier = Modifier.padding(end = 14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(subtitle, color = Muted, fontSize = 13.sp)
        }
        Icon(Icons.Default.ChevronRight, null, tint = Muted)
    }
}

@Composable
fun SimpleScreen(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().background(Bg).padding(22.dp)) {
        Text(title, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text(subtitle, color = Muted)
    }
}
