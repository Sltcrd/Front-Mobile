package com.aplicacionesmoviles.equipo4.eventify.iam.presentation

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    role: String,
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: SignUpViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(role) {
        viewModel.setRole(role)
    }

    LaunchedEffect(uiState.isRegistered) {
        if (uiState.isRegistered) {
            onNavigateToHome()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = if (uiState.role == "HOST") "Registro de Anfitrión" else "Registro de Organizador",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E2661)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { if (uiState.step > 1) viewModel.previousStep() else onNavigateBack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            RegistrationStepper(currentStep = uiState.step, role = uiState.role)
            
            Spacer(modifier = Modifier.height(32.dp))

            when (uiState.step) {
                1 -> {
                    if (uiState.role == "HOST") Step1DataHost(viewModel)
                    else Step1DataOrganizer(viewModel)
                }
                2 -> Step2Preferences(viewModel)
                3 -> Step3Finalize(viewModel)
            }
        }
    }
}

@Composable
fun RegistrationStepper(currentStep: Int, role: String) {
    val labels = if (role == "HOST") {
        listOf("Datos", "Preferencias", "Finalizar")
    } else {
        listOf("Datos", "Servicios", "Verificación")
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        StepIndicator(step = 1, title = labels[0], active = currentStep >= 1, completed = currentStep > 1)
        HorizontalDivider(modifier = Modifier.width(40.dp).padding(horizontal = 8.dp), color = Color.LightGray)
        StepIndicator(step = 2, title = labels[1], active = currentStep >= 2, completed = currentStep > 2)
        HorizontalDivider(modifier = Modifier.width(40.dp).padding(horizontal = 8.dp), color = Color.LightGray)
        StepIndicator(step = 3, title = labels[2], active = currentStep >= 3, completed = currentStep > 3)
    }
}

@Composable
fun StepIndicator(step: Int, title: String, active: Boolean, completed: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(if (completed || active) Color(0xFF5D5FEF) else Color(0xFFF3F4F6)),
            contentAlignment = Alignment.Center
        ) {
            if (completed) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            } else {
                Text(text = step.toString(), color = if (active) Color.White else Color.Gray, fontSize = 14.sp)
            }
        }
        Text(text = title, fontSize = 10.sp, color = if (active) Color(0xFF5D5FEF) else Color.Gray, modifier = Modifier.padding(top = 4.dp))
    }
}

