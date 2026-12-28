package com.example.snail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.example.snail.ui.components.ActionText
import com.example.snail.ui.components.DeleteConfirmation
import com.example.snail.ui.models.*
import com.example.snail.ui.screens.*
import com.example.snail.ui.theme.SnailTheme
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.Shadows.shadowOf
import org.robolectric.shadow.api.Shadow
import org.robolectric.shadows.ShadowDialog
import org.robolectric.shadows.ShadowViewRootImpl
import org.robolectric.util.ReflectionHelpers
import android.view.inputmethod.InputMethodManager

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class NewFeaturesUiTest {
    @get:Rule val compose = createComposeRule()

    private fun field(label: String) = compose.onNodeWithContentDescription(label)
    private fun scrollTo(label: String) {
        compose.onNode(hasScrollToIndexAction()).performScrollToNode(hasContentDescription(label))
    }

    @Test fun keyboardAdvancesThroughOffscreenAndExtraRowsThenNextExercise() {
        val routine = SavedRoutine(1, "Prueba", listOf(
            RoutineExercise(1, "Press", "8", "6", "10"), RoutineExercise(2, "Remo", "1", "8", rir = "1")))
        compose.setContent { SnailTheme { Box(Modifier.height(500.dp)) {
            NuevoEntrenamientoScreen(routine, emptyList(), {}, { _, _, _ -> })
        } } }
        scrollTo("Añadir serie a Press")
        field("Añadir serie a Press").performClick()
        compose.onNodeWithContentDescription("Serie 9").assertExists()
        scrollTo("Press, serie 1, KG")
        field("Press, serie 1, KG").performClick().performTextInput("47.5")
        field("Press, serie 1, KG").assertTextContains("47,5")
        for (set in 1..9) {
            field("Press, serie $set, KG").assertIsFocused().performImeAction()
            field("Press, serie $set, Reps.").assertIsFocused().assertIsDisplayed().performImeAction()
        }
        field("Remo, serie 1, KG").assertIsFocused().assertIsDisplayed().performImeAction()
        field("Remo, serie 1, Reps.").assertIsFocused().performImeAction()
        field("Remo, serie 1, Reps.").assertIsNotFocused()
    }

    @Test fun longButtonLabelFitsAtLargeFontScaleWithoutWrappingOrClipping() {
        compose.setContent { SnailTheme {
            val density = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(density.density, 2f)) {
                Button({}, Modifier.width(135.dp)) { ActionText("+ Entrenamiento") }
            }
        } }
        val results = mutableListOf<TextLayoutResult>()
        compose.onNodeWithText("+ Entrenamiento").performSemanticsAction(SemanticsActions.GetTextLayoutResult) { it(results) }
        assertEquals(1, results.single().lineCount)
        assertFalse(results.single().hasVisualOverflow)
    }

}
