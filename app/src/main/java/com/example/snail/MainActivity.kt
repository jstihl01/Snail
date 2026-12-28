package com.example.snail

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.snail.data.*
import com.example.snail.ui.models.*
import com.example.snail.ui.screens.*
import com.example.snail.ui.theme.SnailTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { SnailTheme { SnailApp() } }
    }
}

private enum class AppScreen { MAIN, ROUTINE, EXERCISES, ROUTINES, TRAINING }

@Composable
private fun SnailApp() {
    val context = LocalContext.current
    val loaded = remember { runCatching { AppDataStorage.load(context) } }
    val initial = loaded.getOrNull()
    if (initial == null) { Text("No se pudieron abrir los datos. Se han conservado: ${loaded.exceptionOrNull()?.message}"); return }
    var data by remember { mutableStateOf(initial) }
    var error by remember { mutableStateOf<String?>(null) }
    var current by remember { mutableStateOf(AppScreen.MAIN) }
    var nextId by remember { mutableLongStateOf(data.nextId()) }
    var routineName by remember { mutableStateOf("") }
    var routineExercises by remember { mutableStateOf(emptyList<RoutineExercise>()) }
    var trainingRoutine by remember { mutableStateOf<SavedRoutine?>(null) }
    var transfer by remember { mutableStateOf(false) }

    fun save(updated: AppData): Boolean = try {
        AppDataStorage.save(context, updated)
        data = updated
        nextId = maxOf(nextId, updated.nextId())
        true
    } catch (exception: Exception) { error = exception.message ?: "Error al guardar"; false }
    fun cancelRoutine() {
        routineName = ""; routineExercises = emptyList()
        current = AppScreen.MAIN
    }
    fun closeExercises() {
        save(data.copy(exercises = data.exercises.filter { it.name.isNotBlank() }.map { it.copy(selected = false, selectionOrder = null) }))
        current = AppScreen.ROUTINE
    }
    fun changeExercises(items: List<ExerciseItem>) {
        fun catalogue(values: List<ExerciseItem>) = values.map { it.copy(selected = false, selectionOrder = null) }
        val updated = data.copy(exercises = items)
        // Selection is transient; avoid rewriting all history on every catalogue tap.
        if (catalogue(items) == catalogue(data.exercises)) data = updated else save(updated)
    }
    BackHandler(enabled = current == AppScreen.EXERCISES || current == AppScreen.ROUTINES) {
        if (current == AppScreen.EXERCISES) closeExercises() else current = AppScreen.MAIN
    }
    when (current) {
        AppScreen.MAIN -> MainScreen(data.workouts, data.routines.isNotEmpty(),
            onNewRoutine = { routineName = ""; routineExercises = emptyList(); current = AppScreen.ROUTINE },
            onNewTraining = { current = AppScreen.ROUTINES },
            onDeleteWorkout = { id -> save(data.copy(workouts = data.workouts.filterNot { it.id == id })) },
            onTransfer = { transfer = true })
        AppScreen.ROUTINE -> NuevaRutinaScreen(routineName, { routineName = it }, routineExercises, { routineExercises = it },
            onBack = ::cancelRoutine, onNewExercise = { current = AppScreen.EXERCISES }, onSave = {
                val updated = data.copy(routines = data.routines + SavedRoutine(nextId++, routineName.trim(), routineExercises))
                if (save(updated)) cancelRoutine()
            })
        AppScreen.EXERCISES -> AñadirEjercicioScreen(data.exercises.sortedByExerciseName(), ::changeExercises,
            onBack = ::closeExercises, onAdd = { names ->
                var id = (routineExercises.maxOfOrNull { it.id } ?: -1) + 1
                routineExercises = routineExercises + names.map { RoutineExercise(id++, it) }
                closeExercises()
            })
        AppScreen.ROUTINES -> MisRutinasScreen(data.routines, onBack = { current = AppScreen.MAIN },
            onDeleteRoutine = { id -> save(data.copy(routines = data.routines.filterNot { it.id == id })) },
            onStart = { trainingRoutine = it; current = AppScreen.TRAINING },
            onRoutineColorChange = { id, color -> save(data.changeRoutineColor(id, color)) })
        AppScreen.TRAINING -> trainingRoutine?.let { routine ->
            NuevoEntrenamientoScreen(routine, data.workouts, onBack = {
                current = AppScreen.ROUTINES; trainingRoutine = null
            }, onSave = { exercises, start, end ->
                val workout = SavedWorkout(nextId++, routine.name, System.currentTimeMillis(), exercises, routine.colorIndex, routine.id, start, end)
                if (save(data.copy(workouts = data.workouts + workout))) { trainingRoutine = null; current = AppScreen.MAIN }
            })
        }
    }
    if (transfer) DataTransferDialog(data, onImport = { save(it) }, onDismiss = { transfer = false })
    error?.let { message -> androidx.compose.material3.AlertDialog(onDismissRequest = { error = null },
        text = { Text(message) }, confirmButton = { androidx.compose.material3.TextButton(onClick = { error = null }) { Text("Cerrar", maxLines = 1) } }) }
}
