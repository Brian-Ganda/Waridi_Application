package com.brians.mytriapp.ui.theme.screens


import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.brians.mytriapp.data.ProjectViewModel
import com.brians.mytriapp.models.Project
import com.brians.mytriapp.navigation.PROJECT_CREATION_URL
import com.brians.mytriapp.ui.theme.MytriappTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectHubScreen(navController: NavHostController, viewModel: ProjectViewModel) {
    // We observe the live list from the ViewModel
    val myLaunchedProjects = viewModel.projects

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Project Hub", fontWeight = FontWeight.Bold) },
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
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // THE ACTION CARD: Navigate to Creation Screen
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate(PROJECT_CREATION_URL) },
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.AddCircle,
                        contentDescription = null,
                        tint = Color(0xFF4CAF50),
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(Modifier.width(12.dp))
                    Text("Launch another project", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Your Launched Projects",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            if (myLaunchedProjects.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No projects remaining.", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp)
                ) {
                    items(myLaunchedProjects) { project ->
                        // This item now handles its own delete call via the ViewModel
                        HubProjectItem(
                            project = project,
                            onDelete = { viewModel.deleteProject(project) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HubProjectItem(project: Project, onDelete: () -> Unit) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = project.imageResId),
                contentDescription = null,
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(start = 12.dp).weight(1f)) {
                Text(project.title, fontWeight = FontWeight.Bold)
                Text("Status: ${project.status}", fontSize = 12.sp, color = Color.Gray)
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete Project",
                    tint = Color.Red.copy(alpha = 0.7f)
                )
            }
        }
    }
}

// THE PREVIEW FIX
@SuppressLint("ViewModelConstructor", "ViewModelConstructorInComposable") // This makes the red lines go away!
@Preview(showBackground = true)
@Composable
fun ProjectHubScreenPreview() {
    val navController = rememberNavController()


    val viewModel = ProjectViewModel()
    MytriappTheme {

        ProjectHubScreen(navController = navController, viewModel = viewModel)
    }
}
