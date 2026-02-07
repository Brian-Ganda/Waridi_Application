package com.brians.mytriapp.ui.theme.screens


import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.brians.mytriapp.ui.theme.MytriappTheme
import com.brians.mytriapp.R
import com.brians.mytriapp.data.ProjectViewModel
import com.brians.mytriapp.models.Project
import com.brians.mytriapp.navigation.PROJECT_DETAILS_SCREEN_URL




val trendingProjects: List<Project> = listOf(
    Project("Solar Car X1", "by Helios Tech", R.drawable.solarcar, 5000.0, 10000.0, "Tech","LIVE", 0.75f),
    Project("Indie Game", "by Moonlit Studio", R.drawable.lostsoulgame,6000.0,12000.0,"Design", "LIVE", 0.40f),
    Project("Eco Fashion", "by Green Threads", R.drawable.ecofashionline,8000.0,21000.0,"Health", "LIVE", 0.90f),
    Project("End Drought", "by George Ronald", R.drawable.water,8000.0,21000.0,"Philanthropy", "LIVE", 0.60f),
    Project("Build Homes", "by John King", R.drawable.biulding,8000.0,21000.0,"Architecture", "LIVE", 0.20f)
)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreProjectsScreen(navController: NavHostController,viewModel: ProjectViewModel) {
    var searchQuery by remember { mutableStateOf("") }

//    this is a search query
    val trendingProjects = remember(searchQuery) {
        if (searchQuery.isEmpty()) {
            trendingProjects
        } else {
            trendingProjects.filter { project ->
                project.title.contains(searchQuery, ignoreCase = true) ||
                        project.category.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    // Sample Data
    val categories = listOf(
        "Tech" to R.drawable.technology,
        "Art" to R.drawable.art,
        "Architecture" to R.drawable.architechture,
        "Health" to R.drawable.medicine,
        "Philanthropy" to R.drawable.philanthropy

    )

    Scaffold(
        topBar = {
            Column {
                // BACK BUTTON HERE
                TopAppBar(
                    title = { Text("Explore", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    }
                )

                // Search Bar
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search projects...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF4CAF50),
                            unfocusedBorderColor = Color.LightGray
                        )
                    )
                }
            }
        }


    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // HORIZONTAL CATEGORIES
            item {
                Text(
                    "Categories",
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(categories) { (name, url) ->
                        CategoryCard(name, url) {
                            navController.navigate("category_results/$name")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // TRENDING PROJECTS
            item {
                Text(
                    "Trending Projects",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }

            items(trendingProjects) { project: Project ->// Replace with actual project list
                ProjectListItem(project = project, navController = navController)
            }
        }
    }
}

@Composable
fun CategoryCard(name: String, imageResId: Int, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(150.dp)
            .height(90.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp)
    ) {
        Box {
            Image(
                painter = painterResource(imageResId),
                contentDescription = name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            // Dark Gradient for text readability
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))
                        )
                    )
            )
            Text(
                text = name,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.BottomStart).padding(12.dp)
            )
        }
    }
}

@Composable
fun ProjectListItem(navController: NavHostController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp, 8.dp)
            .clickable { navController.navigate("${PROJECT_DETAILS_SCREEN_URL}/{projectTitle}") },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp)) {
            // Small project thumbnail
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(Color.LightGray, RoundedCornerShape(8.dp))
            )

            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text("Smart Garden Hub", fontWeight = FontWeight.Bold)
                Text("By EcoLife Systems", fontSize = 12.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { 0.6f },
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFF4CAF50)
                )
                Text("60% funded", fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }

        }
    }
}





@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun ExploreScreenPreview(){
    val navController = rememberNavController()

    val viewModel = ProjectViewModel()

    MytriappTheme() {
        ExploreProjectsScreen(navController = navController,
        viewModel = viewModel
        )
    }
}



