package com.aplicacionesmoviles.equipo4.eventify.planning.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinancialStatusScreen(
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Eventify", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = null)
                    }
                    Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(Color.LightGray))
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFF9FAFB))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFE5E7FF)
            ) {
                Text(
                    "✨ Boda de Ana y Luis",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    fontSize = 12.sp,
                    color = Color(0xFF3B3DFF)
                )
            }
            
            Text("Estado Financiero", fontSize = 28.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
            Text("Monitorea los pagos realizados y próximos vencimientos.", color = Color.Gray, fontSize = 14.sp)

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { /* TODO */ },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B3DFF))
            ) {
                Icon(Icons.Default.Payments, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Realizar Pago")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Budget Summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("PRESUPUESTO RESTANTE", fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                            Text("$5,550.00", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF3B3DFF))
                        }
                        Box(modifier = Modifier.size(48.dp).clip(CircleShape).background(Color(0xFFF3F4FF)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, tint = Color(0xFF5D5FEF))
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("Total Pagado", fontSize = 12.sp, color = Color.Gray)
                            Text("$9,450.00", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Presupuesto Total", fontSize = 12.sp, color = Color.Gray)
                            Text("$15,000.00", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    LinearProgressIndicator(
                        progress = { 0.63f },
                        modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)),
                        color = Color(0xFF3B3DFF),
                        trackColor = Color(0xFFE5E7EB)
                    )
                    Text("63% Pagado", modifier = Modifier.align(Alignment.End).padding(top = 8.dp), fontSize = 12.sp, color = Color(0xFF5D5FEF))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Next Payment Alert
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFB74D)) // Warning color
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = Color.Black, modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Próximo Pago", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    Text(
                        "El segundo anticipo del Catering vence en 2 días.",
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        fontSize = 14.sp,
                        color = Color.Black.copy(alpha = 0.7f),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { /* TODO */ },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5D4037))
                    ) {
                        Text("Pagar $1,500", color = Color.White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Pending Payments
            Text("Pagos Pendientes", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            PaymentItem(icon = Icons.Default.Festival, title = "Locación (Anticipo 2)", date = "Vence: 15 Oct", amount = "$1,000", status = "Pagar")
            PaymentItem(icon = Icons.Default.CameraAlt, title = "Fotógrafo (Saldo Final)", date = "Vence: 20 Oct", amount = "$600", status = "Pagar")

            Spacer(modifier = Modifier.height(32.dp))

            // Payment History
            Text("Historial de Pagos", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            PaymentItem(icon = Icons.Default.Restaurant, title = "Catering (Anticipo 1)", date = "Pagado: 01 Oct", amount = "$1,500", status = "Completado")
            PaymentItem(icon = Icons.Default.Festival, title = "Locación (Anticipo 1)", date = "Pagado: 15 Sep", amount = "$1,000", status = "Completado")
        }
    }
}

@Composable
fun PaymentItem(icon: ImageVector, title: String, date: String, amount: String, status: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFF3F4FF)), contentAlignment = Alignment.Center) {
                Icon(imageVector = icon, contentDescription = null, tint = Color(0xFF5D5FEF))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(date, fontSize = 12.sp, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(amount, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                if (status == "Pagar") {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFF3F4FF),
                        modifier = Modifier.clickable { /* TODO */ }
                    ) {
                        Text(status, color = Color(0xFF3B3DFF), modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFF3F4FF)
                    ) {
                        Text(status, color = Color.Gray, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
