package com.brians.mytriapp.data



import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.brians.mytriapp.models.PaymentData

class PaymentViewModel : ViewModel() {
    private val _paymentState = mutableStateOf(PaymentData())
    val paymentState: State<PaymentData> = _paymentState

    fun updateAmount(newAmount: String) {
        _paymentState.value = _paymentState.value.copy(amount = newAmount)
    }

    fun updateMethod(method: String) {
        _paymentState.value = _paymentState.value.copy(selectedMethod = method)
    }

    fun updatePhone(phone: String) {
        if (phone.length <= 10) {
            _paymentState.value = _paymentState.value.copy(phoneNumber = phone)
        }
    }

    fun updateCardDetails(card: String, expiry: String, cvv: String) {
        _paymentState.value = _paymentState.value.copy(
            cardNumber = card,
            expiryDate = expiry,
            cvv = cvv
        )
    }
}