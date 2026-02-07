package com.brians.mytriapp.ui.theme.screens



import android.annotation.SuppressLint
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.brians.mytriapp.navigation.EXPLORE_SCREEN_URL
import com.brians.mytriapp.navigation.HOME_SCREEN_URL
import com.brians.mytriapp.navigation.PROFILE_SCREEN_URL
import com.brians.mytriapp.navigation.PROJECT_HUB_SCREEN_URL
import com.brians.mytriapp.ui.theme.MytriappTheme
import androidx.compose.foundation.Image
import com.brians.mytriapp.models.Project
import com.brians.mytriapp.navigation.PROJECT_DETAILS_SCREEN_URL
import com.brians.mytriapp.R
import com.brians.mytriapp.data.ProjectViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController,viewModel: ProjectViewModel) {

    val projectList = viewModel.projects
    
    val featuredProject = Project(
        "Smart Garden Hub",
        "by EcoLife Systems",
        R.drawable.smartgardenhub,
        3000.0, 5000.0, "Tech", "LIVE", 0.6f
    )
    Scaffold(
        bottomBar = { SimpleBottomNav(navController) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(Color(0xFFF8F9FA))
        ) {
            // 1. Header Section
            HomeHeader()

            // 2. Featured Projects of my project (Horizontal Scroll)
            SectionTitle("Featured Projects")
            ProjectListItem(project = featuredProject, navController =navController)

            // 3. Categories in homescreen
            SectionTitle("Categories")
            CategoryGrid()

            // 4.  Recommendation for me
            SectionTitle("Recommended for You")
            RecommendationCard(navController)

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun HomeHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Hello, Brian!", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
            Text("Discover Waridi", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
        }
        IconButton(
            onClick = { /* Go to Notifications */ },
            modifier = Modifier.background(Color.White, CircleShape).border(1.dp, Color(0xFFEEEEEE), CircleShape)
        ) {
            Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.Black)
        }
    }
}

@Composable
fun ProjectListItem(project: Project, navController: NavHostController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable {
                // Navigate using the actual project title from the model
                navController.navigate("${PROJECT_DETAILS_SCREEN_URL}/${project.title}")
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. THE PROJECT IMAGE

            Image(
                painter = painterResource(id = project.imageResId),
                contentDescription = project.title,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.LightGray),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .padding(start = 16.dp)
                    .weight(1f) // Takes up remaining space
            ) {
                // 2. PROJECT INFO
                Text(
                    text = project.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    maxLines = 1 // Keeps UI clean if title is long
                )
                Text(
                    text = project.creator,
                    fontSize = 12.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(12.dp))

                // 3. PROGRESS SECTION
                LinearProgressIndicator(
                    progress = { project.progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    color = Color(0xFF4CAF50), // Your app's green
                    trackColor = Color(0xFFE8F5E9),
                    strokeCap = StrokeCap.Round
                )

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${(project.progress * 100).toInt()}% funded",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32)
                    )
                    // Optional: show status tag
                    Text(
                        text = project.status,
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}



@Composable
fun CategoryGrid() {
    val categories = listOf(
        "Tech" to Icons.Default.Build,
        "Arts" to Icons.Default.Brush,
        "Games" to Icons.Default.Gamepad,
        "Food" to Icons.Default.Restaurant
    )
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        categories.forEach { (name, icon) ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(
                    modifier = Modifier.size(60.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    shadowElevation = 2.dp
                ) {
                    Icon(icon, contentDescription = null, modifier = Modifier.padding(16.dp), tint = Color(0xFF4CAF50))
                }
                Text(name, modifier = Modifier.padding(top = 8.dp), style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable

fun RecommendationCard(navController: NavHostController) {
    // Sample list for recommendations
    val recommended = listOf(
        Project("Smart Home Hub", "Eco Systems", R.drawable.technology, 2000.0, 5000.0, "Tech", "LIVE", 0.4f),
        Project("Flood Victims Fund", "Red Cross", R.drawable.philanthropy, 8000.0, 10000.0, "Charity", "LIVE", 0.8f),
        Project("Maliza Ukame", "Green Kenya", R.drawable.water, 5000.0, 5000.0, "Environment", "LIVE", 1.0f)
    )

    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Column {
            recommended.forEach { project ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("${PROJECT_DETAILS_SCREEN_URL}/${project.title}") }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // --- THE PROJECT IMAGE ---
                    Image(
                        painter = painterResource(id = project.imageResId),
                        contentDescription = null,
                        modifier = Modifier
                            .size(60.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Column(modifier = Modifier.padding(start = 16.dp)) {
                        Text(project.title, fontWeight = FontWeight.Bold)
                        Text(
                            "Support this ${project.category} project",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray
                        )
                    }
                }
                if (project != recommended.last()) {
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = Color(0xFFEEEEEE))
                }
            }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(start = 24.dp, top = 32.dp, bottom = 16.dp),
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun SimpleBottomNav(navController: NavHostController) {
    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text(HOME_SCREEN_URL) },
            selected = true,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, null) },
            label = { Text("Explore") },
            selected = false,
            onClick = { navController.navigate(EXPLORE_SCREEN_URL) }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, null) },
            label = { Text("Profile") },
            selected = false,
            onClick = {navController.navigate(PROFILE_SCREEN_URL) }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, null) },
            label = { Text("Projects") },
            selected = false,
            onClick = {navController.navigate(PROJECT_HUB_SCREEN_URL) }
        )

    }
}




@SuppressLint("ViewModelConstructorInComposable")
@Composable
@Preview(showBackground = true)
fun HomeScreenPreview(){
    val navController = rememberNavController()

    // Create a temporary ViewModel
    val viewModel = ProjectViewModel()
    MytriappTheme {
        HomeScreen(navController = navController,
        viewModel = viewModel
        )
    }
}