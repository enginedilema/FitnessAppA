package org.insbaixcamp.appfitnessa

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.insbaixcamp.appfitnessa.ui.screen.WeightTrackingScreen
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WeightTrackingIntegrationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun afegirNouPes_actualitzaPesActualIAfagaUnRegistre() {
        composeTestRule.setContent {
            AppFitnessATheme {
                WeightTrackingScreen(
                    pesActual = 60.0,
                    pesObjectiu = 58.0,
                    alçada = 170
                )
            }
        }

        // Comprovar pes actual inicial
        composeTestRule.onNodeWithText("60.0 Kg").assertIsDisplayed()

        // Introduir un nou pes
        composeTestRule.onNodeWithText("Pes en Kg").performTextClearance()
        composeTestRule.onNodeWithText("Pes en Kg").performTextInput("62.5")

        // Fer clic al botó Guardar pes
        composeTestRule.onNodeWithText("Guardar pes").performClick()
// Verificar que el pes actual s'ha actualitzat
        composeTestRule
            .onNodeWithTag("current_weight")
            .assertIsDisplayed()
            .assertTextEquals("62.5 Kg")

// Verificar que s'ha afegit un registre
        composeTestRule
            .onNodeWithTag("weight_history_item")
            .assertIsDisplayed()
            .assertTextEquals("62.5 Kg")
    }
}
