package `in`.homecure.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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

private val Navy = Color(0xFF123B67)
private val Green = Color(0xFF269B58)
private val Pale = Color(0xFFF4F8FC)
private data class HomeService(val name: String, val description: String, val type: String)

private val services = listOf(
    HomeService("Nursing Care at Home", "Post-surgical care, wound dressing and qualified nursing support.", "CARE"),
    HomeService("Doctor Consultation at Home", "Home consultation by appropriately qualified doctors.", "CLINICAL"),
    HomeService("Lab Tests at Home", "Home sample collection and diagnostic tests.", "DIAGNOSTIC"),
    HomeService("Elderly and Palliative Care", "Companionship, hygiene and mobility assistance.", "CARE"),
    HomeService("Health Monitoring and Reports", "BP, glucose and SpO2 monitoring with report coordination.", "MONITORING"),
    HomeService("Medical Equipment Rentals", "Hospital beds, oxygen concentrators, wheelchairs and more.", "RENTAL")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = Navy, secondary = Green, background = Pale, surface = Color.White
            )) { HomeCureApp() }
        }
    }
}

@Composable
private fun HomeCureApp() {
    var screen by remember { mutableStateOf("HOME") }
    var role by remember { mutableStateOf("CUSTOMER") }
    var selectedService by remember { mutableStateOf<HomeService?>(null) }
    var customerName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var preferredDate by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var bookingMessage by remember { mutableStateOf("") }
    val bookings = remember { mutableStateListOf<String>() }

    Surface(Modifier.fillMaxSize(), color = Pale) {
        Column(Modifier.fillMaxSize()) {
            TopBar(onHome = { screen = "HOME" })
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                when (screen) {
                    "HOME" -> HomeScreen(
                        onCustomer = { role = "CUSTOMER"; screen = "AUTH" },
                        onProvider = { role = "PROVIDER"; screen = "AUTH" }
                    )
                    "AUTH" -> AuthScreen(role, customerName, { customerName = it }, phone, { phone = it },
                        email, { email = it }, password, { password = it },
                        { screen = if (role == "CUSTOMER") "CUSTOMER_HOME" else "PROVIDER_HOME" },
                        { screen = "HOME" })
                    "CUSTOMER_HOME" -> CustomerHome(customerName,
                        { selectedService = it; screen = "BOOKING" },
                        { screen = "MY_BOOKINGS" }, { screen = "PROFILE" })
                    "BOOKING" -> BookingScreen(selectedService, address, { address = it },
                        preferredDate, { preferredDate = it }, notes, { notes = it }, {
                            val serviceName = selectedService?.name ?: "Healthcare service"
                            bookings.add("$serviceName • $preferredDate • $address")
                            bookingMessage = "Your request is saved on this device only. Connect the backend before accepting real bookings."
                            screen = "BOOKING_DONE"
                        }, { screen = "CUSTOMER_HOME" })
                    "BOOKING_DONE" -> MessageScreen("Request saved", bookingMessage, "View my bookings",
                        { screen = "MY_BOOKINGS" }, { screen = "CUSTOMER_HOME" })
                    "MY_BOOKINGS" -> BookingsScreen(bookings) { screen = "CUSTOMER_HOME" }
                    "PROFILE" -> ProfileScreen(customerName, phone, email) { screen = "CUSTOMER_HOME" }
                    "PROVIDER_HOME" -> ProviderHome(customerName, { screen = "PROVIDER_PROFILE" }, { screen = "HOME" })
                    "PROVIDER_PROFILE" -> ProviderProfile(customerName) { screen = "PROVIDER_HOME" }
                }
            }
        }
    }
}

