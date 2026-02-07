package com.brians.mytriapp.data

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.brians.mytriapp.models.Project
import com.brians.mytriapp.R


//research not finished

class ProjectViewModel : ViewModel() {

    // i will add more projects for the app to read from
    private val _projects = mutableStateListOf<Project>(
        Project("Solar Car X1", "by Helios Tech", R.drawable.solarcar, 5000.0, 10000.0, "Tech", "LIVE", 0.75f),
        Project("Indie Game", "by Moonlit Studio", R.drawable.lostsoulgame, 6000.0, 12000.0, "Design", "LIVE", 0.40f),
        Project("Eco Fashion", "by Green Threads", R.drawable.ecofashionline, 8000.0, 21000.0, "Health", "LIVE", 0.90f)
    )

    val projects: List<Project> get() = _projects

    // Logic to add a project (Used in Project Creation Screen)
    fun addProject(project: Project) {
        _projects.add(project)
    }

    // Logic to delete a project (Used in Project Hub)
    fun deleteProject(project: Project) {
        _projects.remove(project)
    }
}