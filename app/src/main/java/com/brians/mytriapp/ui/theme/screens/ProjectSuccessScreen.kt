package com.brians.mytriapp.ui.theme.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.brians.mytriapp.navigation.HOME_SCREEN_URL
import com.brians.mytriapp.navigation.PROJECT_CREATION_URL
import com.brians.mytriapp.navigation.PROJECT_HUB_SCREEN_URL
import com.brians.mytriapp.ui.theme.MytriappTheme

@Composable
fun ProjectSuccessScreen(navController: NavHostController) {
    // Animation for the checkmark
    val scale = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        scale.animateTo(
            targetValue = 1.2f,
            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // 1. Animated Success Icon
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            modifier = Modifier
                .size(120.dp)
                .scale(scale.value),
            tint = Color(0xFF4CAF50)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // 2. Success Text
        Text(
            text = "Project Launched!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Your vision is now live for the world to see. Time to share it with your community!",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(48.dp))

        // 3. Navigation Buttons
        Button(
            onClick = {
                // Navigate to My Projects and clear the "Success" and "Create" screens from history
                navController.navigate(PROJECT_CREATION_URL) {
                    popUpTo(PROJECT_HUB_SCREEN_URL) { inclusive = false }
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            Text("View My Project", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        TextButton(
            onClick = { navController.navigate(HOME_SCREEN_URL) },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Back to Home", color = Color.Gray)
        }
    }
}
@Preview(showBackground = true)
@Composable
fun ProjectsScreenPreview(){
    MytriappTheme() {
        ProjectSuccessScreen(navController = rememberNavController())
    }
}