package com.brians.mytriapp.ui.theme.screens



import android.annotation.SuppressLint
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.brians.mytriapp.data.PaymentViewModel
import com.brians.mytriapp.navigation.PROJECT_SUCCESS_SCREEN
import com.brians.mytriapp.ui.theme.MytriappTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(navController: NavHostController, projectTitle: String, paymentViewModel: PaymentViewModel) {
    val state = paymentViewModel.paymentState.value
    var showMpesaDialog by remember { mutableStateOf(false) }

    val suggestedAmounts = listOf("10.00", "20.00", "50.00", "100.00")
    val paymentMethods = listOf("M-Pesa", "Credit Card", "PayPal")
    val appGreen = Color(0xFF4CAF50)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Checkout", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // PROJECT SUMMARY CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9))
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Your Pledge for", style = MaterialTheme.typography.labelMedium)
                        Text(projectTitle, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                    Text(text = "$${state.amount}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = Color(0xFF2E7D32))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // PLEDGE AMOUNT
            Text("Select or Enter Amount", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                suggestedAmounts.forEach { suggested ->
                    FilterChip(
                        selected = (state.amount == suggested),
                        onClick = { paymentViewModel.updateAmount(suggested) },
                        label = { Text("$$suggested") }
                    )
                }
            }
            OutlinedTextField(
                value = state.amount,
                onValueChange = { paymentViewModel.updateAmount(it) },
                label = { Text("Custom Amount") },
                modifier = Modifier.fillMaxWidth(),
                prefix = { Text("$ ") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // PAYMENT METHOD
            Text("Select Payment Method", fontWeight = FontWeight.Bold)
            paymentMethods.forEach { method ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth().padding(vertical = 4.dp)
                        .selectable(selected = (method == state.selectedMethod), onClick = { paymentViewModel.updateMethod(method) })
                        .border(1.dp, if (state.selectedMethod == method) appGreen else Color.LightGray, RoundedCornerShape(8.dp))
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selected = (method == state.selectedMethod), onClick = null)
                    Text(method, modifier = Modifier.padding(start = 12.dp))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // CONDITIONAL FIELDS
            when (state.selectedMethod) {
                "M-Pesa" -> {
                    OutlinedTextField(
                        value = state.phoneNumber,
                        onValueChange = { paymentViewModel.updatePhone(it) },
                        label = { Text("Phone Number") },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Text("+254 ", fontWeight = FontWeight.Bold) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                    )
                }
                "Credit Card" -> {
                    Column {
                        OutlinedTextField(value = state.cardNumber, onValueChange = { paymentViewModel.updateCardDetails(it, state.expiryDate, state.cvv) }, label = { Text("Card Number") }, modifier = Modifier.fillMaxWidth())
                        Row(modifier = Modifier.fillMaxWidth()) {
                            OutlinedTextField(value = state.expiryDate, onValueChange = { paymentViewModel.updateCardDetails(state.cardNumber, it, state.cvv) }, label = { Text("MM/YY") }, modifier = Modifier.weight(1f))
                            Spacer(Modifier.width(16.dp))
                            OutlinedTextField(value = state.cvv, onValueChange = { paymentViewModel.updateCardDetails(state.cardNumber, state.expiryDate, it) }, label = { Text("CVV") }, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    if (state.selectedMethod == "M-Pesa") showMpesaDialog = true
                    else navController.navigate("${PROJECT_SUCCESS_SCREEN}/$projectTitle")
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = appGreen),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Lock, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (state.selectedMethod == "M-Pesa") "Pay via M-Pesa" else "Confirm & Pay")
            }
        }

        if (showMpesaDialog) {
            AlertDialog(
                onDismissRequest = { showMpesaDialog = false },
                title = { Text("STK Push Sent") },
                text = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = appGreen)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("A prompt has been sent to +254 ${state.phoneNumber}.")
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        showMpesaDialog = false
                        navController.navigate("${PROJECT_SUCCESS_SCREEN}/$projectTitle")
                    }) { Text("Done", color = appGreen) }
                }
            )
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun PaymentScreenPreview() {
    MytriappTheme {
        PaymentScreen(rememberNavController(), "Solar Car X1", PaymentViewModel())
    }
}