@Composable
fun Step1DataHost(viewModel: SignUpViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    
    var fullName by remember { mutableStateOf(uiState.fullName) }
    var phone by remember { mutableStateOf(uiState.phone) }
    var email by remember { mutableStateOf(uiState.email) }
    var idDocument by remember { mutableStateOf(uiState.idDocument) }
    var location by remember { mutableStateOf(uiState.location) }
    var password by remember { mutableStateOf(uiState.hostPassword) }
    var confirmPassword by remember { mutableStateOf(uiState.hostConfirmPassword) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White)
            .padding(24.dp)
    ) {
        // Profile Photo Placeholder
        Box(
            modifier = Modifier
                .size(100.dp)
                .align(Alignment.CenterHorizontally)
                .border(2.dp, Color(0xFF5D5FEF), CircleShape)
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.AddAPhoto, contentDescription = null, tint = Color(0xFF5D5FEF))
            }
        }
        Text(
            text = "Subir foto de perfil",
            color = Color(0xFF5D5FEF),
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        InputField(label = "Nombre completo", value = fullName, onValueChange = { fullName = it }, placeholder = "Ej. Ana García")
        InputField(label = "WhatsApp / Teléfono", value = phone, onValueChange = { phone = it }, placeholder = "+52 55 1234 5678")
        InputField(label = "Correo Electrónico", value = email, onValueChange = { email = it }, placeholder = "ejemplo@correo.com")
        InputField(label = "Documento de Identidad", value = idDocument, onValueChange = { idDocument = it }, placeholder = "DNI o Pasaporte")
        InputField(label = "Ubicación", value = location, onValueChange = { location = it }, placeholder = "Ciudad, estado o región")

        Text(text = "Contraseña", fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 8.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            placeholder = { Text("••••••••") },
            shape = RoundedCornerShape(12.dp),
            visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
        )

        Text(text = "Confirmar Contraseña", fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 8.dp))
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            placeholder = { Text("••••••••") },
            shape = RoundedCornerShape(12.dp),
            visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.onStep1DataChanged(fullName, phone, email, idDocument, location, password, confirmPassword)
                viewModel.nextStep()
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B3DFF))
        ) {
            Text("Siguiente", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun Step1DataOrganizer(viewModel: SignUpViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    
    var brandName by remember { mutableStateOf(uiState.brandName) }
    var specialty by remember { mutableStateOf(uiState.specialty) }
    var email by remember { mutableStateOf(uiState.email) }
    var password by remember { mutableStateOf(uiState.password) }
    var confirmPassword by remember { mutableStateOf(uiState.confirmPassword) }
    var location by remember { mutableStateOf(uiState.location) }
    var professionalDescription by remember { mutableStateOf(uiState.professionalDescription) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White)
            .padding(24.dp)
    ) {
        // Logo Photo Placeholder
        Box(
            modifier = Modifier
                .size(100.dp)
                .align(Alignment.CenterHorizontally)
                .border(2.dp, Color(0xFF5D5FEF), CircleShape)
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, tint = Color(0xFF5D5FEF))
        }
        Text(
            text = "Subir logo o foto",
            color = Color(0xFF5D5FEF),
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        InputField(label = "Nombre del organizador", value = brandName, onValueChange = { brandName = it }, placeholder = "Luxe Events")
        InputField(label = "Especialidad principal", value = specialty, onValueChange = { specialty = it }, placeholder = "Bodas de Destino")
        InputField(label = "Correo Electrónico", value = email, onValueChange = { email = it }, placeholder = "ejemplo@correo.com")
        
        Text(text = "Contraseña", fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 8.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            placeholder = { Text("••••••••") },
            shape = RoundedCornerShape(12.dp),
            visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
        )

        Text(text = "Confirmar Contraseña", fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 8.dp))
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            placeholder = { Text("••••••••") },
            shape = RoundedCornerShape(12.dp),
            visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
        )

        Text(text = "Descripción", fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 8.dp))
        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            placeholder = { Text("Ciudad de México, CDMX") },
            leadingIcon = { Icon(Icons.Default.Place, contentDescription = null, tint = Color.Gray) },
            shape = RoundedCornerShape(12.dp)
        )

        Text(text = "Descripción profesional", fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 8.dp))
        OutlinedTextField(
            value = professionalDescription,
            onValueChange = { professionalDescription = it },
            modifier = Modifier.fillMaxWidth().height(100.dp).padding(bottom = 16.dp),
            placeholder = { Text("Especialistas en crear experiencias inolvidables...") },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.onStep1OrganizerDataChanged(
                    brandName, specialty, email, password, confirmPassword, location, professionalDescription
                )
                viewModel.nextStep()
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B3DFF))
        ) {
            Text("Siguiente", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun Step2Preferences(viewModel: SignUpViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    
    var selectedEvents by remember { mutableStateOf(uiState.selectedEvents) }
    var frequency by remember { mutableStateOf(uiState.frequency) }
    var aboutMe by remember { mutableStateOf(uiState.aboutMe) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Preferencias de Evento", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Ayúdanos a personalizar tu experiencia como anfitrión.", fontSize = 14.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(24.dp))

        Text("Tipos de eventos de interés", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        FlowRow(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            listOf("Bodas", "Eventos corporativos", "XV años", "Cumpleaños", "Cenas íntimas").forEach { event ->
                FilterChip(
                    selected = selectedEvents.contains(event),
                    onClick = {
                        selectedEvents = if (selectedEvents.contains(event)) selectedEvents - event else selectedEvents + event
                    },
                    label = { Text(event) },
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Frecuencia de eventos", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Column(modifier = Modifier.padding(top = 8.dp)) {
            FrequencyOption("Evento único", "Ej. mi propia boda o aniversario", frequency == "ONCE") { frequency = "ONCE" }
            FrequencyOption("Organización ocasional", "Organizo eventos un par de veces al año", frequency == "OCCASIONAL") { frequency = "OCCASIONAL" }
            FrequencyOption("Organizador constante/Empresa", "Perfil profesional de alta frecuencia", frequency == "FREQUENT") { frequency = "FREQUENT" }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Sobre ti", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        OutlinedTextField(
            value = aboutMe,
            onValueChange = { aboutMe = it },
            modifier = Modifier.fillMaxWidth().height(120.dp).padding(top = 8.dp),
            placeholder = { Text("Cuéntanos qué buscas en un organizador o expectativas generales...") },
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedButton(
                onClick = { viewModel.previousStep() },
                modifier = Modifier.weight(1f).height(56.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Anterior")
            }
            Button(
                onClick = {
                    viewModel.onStep2DataChanged(selectedEvents, frequency, aboutMe)
                    viewModel.nextStep()
                },
                modifier = Modifier.weight(1f).height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B3DFF))
            ) {
                Text("Siguiente")
            }
        }
    }
}

@Composable
fun Step3Finalize(viewModel: SignUpViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    var acceptedTerms by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = Color(0xFF5D5FEF),
            modifier = Modifier.size(64.dp)
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        Text("¡Todo listo, ${uiState.fullName.split(" ").firstOrNull() ?: "Usuario"}!", fontSize = 24.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Text(
            "Tu perfil de anfitriona ha sido configurado correctamente. Ya puedes empezar a crear eventos inolvidables.",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFF9FAFF))
                .padding(16.dp)
        ) {
            Column {
                Text("Términos y Condiciones", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(
                    "Al utilizar Eventify como anfitrión, aceptas cumplir con nuestras políticas de calidad, seguridad y transparencia...",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = acceptedTerms, onCheckedChange = { acceptedTerms = it })
                    Text("Acepto los términos y condiciones de uso y privacidad", fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { viewModel.finishRegistration() },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B3DFF)),
            enabled = acceptedTerms && !uiState.isLoading
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Ir al Dashboard", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                }
            }
        }
        
        TextButton(onClick = { /* TODO */ }, modifier = Modifier.padding(top = 16.dp)) {
            Text("Ver mi perfil público", color = Color(0xFF5D5FEF))
        }
    }
}

@Composable
fun InputField(label: String, value: String, onValueChange: (String) -> Unit, placeholder: String) {
    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder) },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color(0xFFE5E7EB),
                focusedBorderColor = Color(0xFF5D5FEF)
            )
        )
    }
}

@Composable
fun FrequencyOption(title: String, description: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, if (selected) Color(0xFF5D5FEF) else Color(0xFFF3F4F6)),
        color = if (selected) Color(0xFFF9FAFF) else Color.White
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = selected, onClick = onClick, colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF5D5FEF)))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(description, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowRow(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    androidx.compose.foundation.layout.FlowRow(modifier = modifier, content = { content() })
}
