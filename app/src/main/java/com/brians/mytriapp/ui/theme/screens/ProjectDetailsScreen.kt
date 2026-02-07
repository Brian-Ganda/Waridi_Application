package com.brians.mytriapp.ui.theme.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.brians.mytriapp.navigation.PAYMENT_SCREEN_URL
import com.brians.mytriapp.ui.theme.MytriappTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectDetailsScreen(navController: NavHostController, projectTitle: String) {
    // 1. FIND THE PROJECT DATA
    // We look through our list to find the one that matches the title
    val project = trendingProjects.find { it.title == projectTitle }
    val appGreen = Color(0xFF4CAF50)

    // Handle case where project isn't found
    if (project == null) {
        Text("Project not found")
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(project.title, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = appGreen)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // 2. USE THE DATA FROM THE OBJECT
            Image(
                painter = painterResource(id = project.imageResId), // Real Image!
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(250.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    text = "Created by ${project.creator}", // Real Creator!
                    style = MaterialTheme.typography.bodySmall,
                    color = appGreen
                )

                Spacer(modifier = Modifier.height(16.dp))

                // PROGRESS BAR
                LinearProgressIndicator(
                    progress = { project.progress }, // Real Progress!
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                    color = appGreen,
                    trackColor = appGreen.copy(alpha = 0.2f),
                    strokeCap = StrokeCap.Round
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text("About this project", fontWeight = FontWeight.Bold)
                Text(
                    text = "Supporting ${project.title} helps us reach our goal of ${(project.progress * 100).toInt()}% funded!",
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(40.dp))

                Button(
                    onClick = { navController.navigate("$PAYMENT_SCREEN_URL/${project.title}") },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = appGreen)
                ) {
                    Text("Support this Project")
                }
            }
        }
    }
}








@Preview(showBackground = true)
@Composable
fun ProjectDetailsScreenPreview(){
    MytriappTheme {
        val navController = rememberNavController()
        ProjectDetailsScreen(
            navController=navController,
            projectTitle = "Solar Car X1"
        )
    }
}