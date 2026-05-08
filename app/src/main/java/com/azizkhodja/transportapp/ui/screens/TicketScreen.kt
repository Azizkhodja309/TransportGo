package com.azizkhodja.transportapp.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.azizkhodja.transportapp.model.Route
import com.azizkhodja.transportapp.ui.theme.AccentYellow
import com.azizkhodja.transportapp.ui.theme.CardBlue
import com.azizkhodja.transportapp.ui.theme.DarkNavy
import com.azizkhodja.transportapp.ui.theme.TextMuted
import com.azizkhodja.transportapp.ui.theme.TextPrimary
import com.azizkhodja.transportapp.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicketScreen(viewModel: MainViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val activeRoutes = remember(state.routes) { state.routes.filter { it.isActive } }

    var selectedRoute by remember { mutableStateOf(activeRoutes.firstOrNull()) }
    var passengerCount by remember { mutableIntStateOf(1) }
    var dropdownOpen by remember { mutableStateOf(false) }
    var datePickerOpen by remember { mutableStateOf(false) }
    val today = remember { SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()) }
    var date by remember { mutableStateOf(today) }
    var confirmOpen by remember { mutableStateOf(false) }
    var ticketIssued by remember { mutableStateOf(false) }
    var purchasedSnapshot by remember {
        mutableStateOf<TicketSnapshot?>(null)
    }

    val totalPrice = (selectedRoute?.price ?: 0) * passengerCount

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Chipta olish",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkNavy)
            )
        },
        containerColor = DarkNavy
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FieldLabel("Yo'nalish")
            Box {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = CardBlue),
                    onClick = { dropdownOpen = true }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = selectedRoute?.let { "${it.number} • ${it.from} → ${it.to}" }
                                ?: "Yo'nalish tanlang",
                            color = TextPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            Icons.Default.ArrowDropDown,
                            contentDescription = null,
                            tint = AccentYellow
                        )
                    }
                }
                DropdownMenu(
                    expanded = dropdownOpen,
                    onDismissRequest = { dropdownOpen = false }
                ) {
                    activeRoutes.forEach { route ->
                        DropdownMenuItem(
                            text = { Text("${route.number} • ${route.from} → ${route.to}") },
                            onClick = {
                                selectedRoute = route
                                dropdownOpen = false
                            }
                        )
                    }
                }
            }

            FieldLabel("Yo'lovchi soni")
            Stepper(
                value = passengerCount,
                onValueChange = { passengerCount = it.coerceIn(1, 10) }
            )

            FieldLabel("Sana")
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = CardBlue),
                onClick = { datePickerOpen = true }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.CalendarMonth,
                        contentDescription = null,
                        tint = AccentYellow
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(text = date, color = TextPrimary)
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = CardBlue)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Jami", color = TextMuted)
                        Text(
                            "$totalPrice so'm",
                            color = AccentYellow,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Button(
                onClick = { if (selectedRoute != null) confirmOpen = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AccentYellow,
                    contentColor = DarkNavy
                ),
                shape = RoundedCornerShape(14.dp),
                enabled = selectedRoute != null
            ) {
                Text(
                    "Chipta olish",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            if (ticketIssued && purchasedSnapshot != null) {
                Spacer(Modifier.height(8.dp))
                IssuedTicketBlock(snapshot = purchasedSnapshot!!)
            }
        }
    }

    if (datePickerOpen) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { datePickerOpen = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(it))
                    }
                    datePickerOpen = false
                }) { Text("OK", color = AccentYellow) }
            },
            dismissButton = {
                TextButton(onClick = { datePickerOpen = false }) {
                    Text("Bekor", color = TextMuted)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (confirmOpen) {
        AlertDialog(
            onDismissRequest = { confirmOpen = false },
            title = { Text("Tasdiqlash") },
            text = {
                Text(
                    "Siz ${selectedRoute?.number} yo'nalishi uchun $passengerCount ta chipta olmoqchimisiz? Jami: $totalPrice so'm"
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    confirmOpen = false
                    selectedRoute?.let {
                        viewModel.addTicket(it, passengerCount, date)
                        purchasedSnapshot = TicketSnapshot(it, passengerCount, date, totalPrice)
                        ticketIssued = true
                    }
                }) { Text("Ha, olaman", color = AccentYellow) }
            },
            dismissButton = {
                TextButton(onClick = { confirmOpen = false }) {
                    Text("Bekor", color = TextMuted)
                }
            },
            containerColor = CardBlue,
            titleContentColor = TextPrimary,
            textContentColor = TextPrimary
        )
    }
}

private data class TicketSnapshot(
    val route: Route,
    val count: Int,
    val date: String,
    val total: Int
)

@Composable
private fun FieldLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = TextMuted
    )
}

@Composable
private fun Stepper(value: Int, onValueChange: (Int) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBlue)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = { onValueChange(value - 1) },
                modifier = Modifier
                    .size(40.dp)
                    .background(AccentYellow.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(Icons.Default.Remove, contentDescription = "Kamaytirish", tint = AccentYellow)
            }
            Text(
                text = value.toString(),
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            IconButton(
                onClick = { onValueChange(value + 1) },
                modifier = Modifier
                    .size(40.dp)
                    .background(AccentYellow, CircleShape)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Qo'shish", tint = DarkNavy)
            }
        }
    }
}

@Composable
private fun IssuedTicketBlock(snapshot: TicketSnapshot) {
    val scale = remember { Animatable(0.85f) }
    LaunchedEffect(snapshot) {
        scale.snapTo(0.85f)
        scale.animateTo(1f, animationSpec = tween(420))
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale.value),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardBlue)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Chiptangiz tayyor",
                style = MaterialTheme.typography.titleLarge,
                color = AccentYellow,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(4.dp))
            Text(
                "${snapshot.route.number} • ${snapshot.route.from} → ${snapshot.route.to}",
                style = MaterialTheme.typography.bodyLarge,
                color = TextPrimary
            )
            Text(
                "${snapshot.date} • ${snapshot.count} ta yo'lovchi",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
            Spacer(Modifier.height(12.dp))
            QrCodeBox()
            Spacer(Modifier.height(12.dp))
            Text(
                "${snapshot.total} so'm",
                style = MaterialTheme.typography.headlineMedium,
                color = AccentYellow,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun QrCodeBox() {
    val grid = remember {
        val rng = java.util.Random(42L)
        List(11) { row ->
            List(11) { col ->
                if ((row in 0..2 && col in 0..2) ||
                    (row in 0..2 && col in 8..10) ||
                    (row in 8..10 && col in 0..2)
                ) {
                    (row in listOf(0, 2) || col in listOf(0, 2)) ||
                            (row == 1 && col == 1) ||
                            (row in 0..2 && col == 10) ||
                            (row in 0..2 && col == 8) ||
                            (row in 8..10 && col == 0) ||
                            (row in 8..10 && col == 2)
                } else {
                    rng.nextBoolean()
                }
            }
        }
    }
    Box(
        modifier = Modifier
            .size(180.dp)
            .background(TextPrimary, RoundedCornerShape(12.dp))
            .padding(10.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            grid.forEach { row ->
                Row(modifier = Modifier.weight(1f)) {
                    row.forEach { filled ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize()
                                .background(if (filled) DarkNavy else TextPrimary)
                        )
                    }
                }
            }
        }
    }
}
