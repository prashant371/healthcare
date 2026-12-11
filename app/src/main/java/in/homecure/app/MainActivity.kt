package \`in\`.homecure.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF17324D)
private val Navy = Color(0xFF123B5D)
private val Teal = Color(0xFF16866F)
private val Mint = Color(0xFFE8F5F0)
private val Canvas = Color(0xFFF5F8FA)
private val Muted = Color(0xFF647487)
private val Line = Color(0xFFE5EBF0)

private data class HomeService(val name: String, val description: String, val symbol: String, val category: String)

private val services = listOf(
    HomeService("Nursing care", "Qualified nursing support, wound dressing and post-surgical care.", "✚", "CARE"),
    HomeService("Doctor at home", "Consultations by appropriately qualified doctors.", "＋", "CLINICAL"),
    HomeService("Lab tests", "Convenient home sample collection and diagnostic tests.", "⌕", "DIAGNOSTICS"),
    HomeService("Elderly care", "Companionship, hygiene and mobility assistance.", "♡", "CARE"),
    HomeService("Health monitoring", "BP, glucose and SpO₂ monitoring with report coordination.", "⌁", "MONITORING"),
    HomeService("Equipment rentals", "Hospital beds, wheelchairs, oxygen equipment and more.", "▣", "RENTALS")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Navy, secondary = Teal, background = Canvas, surface = Color.White, onPrimary = Color.White, onSurface = Ink)) {
                HomeCureApp()
            }
        }
    }
}

@Composable
private fun HomeCureApp() {
    var screen by remember { mutableStateOf("HOME") }
    var role by remember { mutableStateOf("CUSTOMER") }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var selectedService by remember { mutableStateOf<HomeService?>(null) }
    var bookingMessage by remember { mutableStateOf("") }
    val bookings = remember { mutableStateListOf<String>() }

    Surface(Modifier.fillMaxSize(), color = Canvas) {
        Column(Modifier.fillMaxSize()) {
            AppHeader(onHome = { screen = if (role == "PROVIDER") "PROVIDER_HOME" else "CUSTOMER_HOME" })
            Box(Modifier.weight(1f)) {
                Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    when (screen) {
                        "HOME" -> LandingScreen({ role = "CUSTOMER"; screen = "AUTH" }, { role = "PROVIDER"; screen = "AUTH" })
                        "AUTH" -> AuthScreen(role, name, { name = it }, phone, { phone = it }, email, { email = it }, password, { password = it },
                            { screen = if (role == "CUSTOMER") "CUSTOMER_HOME" else "PROVIDER_HOME" }, { screen = "HOME" })
                        "CUSTOMER_HOME" -> CustomerDashboard(name, { selectedService = it; screen = "BOOKING" }, { screen = "MY_BOOKINGS" }, { screen = "PROFILE" })
                        "BOOKING" -> BookingScreen(selectedService, address, { address = it }, date, { date = it }, notes, { notes = it }, {
                            val serviceName = selectedService?.name ?: "Healthcare service"
                            bookings.add("$serviceName • $date • $address")
                            bookingMessage = "Your demo request has been saved on this device. It has not been sent to HomeCure."
                            screen = "BOOKING_DONE"
                        }, { screen = "CUSTOMER_HOME" })
                        "BOOKING_DONE" -> ConfirmationScreen(bookingMessage, { screen = "MY_BOOKINGS" }, { screen = "CUSTOMER_HOME" })
                        "MY_BOOKINGS" -> BookingsScreen(bookings) { screen = "CUSTOMER_HOME" }
                        "PROFILE" -> ProfileScreen(name, phone, email) { screen = "CUSTOMER_HOME" }
                        "PROVIDER_HOME" -> ProviderDashboard(name, { screen = "PROVIDER_PROFILE" }, { screen = "HOME" })
                        "PROVIDER_PROFILE" -> ProviderProfile(name) { screen = "PROVIDER_HOME" }
                    }
                }
            }
            if (screen == "CUSTOMER_HOME" || screen == "MY_BOOKINGS" || screen == "PROFILE") {
                BottomBar(screen, { screen = "CUSTOMER_HOME" }, { screen = "MY_BOOKINGS" }, { screen = "PROFILE" })
            } else if (screen == "PROVIDER_HOME" || screen == "PROVIDER_PROFILE") {
                BottomBar(screen, { screen = "PROVIDER_HOME" }, { screen = "PROVIDER_PROFILE" }, { screen = "PROVIDER_PROFILE" }, true)
            }
        }
    }
}

@Composable
private fun AppHeader(onHome: () -> Unit) {
    Row(Modifier.fillMaxWidth().background(Navy).padding(horizontal = 20.dp, vertical = 15.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("homecure", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.7).sp)
            Text("CARE AT HOME. COMFORT LIKE FAMILY.", color = Color.White.copy(alpha = 0.78f), fontSize = 9.sp, letterSpacing = 1.sp)
        }
        TextButton(onClick = onHome) { Text("Home", color = Color.White, fontWeight = FontWeight.SemiBold) }
    }
}

@Composable
private fun LandingScreen(onCustomer: () -> Unit, onProvider: () -> Unit) {
    Spacer(Modifier.height(8.dp))
    Surface(shape = RoundedCornerShape(28.dp), color = Navy) {
        Column(Modifier.fillMaxWidth().padding(24.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
            Surface(color = Color.White.copy(alpha = 0.12f), shape = RoundedCornerShape(50.dp)) {
                Text("YOUR HEALTH, OUR PRIORITY", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
            }
            Text("Care that feels\ncloser to home.", color = Color.White, fontSize = 32.sp, lineHeight = 38.sp, fontWeight = FontWeight.Bold)
            Text("Discover trusted healthcare services delivered with care, comfort and convenience.", color = Color.White.copy(alpha = 0.82f), fontSize = 14.sp, lineHeight = 21.sp)
            Button(onClick = onCustomer, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(15.dp), colors = ButtonDefaults.buttonColors(containerColor = Teal)) {
                Text("Explore home healthcare  →", fontWeight = FontWeight.Bold)
            }
        }
    }
    SectionTitle("How can we help?", "Choose how you want to use HomeCure")
    RoleCard("I'm looking for care", "Browse services and request a home visit", "♡", onCustomer)
    RoleCard("I'm a healthcare professional", "Access your provider workspace", "✚", onProvider)
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("✓", color = Teal, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("Your care journey starts with a simple request.", color = Muted, fontSize = 12.sp)
    }
    InfoCard("Need emergency help?", "HomeCure is not an emergency service. For urgent or life-threatening situations, contact local emergency services.")
}

@Composable
private fun AuthScreen(role: String, name: String, onName: (String) -> Unit, phone: String, onPhone: (String) -> Unit, email: String, onEmail: (String) -> Unit, password: String, onPassword: (String) -> Unit, onContinue: () -> Unit, onBack: () -> Unit) {
    SectionTitle(if (role == "CUSTOMER") "Welcome to HomeCure" else "Provider sign in", "Enter your details to continue")
    FormField("Full name", name, onName)
    FormField("Mobile number", phone, onPhone)
    FormField("Email address", email, onEmail)
    FormField("Password (demo only)", password, onPassword)
    InfoCard("Demo access", "Secure sign-in, OTP delivery and account verification are not connected yet. Do not use a real password here.")
    PrimaryAction("Continue", onContinue)
    SecondaryAction("Go back", onBack)
}

@Composable
private fun CustomerDashboard(name: String, onBook: (HomeService) -> Unit, onBookings: () -> Unit, onProfile: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(13.dp)) {
        Text(if (name.isBlank()) "Good day 👋" else "Hello, $name 👋", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("What care do you need today?", color = Muted, fontSize = 14.sp)
        Surface(shape = RoundedCornerShape(20.dp), color = Mint) {
            Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("Care, made convenient", color = Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Text("Healthcare support, right at your doorstep.", color = Muted, fontSize = 12.sp, lineHeight = 17.sp)
                }
                Text("✚", color = Teal, fontSize = 36.sp, fontWeight = FontWeight.Bold)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickAction("My bookings", "▤", onBookings, Modifier.weight(1f))
            QuickAction("My profile", "◉", onProfile, Modifier.weight(1f))
        }
        SectionTitle("Our services", "Choose a service to get started")
        services.forEach { service -> ServiceCard(service) { onBook(service) } }
        InfoCard("A quick reminder", "Service availability and final pricing are confirmed by HomeCure. This prototype does not submit real bookings.")
    }
}

@Composable
private fun ProviderDashboard(name: String, onProfile: () -> Unit, onBack: () -> Unit) {
    Text(if (name.isBlank()) "Provider workspace" else "Welcome, $name", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
    Text("Your professional home base", color = Muted, fontSize = 14.sp)
    Surface(shape = RoundedCornerShape(20.dp), color = Mint) {
        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("PROFILE STATUS", color = Teal, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text("Complete your professional profile", color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text("Your qualifications must be reviewed before you can receive live assignments.", color = Muted, fontSize = 13.sp, lineHeight = 19.sp)
            Button(onClick = onProfile, colors = ButtonDefaults.buttonColors(containerColor = Teal), shape = RoundedCornerShape(12.dp)) { Text("Complete profile  →") }
        }
    }
    SectionTitle("Your workspace", "Tools for your care practice")
    InfoCard("Assigned visits", "No live assignments yet. Approved jobs will appear here once provider and admin services are connected.")
    InfoCard("Availability", "Your schedule and availability controls will be connected to the provider service.")
    InfoCard("Verification", "HomeCure must verify your identity, qualifications and applicable registrations before patient assignments.")
    SecondaryAction("Back to role selection", onBack)
}

@Composable
private fun ServiceCard(service: HomeService, onBook: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Surface(shape = RoundedCornerShape(14.dp), color = Mint, modifier = Modifier.size(48.dp)) {
                    Box(contentAlignment = Alignment.Center) { Text(service.symbol, color = Teal, fontSize = 25.sp, fontWeight = FontWeight.Bold) }
                }
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(service.name, color = Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(service.category, color = Teal, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                }
            }
            Text(service.description, color = Muted, fontSize = 13.sp, lineHeight = 19.sp)
            OutlinedButton(onClick = onBook, modifier = Modifier.fillMaxWidth().height(44.dp), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Navy)) {
                Text(if (service.category == "RENTALS") "Request equipment" else "View service & book", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun BookingScreen(service: HomeService?, address: String, onAddress: (String) -> Unit, date: String, onDate: (String) -> Unit, notes: String, onNotes: (String) -> Unit, onSubmit: () -> Unit, onBack: () -> Unit) {
    SectionTitle("Request a service", "Share a few details to get started")
    InfoCard(service?.name ?: "Selected service", service?.description ?: "")
    FormField("Full service address", address, onAddress)
    FormField("Preferred date and time", date, onDate, "e.g. 20 Dec, 10:00 AM")
    FormField("Additional notes (optional)", notes, onNotes)
    InfoCard("Please note", "Availability and final pricing must be confirmed by HomeCure. Avoid entering sensitive medical details in this demo form.")
    PrimaryAction("Submit demo request", onSubmit)
    SecondaryAction("Cancel", onBack)
}

@Composable
private fun ConfirmationScreen(message: String, onBookings: () -> Unit, onHome: () -> Unit) {
    Spacer(Modifier.height(20.dp))
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Surface(shape = CircleShape, color = Mint, modifier = Modifier.size(76.dp)) {
            Box(contentAlignment = Alignment.Center) { Text("✓", color = Teal, fontSize = 38.sp, fontWeight = FontWeight.Bold) }
        }
    }
    Text("Request saved", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
    Text(message, color = Muted, fontSize = 14.sp, lineHeight = 21.sp, textAlign = TextAlign.Center)
    PrimaryAction("View my bookings", onBookings)
    SecondaryAction("Back to home", onHome)
}

@Composable
private fun BookingsScreen(bookings: List<String>, onBack: () -> Unit) {
    SectionTitle("My bookings", "Keep track of your service requests")
    if (bookings.isEmpty()) InfoCard("Nothing here yet", "Your requested services will appear here.")
    else bookings.forEachIndexed { index, booking -> InfoCard("Request #" + (index + 1) + " · Demo status: Requested", booking) }
    SecondaryAction("Back to services", onBack)
}

@Composable
private fun ProfileScreen(name: String, phone: String, email: String, onBack: () -> Unit) {
    SectionTitle("My profile", "Your details for this demo session")
    InfoCard("Full name", name.ifBlank { "Not provided" })
    InfoCard("Mobile number", phone.ifBlank { "Not provided" })
    InfoCard("Email address", email.ifBlank { "Not provided" })
    SecondaryAction("Back to home", onBack)
}

@Composable
private fun ProviderProfile(name: String, onBack: () -> Unit) {
    var qualification by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var serviceArea by remember { mutableStateOf("") }
    SectionTitle("Professional profile", "Tell us about your qualifications")
    InfoCard("Provider name", name.ifBlank { "Not provided" })
    FormField("Qualification / registration", qualification, { qualification = it })
    FormField("Years of experience", experience, { experience = it })
    FormField("Service area", serviceArea, { serviceArea = it })
    InfoCard("Verification required", "These demo details are not uploaded. HomeCure must verify identity and professional credentials before assignments.")
    PrimaryAction("Save demo profile", onBack)
    SecondaryAction("Cancel", onBack)
}

@Composable
private fun BottomBar(selected: String, onHome: () -> Unit, onBookings: () -> Unit, onProfile: () -> Unit, provider: Boolean = false) {
    Surface(color = Color.White, shadowElevation = 8.dp) {
        Row(Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 10.dp, vertical = 8.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
            BottomItem("Home", "⌂", selected == if (provider) "PROVIDER_HOME" else "CUSTOMER_HOME", onHome)
            if (!provider) BottomItem("Bookings", "▤", selected == "MY_BOOKINGS", onBookings)
            BottomItem(if (provider) "Profile" else "Account", "◉", selected == "PROFILE" || selected == "PROVIDER_PROFILE", onProfile)
        }
    }
}

@Composable
private fun BottomItem(label: String, symbol: String, active: Boolean, onClick: () -> Unit) {
    TextButton(onClick = onClick) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(symbol, color = if (active) Teal else Muted, fontSize = 19.sp)
            Text(label, color = if (active) Teal else Muted, fontSize = 10.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal)
        }
    }
}

@Composable
private fun RoleCard(title: String, subtitle: String, symbol: String, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(13.dp)) {
            Surface(shape = RoundedCornerShape(13.dp), color = Mint, modifier = Modifier.size(46.dp)) {
                Box(contentAlignment = Alignment.Center) { Text(symbol, color = Teal, fontSize = 24.sp) }
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(subtitle, color = Muted, fontSize = 12.sp, lineHeight = 17.sp)
            }
            Text("›", color = Teal, fontSize = 27.sp)
        }
    }
}

@Composable
private fun QuickAction(label: String, symbol: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(onClick = onClick, modifier = modifier.height(58.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Navy)) {
        Text("$symbol  $label", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold, lineHeight = 27.sp)
        Text(subtitle, color = Muted, fontSize = 13.sp, lineHeight = 18.sp)
    }
}

@Composable
private fun FormField(label: String, value: String, onValueChange: (String) -> Unit, hint: String = "") {
    OutlinedTextField(
        value = value, onValueChange = onValueChange, modifier = Modifier.fillMaxWidth(),
        label = { Text(label) }, placeholder = { if (hint.isNotBlank()) Text(hint) },
        shape = RoundedCornerShape(14.dp), singleLine = label != "Additional notes (optional)",
        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Teal, focusedLabelColor = Teal, unfocusedBorderColor = Line)
    )
}

@Composable
private fun PrimaryAction(label: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Teal)) {
        Text(label, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

@Composable
private fun SecondaryAction(label: String, onClick: () -> Unit) {
    OutlinedButton(onClick = onClick, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Navy), border = androidx.compose.foundation.BorderStroke(1.dp, Line)) {
        Text(label, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun InfoCard(title: String, body: String) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(17.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title, color = Ink, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text(body, color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}
