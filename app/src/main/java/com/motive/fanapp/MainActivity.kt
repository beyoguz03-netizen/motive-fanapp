package com.motive.fanapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF080808)
private val Panel = Color(0xFF171717)
private val White = Color(0xFFF5F5F5)
private val Muted = Color(0xFF9B9B9B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MotiveApp() }
    }
}

@Composable
fun MotiveApp() {
    var page by remember { mutableStateOf("Ana Sayfa") }
    var saved by remember { mutableStateOf(setOf<String>()) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Black, surface = Panel, primary = White,
        onBackground = White, onSurface = White
    )) {
        Scaffold(
            containerColor = Black,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = White) {
                    listOf(
                        Triple("Ana Sayfa", Icons.Default.Home, "Ana Sayfa"),
                        Triple("Albümler", Icons.Default.Album, "Albümler"),
                        Triple("Favoriler", Icons.Default.Favorite, "Favoriler"),
                        Triple("Hakkında", Icons.Default.Info, "Hakkında")
                    ).forEach { (label, icon, destination) ->
                        NavigationBarItem(
                            selected = page == destination,
                            onClick = { page = destination },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Black,
                                selectedTextColor = White,
                                indicatorColor = White,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (page) {
                "Ana Sayfa" -> Home(Modifier.padding(padding), onAlbums = { page = "Albümler" })
                "Albümler" -> Albums(Modifier.padding(padding), saved) { title ->
                    saved = if (title in saved) saved - title else saved + title
                }
                "Favoriler" -> Favorites(Modifier.padding(padding), saved)
                else -> About(Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun Home(modifier: Modifier = Modifier, onAlbums: () -> Unit) {
    LazyColumn(modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        item { Spacer(Modifier.height(28.dp))
            Text("MOTİVE", fontSize = 34.sp, fontWeight = FontWeight.Black, letterSpacing = 5.sp)
            Text("MÜZİK • KÜLTÜR • ARŞİV", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp)
        }
        item {
            Spacer(Modifier.height(26.dp))
            Box(
                Modifier.fillMaxWidth().height(300.dp)
                    .background(Panel, RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(R.drawable.motive_photo_1),
                    contentDescription = "Motive portresi",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    Modifier.fillMaxWidth().align(Alignment.BottomCenter)
                        .background(Color(0x99000000)).padding(18.dp)
                ) {
                    Column {
                        Text("MOTİVE", fontSize = 25.sp, fontWeight = FontWeight.Black, letterSpacing = 5.sp)
                        Text("FAN EXPERIENCE", color = White, fontSize = 10.sp, letterSpacing = 3.sp)
                    }
                }
            }
        }
        item {
            Spacer(Modifier.height(26.dp))
            Text("KEŞFET", fontSize = 12.sp, color = Muted, letterSpacing = 3.sp)
            Spacer(Modifier.height(12.dp))
            FeatureCard("Albümler ve projeler", "Diskografiyi keşfet", onAlbums)
        }
        item {
            Spacer(Modifier.height(20.dp))
            Text("FOTOĞRAF GALERİSİ", fontSize = 12.sp, color = Muted, letterSpacing = 3.sp)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(
                    R.drawable.motive_photo_2,
                    R.drawable.motive_photo_3,
                    R.drawable.motive_photo_4
                ).forEach { photo ->
                    Image(
                        painter = painterResource(photo),
                        contentDescription = "Motive fotoğrafı",
                        modifier = Modifier.weight(1f).height(145.dp)
                            .background(Panel, RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
            }
            Spacer(Modifier.height(22.dp))
            Text("MOTİVE HAKKINDA", fontSize = 12.sp, color = Muted, letterSpacing = 3.sp)
            Spacer(Modifier.height(8.dp))
            Text("Motive'nin müzik yolculuğunu, projelerini ve favori parçalarını tek yerde takip et.",
                color = White, fontSize = 15.sp, lineHeight = 23.sp)
            Spacer(Modifier.height(28.dp))
            Text("Bu uygulama bağımsız bir hayran projesidir; sanatçıyla resmî bağlantısı yoktur.",
                color = Muted, fontSize = 11.sp)
            Spacer(Modifier.height(22.dp))
        }
    }
}

@Composable
fun Albums(modifier: Modifier = Modifier, saved: Set<String>, onToggle: (String) -> Unit) {
    val albums = listOf(
        "22", "ÖZEL", "M.O.B", "ROMANTİK"
    )
    LazyColumn(modifier.fillMaxSize().padding(20.dp)) {
        item {
            Text("DİSKOGRAFİ", fontSize = 28.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
            Text("Projeleri keşfet ve favorilerine ekle.", color = Muted)
            Spacer(Modifier.height(20.dp))
        }
        items(albums.size) { index ->
            val album = albums[index]
            Row(
                Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    .background(Panel, RoundedCornerShape(16.dp)).clickable { onToggle(album) }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(58.dp).background(Color(0xFF303030), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center) {
                    Text(album.take(1), fontSize = 28.sp, fontWeight = FontWeight.Black)
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(album, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Text("Proje sayfası • İçerik yakında", color = Muted, fontSize = 12.sp)
                }
                Icon(
                    if (album in saved) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favoriye ekle",
                    tint = if (album in saved) White else Muted
                )
            }
        }
        item { Text("Not: Albüm ve parça bilgileri sonraki sürümde doğrulanmış kaynaklarla genişletilecek.",
            color = Muted, fontSize = 11.sp) }
    }
}

@Composable
fun Favorites(modifier: Modifier = Modifier, saved: Set<String>) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("FAVORİLER", fontSize = 28.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
        Spacer(Modifier.height(16.dp))
        if (saved.isEmpty()) {
            Text("Henüz favori eklemedin.", color = Muted)
            Text("Albümler bölümünden kalp simgesine dokun.", color = Muted, fontSize = 13.sp)
        } else saved.forEach { Text("♥  $it", modifier = Modifier.padding(vertical = 8.dp), fontSize = 17.sp) }
    }
}

@Composable
fun About(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("HAKKINDA", fontSize = 28.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
        Spacer(Modifier.height(18.dp))
        Text("MOTİVE", fontSize = 24.sp, fontWeight = FontWeight.Black)
        Spacer(Modifier.height(8.dp))
        Text("Türk rap müziği sanatçısı Motive hakkında hazırlanmış bağımsız hayran uygulaması.",
            color = White, lineHeight = 24.sp)
        Spacer(Modifier.height(18.dp))
        Text("Bu ilk sürümde ana sayfa, albüm alanı ve favoriler bulunur. Resmî görseller, şarkı sesleri ve logolar izinli kaynaklardan eklenmelidir.",
            color = Muted, fontSize = 13.sp, lineHeight = 20.sp)
    }
}

@Composable
fun FeatureCard(title: String, subtitle: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick).padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(subtitle, color = Muted, fontSize = 12.sp)
        }
        Icon(Icons.Default.ArrowForward, contentDescription = null)
    }
}