@Composable
private fun TopBar(onHome: () -> Unit) {
    Row(Modifier.fillMaxWidth().background(Navy).padding(horizontal = 18.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        Column {
            Text("HOME CURE", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
            Text("CARE AT HOME, COMFORT LIKE FAMILY", color = Color.White.copy(alpha = 0.8f), fontSize = 9.sp)
        }
        TextButton(onClick = onHome) { Text("Home", color = Color.White) }
    }
}

@Composable
private fun HomeScreen(onCustomer: () -> Unit, onProvider: () -> Unit) {
    Spacer(Modifier.height(35.dp))
    Text("⌂+", color = Green, fontSize = 58.sp, fontWeight = FontWeight.Bold)
    Text("Healthcare, at your doorstep", color = Navy, fontSize = 25.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
    Spacer(Modifier.height(10.dp))
    Text("Book trusted home healthcare services with a simple, guided experience.", color = Color.DarkGray, textAlign = TextAlign.Center)
    Spacer(Modifier.height(35.dp))
    PrimaryButton("I'm a Customer", "Explore services and request home care", onCustomer)
    Spacer(Modifier.height(14.dp))
    PrimaryButton("I'm a Provider", "Access your professional workspace", onProvider)
    Spacer(Modifier.height(30.dp))
    InfoCard("Important", "HomeCure is not an emergency service. For urgent or life-threatening situations, contact local emergency services.")
}

@Composable
private fun AuthScreen(
    role: String, name: String, onName: (String) -> Unit,
    phone: String, onPhone: (String) -> Unit, email: String, onEmail: (String) -> Unit,
    password: String, onPassword: (String) -> Unit, onContinue: () -> Unit, onBack: () -> Unit
) {
    ScreenHeading(if (role == "CUSTOMER") "Customer access" else "Provider access", "Enter your details to continue.")
    FormField("Full name", name, onName)
    FormField("Mobile number", phone, onPhone)
    FormField("Email address", email, onEmail)
    FormField("Password (demo only)", password, onPassword)
    InfoCard("Authentication setup", "This is a UI prototype. OTP delivery, password verification and secure account creation are not connected yet.")
    Spacer(Modifier.height(18.dp))
    PrimaryButton("Continue", "Demo navigation only", onContinue)
    TextButton(onClick = onBack) { Text("Back", color = Navy) }
}

@Composable
private fun CustomerHome(name: String, onBook: (HomeService) -> Unit, onBookings: () -> Unit, onProfile: () -> Unit) {
    ScreenHeading("Hello" + if (name.isBlank()) "" else ", $name", "What healthcare support do you need today?")
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedButton(onClick = onBookings, modifier = Modifier.weight(1f)) { Text("My bookings") }
        OutlinedButton(onClick = onProfile, modifier = Modifier.weight(1f)) { Text("My profile") }
    }
    Spacer(Modifier.height(18.dp))
    Text("Our services", color = Navy, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
    services.forEach { service ->
        Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(16.dp)) {
                Text(service.name, color = Navy, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(Modifier.height(5.dp))
                Text(service.description, color = Color.DarkGray, fontSize = 13.sp)
                Spacer(Modifier.height(10.dp))
                Button(onClick = { onBook(service) }, colors = ButtonDefaults.buttonColors(containerColor = Green)) {
                    Text(if (service.type == "RENTAL") "Request rental" else "Book service")
                }
            }
        }
    }
}

@Composable
private fun BookingScreen(
    service: HomeService?, address: String, onAddress: (String) -> Unit,
    date: String, onDate: (String) -> Unit, notes: String, onNotes: (String) -> Unit,
    onSubmit: () -> Unit, onBack: () -> Unit
) {
    ScreenHeading("Request a service", "Review the details before sending your request.")
    InfoCard(service?.name ?: "Selected service", service?.description ?: "")
    FormField("Service address", address, onAddress)
    FormField("Preferred date and time", date, onDate, "Example: 20 Dec, 10:00 AM")
    FormField("Additional information (optional)", notes, onNotes)
    InfoCard("Before you submit", "Availability and final pricing must be confirmed by HomeCure. Do not enter sensitive medical details in this demo form.")
    PrimaryButton("Submit request", "Demo request stored locally on this phone", onSubmit)
    TextButton(onClick = onBack) { Text("Cancel", color = Navy) }
}

@Composable
private fun BookingsScreen(bookings: List<String>, onBack: () -> Unit) {
    ScreenHeading("My bookings", "Your recent service requests.")
    if (bookings.isEmpty()) InfoCard("No bookings yet", "When you request a service, it will appear here.")
    else bookings.forEachIndexed { index, booking -> InfoCard("Request #${index + 1} • Demo status: Requested", booking) }
    TextButton(onClick = onBack) { Text("Back to services", color = Navy) }
}

@Composable
private fun ProfileScreen(name: String, phone: String, email: String, onBack: () -> Unit) {
    ScreenHeading("My profile", "Basic details entered in this session.")
    InfoCard("Name", name.ifBlank { "Not provided" })
    InfoCard("Mobile", phone.ifBlank { "Not provided" })
    InfoCard("Email", email.ifBlank { "Not provided" })
    TextButton(onClick = onBack) { Text("Back", color = Navy) }
}

@Composable
private fun ProviderHome(name: String, onProfile: () -> Unit, onBack: () -> Unit) {
    ScreenHeading("Provider workspace", if (name.isBlank()) "Welcome, professional" else "Welcome, $name")
    InfoCard("Account status", "Demo profile • Verification required before live assignments.")
    InfoCard("Assigned jobs", "No live jobs are connected yet. Backend and admin assignment integration is still required.")
    InfoCard("Availability", "Availability controls will be connected to the provider API.")
    PrimaryButton("Complete provider profile", "Add qualifications and service capabilities", onProfile)
    TextButton(onClick = onBack) { Text("Back to role selection", color = Navy) }
}

@Composable
private fun ProviderProfile(name: String, onBack: () -> Unit) {
    var qualification by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var serviceArea by remember { mutableStateOf("") }
    ScreenHeading("Professional profile", "These details are for the prototype only.")
    InfoCard("Name", name.ifBlank { "Not provided" })
    FormField("Qualification / registration", qualification, { qualification = it })
    FormField("Years of experience", experience, { experience = it })
    FormField("Service area", serviceArea, { serviceArea = it })
    InfoCard("Verification", "Do not accept patient assignments until HomeCure has verified identity, qualifications and applicable registrations.")
    PrimaryButton("Save demo profile", "Not uploaded to a server", onBack)
    TextButton(onClick = onBack) { Text("Back", color = Navy) }
}

@Composable
private fun MessageScreen(title: String, message: String, action: String, onAction: () -> Unit, onBack: () -> Unit) {
    Spacer(Modifier.height(55.dp))
    Text("✓", color = Green, fontSize = 54.sp, fontWeight = FontWeight.Bold)
    ScreenHeading(title, message)
    PrimaryButton(action, "Continue", onAction)
    TextButton(onClick = onBack) { Text("Back to dashboard", color = Navy) }
}

@Composable
private fun ScreenHeading(title: String, subtitle: String) {
    Spacer(Modifier.height(14.dp))
    Text(title, color = Navy, fontSize = 24.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
    Spacer(Modifier.height(7.dp))
    Text(subtitle, color = Color.DarkGray, fontSize = 14.sp, textAlign = TextAlign.Center)
    Spacer(Modifier.height(22.dp))
}

@Composable
private fun FormField(label: String, value: String, onValueChange: (String) -> Unit, hint: String = "") {
    OutlinedTextField(value = value, onValueChange = onValueChange, label = { Text(label) },
        placeholder = { if (hint.isNotBlank()) Text(hint) },
        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp), shape = RoundedCornerShape(12.dp),
        singleLine = label != "Additional information (optional)")
}

@Composable
private fun PrimaryButton(title: String, subtitle: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().heightIn(min = 62.dp),
        shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Navy),
        contentPadding = PaddingValues(14.dp)) {
        Column(Modifier.fillMaxWidth()) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Color.White.copy(alpha = 0.8f), fontSize = 11.sp)
        }
    }
}

@Composable
private fun InfoCard(title: String, body: String) {
    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(15.dp)) {
            Text(title, color = Navy, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(body, color = Color.DarkGray, fontSize = 13.sp)
        }
    }
}
