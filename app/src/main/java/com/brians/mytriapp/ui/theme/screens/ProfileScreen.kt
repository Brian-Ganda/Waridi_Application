package com.brians.mytriapp.ui.theme.screens


import android.annotation.SuppressLint
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.brians.mytriapp.data.ProfileViewModel
import com.brians.mytriapp.navigation.LOGIN_URL
import com.brians.mytriapp.ui.theme.MytriappTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavHostController, profileViewModel: ProfileViewModel) {
    // 1. DATA FROM VIEWMODEL
    // We pull the state from the ViewModel so it survives rotations
    val userProfile by profileViewModel.userProfile

    // Image Picker Launcher
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        profileViewModel.updateImage(uri)
    }
    // controlling the visibility of the Edit Dialog
    var showEditDialog by remember { mutableStateOf(false) }

// Local states for the text fields in the dialog
    var tempName by remember { mutableStateOf(userProfile.username) }
    var tempBio by remember { mutableStateOf(userProfile.bio) }

    if (showEditDialog) {
        // Re-syncing temporary values whenever the dialog opens
        LaunchedEffect(showEditDialog) {
            tempName = userProfile.username
            tempBio = userProfile.bio
        }
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Profile") },
            text = {
                Column {
                    OutlinedTextField(value = tempName, onValueChange = { tempName = it }, label = { Text("Name") })
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(value = tempBio, onValueChange = { tempBio = it }, label = { Text("Bio") })
                }
            },
            confirmButton = {
                Button(onClick = {
                    // Saving changes to the   ViewModel
                    profileViewModel.updateProfile(tempName, tempBio, userProfile.phoneNumber)
                    showEditDialog = false
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) { Text("Cancel") }
            }
        )
    }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("My Profile", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .background(Color(0xFFF8F9FA))
        ) {
            // 2. HEADER SECTION
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(contentAlignment = Alignment.BottomEnd) {
                    Surface(
                        modifier = Modifier.size(120.dp),
                        shape = CircleShape,
                        color = Color(0xFFF0F0F0),
                        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                    ) {
                        if (userProfile.imageUri != null) {
                            AsyncImage(
                                model = userProfile.imageUri,
                                contentDescription = "Profile Picture",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = null,
                                modifier = Modifier.padding(30.dp),
                                tint = Color.LightGray
                            )
                        }
                    }

                    // Add Photo Button
                    IconButton(
                        onClick = { launcher.launch("image/*") },
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFF4CAF50), CircleShape)
                            .border(2.dp, Color.White, CircleShape),
                    ) {
                        Icon(Icons.Default.AddAPhoto, null, modifier = Modifier.size(18.dp), tint = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(userProfile.username, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(userProfile.phoneNumber, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { showEditDialog = true }, // Opens the pop-up
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.padding(horizontal = 32.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                ) {
                    Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Edit Profile")
                }
            }

            // 3. BIO SECTION
            SectionHeader("About Me")
            SettingsContainer {
                Text(
                    text = userProfile.bio,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // 4. ACCOUNT PREFERENCES
            SectionHeader("Account Preferences")
            SettingsContainer {
                ProfileOptionItem(Icons.Default.Notifications, "Notifications", "On")
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = Color(0xFFEEEEEE))
                ProfileOptionItem(Icons.Default.Language, "Language", "English")
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = Color(0xFFEEEEEE))
                ProfileOptionItem(Icons.Default.Palette, "Theme", "Light Mode")
            }

            // 5. SECURITY & CONNECTIVITY
            SectionHeader("Security")
            SettingsContainer {
                ProfileOptionItem(Icons.Default.Lock, "Change Password", "")
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = Color(0xFFEEEEEE))
                ProfileOptionItem(Icons.Default.VerifiedUser, "Two-Factor Auth", "Highly Recommended")
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = Color(0xFFEEEEEE))
                ProfileOptionItem(Icons.Default.Link, "Connected Accounts", "Google, GitHub")
            }

            Spacer(modifier = Modifier.height(32.dp))

            // LOGOUT
            TextButton(
                onClick = { navController.navigate(LOGIN_URL) },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                colors = ButtonDefaults.textButtonColors(contentColor = Color.Red)
            ) {
                Text("Log Out", fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}



@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 8.dp),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun SettingsContainer(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 1.dp,
        content = { Column(content = content) }
    )
}

@Composable
fun ProfileOptionItem(icon: ImageVector, title: String, metadata: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Action */ }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            if (metadata.isNotEmpty()) {
                Text(metadata, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
        }
        Icon(Icons.Default.ChevronRight, null, tint = Color.LightGray, modifier = Modifier.size(20.dp))
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview(){

    val context = LocalContext.current

    MytriappTheme {
        ProfileScreen(
            navController = rememberNavController(),
            profileViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
        )
    }
}

