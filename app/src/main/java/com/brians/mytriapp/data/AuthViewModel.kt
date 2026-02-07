package com.brians.mytriapp.data



import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
import com.brians.mytriapp.navigation.HOME_SCREEN_URL

class AuthViewModel : ViewModel() {

    // Mocking the loading state
    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    // MOCK SIGNUP: Always succeeds immediately
    fun signup(name: String = "", email: String, pass: String, confPass: String, navController: NavHostController, context: Context) {
        if (email.isEmpty() || pass.isEmpty() || confPass.isEmpty()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        if (pass != confPass) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
            return
        }

        // Simulating a successful registration for the presentation
        Toast.makeText(context, "Registration Successful (Mock)", Toast.LENGTH_SHORT).show()
        navController.navigate(HOME_SCREEN_URL)
    }

    // MOCK LOGIN: Always succeeds immediately
    fun login(email: String, pass: String, navController: NavHostController, context: Context) {
        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        // Simulating a successful login
        navController.navigate(HOME_SCREEN_URL)
    }
}







//
//
//
//
//
//import android.content.Context
//import android.widget.Toast
//import androidx.compose.runtime.State
//import androidx.compose.runtime.mutableStateOf
//import androidx.lifecycle.ViewModel
//import androidx.navigation.NavHostController
//import com.brians.mytriapp.navigation.HOME_SCREEN_URL
//import com.google.firebase.auth.FirebaseAuth
//
//class AuthViewModel : ViewModel() {
//
//    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()
//
//    private val _isLoading = mutableStateOf(false)
//    val isLoading: State<Boolean> = _isLoading
//
//    // Standard signup - perfectly matches what i have
//    fun signup(email: String, pass: String, confPass: String, navController: NavHostController, context: Context) {
//        if (email.isEmpty() || pass.isEmpty() || confPass.isEmpty()) {
//            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
//            return
//        }
//
//        if (pass != confPass) {
//            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
//            return
//        }
//
//        _isLoading.value = true
//
//        mAuth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
//            _isLoading.value = false
//            if (task.isSuccessful) {
//                Toast.makeText(context, "Registration Successful", Toast.LENGTH_SHORT).show()
//                navController.navigate(HOME_SCREEN_URL)
//            } else {
//                val error = task.exception?.message ?: "Error occurred"
//                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
//            }
//        }
//    }
//
//    private fun createUserWithEmailAndPassword(email: String, pass: String) {}
//
//    fun login(email: String, pass: String, navController: NavHostController, context: Context) {
//        _isLoading.value = true
//        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
//            _isLoading.value = false
//            if (task.isSuccessful) {
//                navController.navigate(HOME_SCREEN_URL)
//            } else {
//                Toast.makeText(context, "Login Failed", Toast.LENGTH_SHORT).show()
//            }
//        }
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
////
////import android.content.Context
////import android.widget.Toast
////import androidx.compose.runtime.State
////import androidx.compose.runtime.mutableStateOf
////import androidx.lifecycle.ViewModel
////import androidx.navigation.NavHostController
////import com.brians.mytriapp.navigation.HOME_SCREEN_URL
////import com.google.firebase.auth.FirebaseAuth
////
////class AuthViewModel : ViewModel() {
////
////    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()
////    private val db = FirebaseFirestore.getInstance()
////
////    private val _isLoading = mutableStateOf(false)
////    val isLoading: State<Boolean> = _isLoading
////
////    // Simplified signup: No "name" needed for the database
////    fun signup(name: String, email: String, pass: String, confPass: String, navController: NavHostController, context: Context) {
////        if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confPass.isEmpty()) {
////            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
////            return
////        }
////        if (pass != confPass) {
////            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
////            return
////        }
////
////        _isLoading.value = true
////
////        mAuth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
////            _isLoading.value = false
////            if (task.isSuccessful) {
////                val userId = mAuth.currentUser?.uid
////
////                val userData = hashMapOf(
////                    "name" to name,
////                    "email" to email,
////                    "uid" to userId,
////                    "location" to "Kenya"
////                )
////                if (userId != null) {
////                    db.collection("users").document(userId).set(userData)
////                        .addOnSuccessListener {
////                            _isLoading.value = false
////                            Toast.makeText(context, "Welcome $name!", Toast.LENGTH_SHORT).show()
////                            navController.navigate(HOME_SCREEN_URL) {
////                                // Make sure this matches your nav graph route name
////                                popUpTo("registration") { inclusive = true }
////                            }
////                        }
////                        .addOnFailureListener { e: Exception ->
////                            _isLoading.value = false
////                            Toast.makeText(context, "Database Error: ${e.message}", Toast.LENGTH_SHORT).show()
////                        }
////                }
////            } else {
////                _isLoading.value = false
////                Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
////            }
////        }
////    }
////
////
////    fun login(email: String, pass: String, navController: NavHostController, context: Context) {
////        if (email.isEmpty() || pass.isEmpty()) {
////            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
////            return
////        }
////
////        _isLoading.value = true
////        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
////            _isLoading.value = false
////            if (task.isSuccessful) {
////                navController.navigate(HOME_SCREEN_URL)
////            } else {
////                Toast.makeText(context, "Login Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
////            }
////        }
////    }
////}
////import android.content.Context
////import android.widget.Toast
////import androidx.compose.runtime.State
////import androidx.compose.runtime.mutableStateOf
////import androidx.lifecycle.ViewModel
////import androidx.navigation.NavHostController
////import com.brians.mytriapp.navigation.HOME_SCREEN_URL
////import com.google.firebase.auth.FirebaseAuth
////import com.google.firebase.firestore.FirebaseFirestore
////
////class AuthViewModel : ViewModel() {
////    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()
////    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
////
////    private val _isLoading = mutableStateOf(false)
////    val isLoading: State<Boolean> = _isLoading
////
////    // 6 Parameters: name, email, pass, confPass, navController, context
////    fun signup(name: String, email: String, pass: String, confPass: String, navController: NavHostController, context: Context) {
////        if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confPass.isEmpty()) {
////            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
////            return
////        }
////
////        _isLoading.value = true
////
////        mAuth.createUserWithEmailAndPassword(email, pass)
////            .addOnCompleteListener { task ->
////                if (task.isSuccessful) {
////                    val userId = mAuth.currentUser?.uid
////                    val userData = hashMapOf(
////                        "name" to name,
////                        "email" to email,
////                        "uid" to userId
////                    )
////
////                    if (userId != null) {
////                        db.collection("users").document(userId).set(userData)
////                            .addOnSuccessListener {
////                                _isLoading.value = false
////                                navController.navigate(HOME_SCREEN_URL)
////                            }
////                            .addOnFailureListener {
////                                _isLoading.value = false
////                                Toast.makeText(context, "Database failed", Toast.LENGTH_SHORT).show()
////                            }
////                    }
////                } else {
////                    _isLoading.value = false
////                    Toast.makeText(context, "Auth Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
////                }
////            }
////    }
////}
//
////import android.content.Context
////import android.widget.Toast
////import androidx.compose.runtime.State
////import androidx.compose.runtime.mutableStateOf
////import androidx.lifecycle.ViewModel
////import androidx.navigation.NavHostController
////import com.brians.mytriapp.navigation.HOME_SCREEN_URL
////
////class AuthViewModel : ViewModel() {
////    // We only need Auth, no Firestore/Database here
////    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()
////
////    private val _isLoading = mutableStateOf(false)
////    val isLoading: State<Boolean> = _isLoading
////
////    // Notice: The original probably didn't have "name" as a parameter yet
////    fun signup(name: String, email: String, pass: String, confPass: String, navController: NavHostController, context: Context) {
////        if (email.isEmpty() || pass.isEmpty() || confPass.isEmpty()) {
////            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
////            return
////        }
////
////        if (pass != confPass) {
////            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
////            return
////        }
////
////        _isLoading.value = true
////
////        // This is the line giving you trouble—make sure it's spelled exactly like this:
////        mAuth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
////            _isLoading.value = false
////            if (task.isSuccessful) {
////                Toast.makeText(context, "Success!", Toast.LENGTH_SHORT).show()
////                navController.navigate(HOME_SCREEN_URL)
////            } else {
////                Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
////            }
////        }
////    }
////
////    fun login(email: String, pass: String, navController: NavHostController, context: Context) {
////        _isLoading.value = true
////        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
////            _isLoading.value = false
////            if (task.isSuccessful) {
////                navController.navigate(HOME_SCREEN_URL)
////            } else {
////                Toast.makeText(context, "Login Failed", Toast.LENGTH_SHORT).show()
////            }
////        }
////    }
////}
////
////
////
//
//
////
////
////import android.content.Context
////import android.widget.Toast
////import androidx.compose.runtime.State
////import androidx.compose.runtime.mutableStateOf
////import androidx.lifecycle.ViewModel
////import androidx.navigation.NavHostController
////import com.brians.mytriapp.navigation.HOME_SCREEN_URL
////import com.google.firebase.auth.FirebaseAuth
////import com.google.firebase.firestore.FirebaseFirestore
////
////class AuthViewModel : ViewModel() {
////    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()
////    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
////
////    private val _isLoading = mutableStateOf(false)
////    val isLoading: State<Boolean> = _isLoading
////
////    fun signup(name: String, email: String, pass: String, confPass: String, navController: NavHostController, context: Context) {
////        if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confPass.isEmpty()) {
////            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
////            return
////        }
////        if (pass != confPass) {
////            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
////            return
////        }
////
////        _isLoading.value = true
////
////        // 1. Create the user in Firebase Authentication
////        mAuth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
////            if (task.isSuccessful) {
////                val userId = mAuth.currentUser?.uid
////
////                // 2. Prepare the data to save in Firestore
////                val userData = hashMapOf(
////                    "name" to name,
////                    "email" to email,
////                    "uid" to userId,
////                    "location" to "Kenya"
////                )
////
////                // 3. Save to the "users" collection
////                if (userId != null) {
////                    db.collection("users").document(userId).set(userData)
////                        .addOnSuccessListener {
////                            _isLoading.value = false
////                            Toast.makeText(context, "Welcome $name!", Toast.LENGTH_SHORT).show()
////                            navController.navigate(HOME_SCREEN_URL)
////                        }
////                        .addOnFailureListener { e: Exception ->
////                            _isLoading.value = false
////                            Toast.makeText(context, "Database Error: ${e.message}", Toast.LENGTH_SHORT).show()
////                        }
////                }
////            } else {
////                _isLoading.value = false
////                Toast.makeText(context, "Auth Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
////            }
////        }
////    }
////
////    // Login function stays simple
////    fun login(email: String, pass: String, navController: NavHostController, context: Context) {
////        _isLoading.value = true
////        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
////            _isLoading.value = false
////            if (task.isSuccessful) {
////                navController.navigate(HOME_SCREEN_URL)
////            } else {
////                Toast.makeText(context, "Login Failed", Toast.LENGTH_SHORT).show()
////            }
////        }
////    }
////}
////
////
//////import android.content.Context
//////import android.widget.Toast
//////import androidx.compose.runtime.State
//////import androidx.compose.runtime.mutableStateOf
//////import androidx.lifecycle.ViewModel
//////import androidx.navigation.NavHostController
//////import com.brians.mytriapp.navigation.HOME_SCREEN_URL
//////import com.brians.mytriapp.navigation.LOGIN_URL
//////
//////class AuthViewModel : ViewModel() {
//////    // 1. Initialize Firebase Auth
//////    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()
//////
//////    // 2. Loading state for the progress bars
//////    private val _isLoading = mutableStateOf(false)
//////    val isLoading: State<Boolean> = _isLoading
//////
//////    // --- SIGNUP LOGIC ---
//////    fun signup(email: String, pass: String, confPass: String, navController: NavHostController, context: Context) {
//////        if (email.isEmpty() || pass.isEmpty() || confPass.isEmpty()) {
//////            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
//////            return
//////        }
//////        if (pass != confPass) {
//////            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
//////            return
//////        }
//////
//////        _isLoading.value = true
//////
//////        mAuth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
//////            _isLoading.value = false
//////            if (task.isSuccessful) {
//////                Toast.makeText(context, "Account Created!", Toast.LENGTH_SHORT).show()
//////                navController.navigate(HOME_SCREEN_URL) {
//////                    popUpTo("registration") { inclusive = true }
//////                }
//////            } else {
//////                Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
//////            }
//////        }
//////    }
//////
//////    // --- LOGIN LOGIC ---
//////    fun login(email: String, pass: String, navController: NavHostController, context: Context) {
//////        if (email.isEmpty() || pass.isEmpty()) {
//////            Toast.makeText(context, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
//////            return
//////        }
//////
//////        _isLoading.value = true
//////        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
//////            _isLoading.value = false
//////            if (task.isSuccessful) {
//////                navController.navigate(HOME_SCREEN_URL) {
//////                    popUpTo(LOGIN_URL) { inclusive = true }
//////                }
//////            } else {
//////                Toast.makeText(context, "Login Failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
//////            }
//////        }
//////    }
//////}
////
//////
//////import android.content.Context
//////import android.widget.Toast
//////import androidx.compose.runtime.State
//////import androidx.compose.runtime.mutableStateOf
//////import androidx.lifecycle.ViewModel
//////import androidx.navigation.NavHostController
//////import com.brians.mytriapp.navigation.HOME_SCREEN_URL
//////import com.brians.mytriapp.navigation.LOGIN_URL
//////import com.google.firebase.auth.FirebaseAuth
//////import com.google.firebase.firestore.FirebaseFirestore
//////import com.google.firebase.firestore.firestore
//////// ---------------------------
//////
//////class AuthViewModel : ViewModel() {
//////    // 1. Initialize Firebase Auth
//////    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()
//////
//////    // Initialize Firestore
//////    private val db = FirebaseFirestore.getInstance()
//////
//////    // 2. Loading state for the progress bars
//////    private val _isLoading = mutableStateOf(false)
//////    val isLoading: State<Boolean> = _isLoading
//////
//////    // --- SIGNUP LOGIC ---
//////    fun signup(name: String, email: String, pass: String, confPass: String, navController: NavHostController, context: Context) {
//////        if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confPass.isEmpty()) {
//////            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
//////            return
//////        }
//////        if (pass != confPass) {
//////            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
//////            return
//////        }
//////
//////        _isLoading.value = true
//////
//////        // This is the actual Firebase call
//////        mAuth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
////////            _isLoading.value = false
//////            if (task.isSuccessful) {
//////                val userId = mAuth.currentUser?.uid
//////
//////                // Create user data map to save to Firestore
//////                val userData = hashMapOf(
//////                    "name" to name,
//////                    "email" to email,
//////                    "uid" to userId,
//////                    "location" to "Kenya"
//////                )
//////                // Save to Firestore 'users' collection
//////                if (userId != null) {
//////                    db.collection("users").document(userId).set(userData)
//////                        .addOnSuccessListener {
//////                            _isLoading.value = false
//////                            Toast.makeText(context, "Welcome $name!", Toast.LENGTH_SHORT).show()
//////                            navController.navigate(HOME_SCREEN_URL) {
//////                                popUpTo("registration") { inclusive = true }
//////                            }
//////                        }
//////                        .addOnFailureListener {e: Exception ->
//////                            _isLoading.value = false
//////                            Toast.makeText(context, "DB Error: ${e.message}", Toast.LENGTH_SHORT).show()
//////                        }
//////                }
//////            } else {
//////                _isLoading.value = false
//////                Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
//////            }
//////        }
//////}
//////
//////    // --- LOGIN LOGIC ---
//////    fun login(email: String, pass: String, navController: NavHostController, context: Context) {
//////        if (email.isEmpty() || pass.isEmpty()) {
//////            Toast.makeText(context, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
//////            return
//////        }
//////
//////        _isLoading.value = true
//////        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
//////            _isLoading.value = false
//////            if (task.isSuccessful) {
//////                navController.navigate(HOME_SCREEN_URL) {
//////                    popUpTo(LOGIN_URL) { inclusive = true }
//////                }
//////            } else {
//////                Toast.makeText(context, "Login Failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
//////            }
//////        }
//////    }
//////}
////
