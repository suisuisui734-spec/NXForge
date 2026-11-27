package com.nxforge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NXForgeApp() }
    }
}

private val forgeColors = darkColorScheme(
    primary = Color(0xFF67E8F9),
    secondary = Color(0xFF9D7CFF),
    background = Color(0xFF0A0D12),
    surface = Color(0xFF151B24)
)

@Composable
private fun NXForgeApp() {
    MaterialTheme(colorScheme = forgeColors) {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF0A0D12)) {
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("NXFORGE", color = Color(0xFF67E8F9), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("Forge your gaming experience", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    }
                    Text("v0.1.0", color = Color(0xFF9CA3AF), fontSize = 12.sp)
                }

                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF151B24), contentColor = Color.White), shape = RoundedCornerShape(20.dp)) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("PROJECT STATUS", color = Color(0xFF67E8F9), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Text("Frontend foundation", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "The app shell is ready for iterative development. Emulator core integration is not included yet.",
                            color = Color(0xFFB8C2CF),
                            fontSize = 14.sp
                        )
                    }
                }

                Text("QUICK ACCESS", color = Color(0xFF9CA3AF), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                ForgeTile("Game Library", "Game scanning and library management — planned")
                ForgeTile("Performance", "Profiles, frame pacing and device diagnostics — planned")
                ForgeTile("Controls", "Touch layout and external controller mapping — planned")
                ForgeTile("Graphics", "Renderer options and configuration — planned")

                Spacer(modifier = Modifier.weight(1f))
                Text("No games, firmware, keys, or proprietary core files are bundled.", color = Color(0xFF6B7280), fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun ForgeTile(title: String, detail: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF151B24)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            Text(detail, color = Color(0xFF9CA3AF), fontSize = 12.sp)
        }
    }
}
