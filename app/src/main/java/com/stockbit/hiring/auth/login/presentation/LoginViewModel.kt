package com.stockbit.hiring.auth.login.presentation

import android.util.Patterns
import androidx.lifecycle.viewModelScope
import com.stockbit.common.base.BaseViewModel
import com.stockbit.hiring.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginViewModel(
    private val repository: LoginRepository
): BaseViewModel() {

    fun login(email: String, password: String) {
        viewModelScope.launch {
            validateInput(email, password) {

            }
        }
    }

    private suspend fun validateInput(email: String, password: String, onValid: () -> Unit) {
        if (email.isEmpty() || password.isEmpty()) {
            withContext(Dispatchers.Main) {
                showError(R.string.fragment_login_message_empty_field)
            }
            return
        }

        val emailPattern = Patterns.EMAIL_ADDRESS
        if (!emailPattern.matcher(email).matches()) {
            withContext(Dispatchers.Main) {
                showError(R.string.fragment_login_message_invalid_email_format)
            }
            return
        }

        onValid()
    }
}