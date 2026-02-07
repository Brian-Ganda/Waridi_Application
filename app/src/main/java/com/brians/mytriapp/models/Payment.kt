package com.brians.mytriapp.models


data class PaymentData(
    val amount: String = "50.00",
    val selectedMethod: String = "M-Pesa",
    val phoneNumber: String = "702125338",
    val cardNumber: String = "",
    val expiryDate: String = "",
    val cvv: String = "",
    val isProcessing: Boolean = false
)