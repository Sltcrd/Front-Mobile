package com.aplicacionesmoviles.equipo4.eventify.planning.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aplicacionesmoviles.equipo4.eventify.R

@Composable
fun HostDashboardScreen(
    onNavigateToDetail: (Int) -> Unit,
    onNavigateToFinancial: () -> Unit
) {
    Scaffold(
        topBar = { DashboardTopBar() },
        bottomBar = { DashboardBottomBar() }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFF9FAFB))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            EventSummaryCard(onClick = { onNavigateToDetail(1) })
            
            Spacer(modifier = Modifier.height(24.dp))
            
            GeneralProgressCard()
            
            Spacer(modifier = Modifier.height(24.dp))
            
            BudgetCard(onViewDetails = onNavigateToFinancial)
        }
    }
}

@Composable
fun DashboardTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
            ) {
                // TODO: Add real profile image
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Eventify",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E2661)
            )
        }
        Icon(
            imageVector = Icons.Default.Notifications,
            contentDescription = null,
            tint = Color.Gray
        )
    }
}

@Composable
fun EventSummaryCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            Box(modifier = Modifier.height(180.dp)) {
                // Placeholder for event image
                Box(modifier = Modifier.fillMaxSize().background(Color.Gray))
                
                Surface(
                    modifier = Modifier.padding(16.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.Black.copy(alpha = 0.3f)
                ) {
                    Text(
                        text = "Boda",
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        fontSize = 12.sp
                    )
                }
                
                Column(
                    modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
                ) {
                    Text(
                        text = "Boda de Ana y Carlos",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "📅 15 de Noviembre, 2024",
                        color = Color.White,
                        fontSize = 14.sp
                    )
                }
            }
            
            Row(
                modifier = Modifier.padding(20.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "CUENTA REGRESIVA", fontSize = 10.sp, color = Color.Gray)
                    Text(text = "Faltan 12 días", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF3B3DFF))
                }
                Button(
                    onClick = { /* TODO */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF9A825)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Editar Detalles", color = Color.White, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun GeneralProgressCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Progreso General",
                modifier = Modifier.align(Alignment.Start),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = { 0.75f },
                    modifier = Modifier.size(120.dp),
                    color = Color(0xFF3B3DFF),
                    strokeWidth = 12.dp,
                    trackColor = Color(0xFFE5E7EB)
                )
                Text(text = "75%", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E2661))
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(text = "45 de 60 tareas completadas", color = Color.Gray, fontSize = 14.sp)
        }
    }
}

@Composable
fun BudgetCard(onViewDetails: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(text = "Presupuesto", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "Presupuesto Usado", color = Color.Gray, fontSize = 14.sp)
                Text(text = "$15,400", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            
            LinearProgressIndicator(
                progress = { 0.77f },
                modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)).padding(vertical = 8.dp),
                color = Color(0xFF3B3DFF),
                trackColor = Color(0xFFE5E7EB)
            )
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "Presupuesto Total", color = Color.Gray, fontSize = 14.sp)
                Text(text = "$20,000", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            
            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFF3F4F6))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Restante: $4,600", color = Color.Gray, fontSize = 14.sp)
                TextButton(onClick = onViewDetails) {
                    Text(text = "Ver Detalles", color = Color(0xFF3B3DFF), fontSize = 14.sp)
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color(0xFF3B3DFF))
                }
            }
        }
    }
}

@Composable
fun DashboardBottomBar() {
    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Home") },
            selected = true,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.CalendarMonth, contentDescription = null) },
            label = { Text("Events") },
            selected = false,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Message, contentDescription = null) },
            label = { Text("Messages") },
            selected = false,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = null) },
            label = { Text("Profile") },
            selected = false,
            onClick = { }
        )
    }
}
