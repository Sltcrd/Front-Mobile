package com.aplicacionesmoviles.equipo4.eventify.iam.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aplicacionesmoviles.equipo4.eventify.core.network.ApiResult
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.CreateProfileRequestDto
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.usecase.CreateProfileUseCase
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.usecase.SignUpUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SignUpUiState(
    val step: Int = 1,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isRegistered: Boolean = false,
    // Step 1 Data (Host)
    val fullName: String = "",
    val phone: String = "",
    val email: String = "",
    val idDocument: String = "",
    val location: String = "",
    val hostPassword: String = "",
    val hostConfirmPassword: String = "",
    // Step 1 Data (Organizer)
    val brandName: String = "",
    val specialty: String = "",
    val professionalDescription: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    // Step 2 Data
    val selectedEvents: Set<String> = emptySet(),
    val frequency: String = "OCCASIONAL",
    val aboutMe: String = "",
    // Extra
    val role: String = "HOST"
)

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val signUpUseCase: SignUpUseCase,
    private val createProfileUseCase: CreateProfileUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: StateFlow<SignUpUiState> = _uiState.asStateFlow()

    fun onStep1DataChanged(fullName: String, phone: String, email: String, idDocument: String, location: String, password: String = "", confirmPassword: String = "") {
        _uiState.update { it.copy(
            fullName = fullName,
            phone = phone,
            email = email,
            idDocument = idDocument,
            location = location,
            hostPassword = password,
            hostConfirmPassword = confirmPassword
        ) }
    }

    fun onStep1OrganizerDataChanged(
        brandName: String,
        specialty: String,
        email: String,
        password: String,
        confirmPassword: String,
        location: String,
        professionalDescription: String
    ) {
        _uiState.update { it.copy(
            brandName = brandName,
            specialty = specialty,
            email = email,
            password = password,
            confirmPassword = confirmPassword,
            location = location,
            professionalDescription = professionalDescription
        ) }
    }

    fun onStep2DataChanged(selectedEvents: Set<String>, frequency: String, aboutMe: String) {
        _uiState.update { it.copy(
            selectedEvents = selectedEvents,
            frequency = frequency,
            aboutMe = aboutMe
        ) }
    }

    fun setRole(role: String) {
        _uiState.update { it.copy(role = role) }
    }

    fun nextStep() {
        _uiState.update { it.copy(step = it.step + 1) }
    }

    fun previousStep() {
        if (_uiState.value.step > 1) {
            _uiState.update { it.copy(step = it.step - 1) }
        }
    }

    fun finishRegistration(dummy: String = "") {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val state = _uiState.value
            val password = if (state.role == "HOST") state.hostPassword else state.password
            
            // 1. Create Account
            val signUpResult = signUpUseCase(state.email, password, state.role)
            
            if (signUpResult is ApiResult.Success) {
                // 2. Create Profile
                val names = if (state.role == "HOST") state.fullName.split(" ") else state.brandName.split(" ")
                val firstName = names.getOrNull(0) ?: ""
                val lastName = if (names.size > 1) names.drop(1).joinToString(" ") else " "
                
                val profileRequest = CreateProfileRequestDto(
                    firstName = firstName,
                    lastName = lastName,
                    email = state.email,
                    street = state.location,
                    number = "0",
                    city = state.location,
                    state = state.location,
                    zipCode = "00000",
                    country = "Mexico"
                )
                
                val profileResult = createProfileUseCase(profileRequest)
                
                if (profileResult is ApiResult.Success) {
                    // Force the ViewModel to reflect authenticated state
                    _uiState.update { it.copy(isLoading = false, isRegistered = true) }
                } else {
                    val message = if (profileResult is ApiResult.Error) profileResult.message else "Unknown profile error"
                    _uiState.update { it.copy(isLoading = false, error = "Account created, but profile failed: $message") }
                }
            } else if (signUpResult is ApiResult.Error) {
                _uiState.update { it.copy(isLoading = false, error = signUpResult.message ?: "Sign up failed") }
            }
        }
    }
}
