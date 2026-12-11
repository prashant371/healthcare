package in.homecure.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF123B67)
private val Green = Color(0xFF269B58)
private val Pale = Color(0xFFF4F8FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = Navy,
                secondary = Green,
                background = Pale,
                surface = Color.White
            )) {
                HomeCureWelcome()
            }
        }
    }
}

@Composable
private fun HomeCureWelcome() {
    var selectedRole by remember { mutableStateOf<String?>(null) }

    Surface(modifier = Modifier.fillMaxSize(), color = Pale) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("⌂+", color = Green, fontSize = 52.sp, fontWeight = FontWeight.Bold)
            Text("HOME CURE", color = Navy, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
            Text("HEALTH CARE", color = Green, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            Text(
                "Care at Home, Comfort Like Family",
                color = Navy,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(52.dp))
            Text("Welcome to HomeCure", color = Navy, fontSize = 23.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("Choose how you want to continue", color = Color.DarkGray, fontSize = 14.sp)
            Spacer(Modifier.height(28.dp))
            RoleButton("I'm a Customer", "Book and manage home healthcare services") {
                selectedRole = "CUSTOMER"
            }
            Spacer(Modifier.height(14.dp))
            RoleButton("I'm a Staff Member", "Manage jobs and provide HomeCure services") {
                selectedRole = "PROVIDER"
            }
            Spacer(Modifier.height(24.dp))
            selectedRole?.let {
                Text(
                    "$it selected. Login and registration are the next implementation milestone.",
                    color = Navy,
                    textAlign = TextAlign.Center,
                    fontSize = 13.sp
                )
            }
            Spacer(Modifier.height(24.dp))
            Text(
                "For medical emergencies, contact local emergency services.",
                color = Color.Gray,
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun RoleButton(title: String, subtitle: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(76.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Navy),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(14.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {
            Text(title, fontWeight = FontWeight.Bold, color = Color.White)
            Text(subtitle, fontSize = 11.sp, color = Color.White.copy(alpha = 0.82f))
        }
    }
}
