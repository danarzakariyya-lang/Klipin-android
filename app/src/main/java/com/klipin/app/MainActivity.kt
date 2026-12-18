
package com.klipin.app

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

private val Bg = Color(0xFF151619)
private val Panel = Color(0xFF202124)
private val Orange = Color(0xFFFF5718)
private val Muted = Color(0xFFAAAAAA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KlipinApp() }
    }
}

@Composable
fun KlipinApp() {
    var tab by remember { mutableIntStateOf(0) }
    var status by remember { mutableStateOf("Belum ada video dipilih") }

    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) status = "Video berhasil dipilih"
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Orange,
        background = Bg,
        surface = Panel
    )) {
        Scaffold(
            containerColor = Bg,
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF111215)) {
                    val labels = listOf("Beranda", "Klip saya", "Kredit", "Akun")
                    val icons = listOf(
                        Icons.Default.Home,
                        Icons.Default.VideoLibrary,
                        Icons.Default.Bolt,
                        Icons.Default.Person
                    )
                    labels.forEachIndexed { i, label ->
                        NavigationBarItem(
                            selected = tab == i,
                            onClick = { tab = i },
                            icon = { Icon(icons[i], null) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        ) { padding ->
            if (tab == 0) {
                LazyColumn(
                    modifier = Modifier.padding(padding).fillMaxSize(),
                    contentPadding = PaddingValues(18.dp),
                    verticalArrangement = Arrangement.spacedBy(17.dp)
                ) {
                    item {
                        Text("▶ Klipin", fontSize = 27.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White)
                    }
                    item {
                        Text("Halo, Pengguna", fontSize = 23.sp,
                            color = Color.White)
                    }
                    item {
                        Card(colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF29251F)
                        )) {
                            Row(
                                Modifier.fillMaxWidth().padding(17.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text("Belum ada kredit",
                                        fontWeight = FontWeight.Bold)
                                    Text("Gunakan Klipin versi gratis",
                                        color = Muted)
                                }
                                Text("GRATIS", color = Orange)
                            }
                        }
                    }
                    item {
                        Card(colors = CardDefaults.cardColors(
                            containerColor = Panel
                        )) {
                            Column(Modifier.padding(18.dp)) {
                                Text("Buat klip baru",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(12.dp))
                                Text("Pilih video dari galeri.",
                                    color = Muted)
                                Spacer(Modifier.height(14.dp))
                                Button(
                                    onClick = {
                                        picker.launch(arrayOf("video/*"))
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Orange
                                    )
                                ) {
                                    Icon(Icons.Default.Upload, null)
                                    Spacer(Modifier.width(8.dp))
                                    Text("Upload video")
                                }
                                Text(status, color = Muted)
                            }
                        }
                    }
                    item {
                        Text("Pilih cara membuat klip",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold)
                    }
                    item {
                        Feature("Auto Klip AI",
                            "AI mencari momen menarik secara otomatis.")
                    }
                    item {
                        Feature("Klip Sesuai Brief",
                            "Buat klip berdasarkan instruksi.")
                    }
                    item {
                        Feature("Potong Klip",
                            "Tentukan sendiri bagian video.")
                    }
                }
            } else {
                Column(Modifier.padding(padding).padding(20.dp)) {
                    Text(
                        listOf("Beranda", "Klip saya", "Kredit", "Akun")[tab],
                        fontSize = 25.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun Feature(title: String, subtitle: String) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable {},
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(17.dp)) {
            Text(title, fontWeight = FontWeight.Bold,
                fontSize = 17.sp)
            Text(subtitle, color = Muted)
        }
    }
}
