
package com.example.mastermartini_grupo2

import com.example.mastermartini_grupo2.model.Recipe
import com.example.mastermartini_grupo2.viewmodel.RecipeViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class RecipeViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var viewModel: RecipeViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        val application = RuntimeEnvironment.getApplication()
        viewModel = RecipeViewModel(application)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun getRecipeValidationErrors_withValidRecipe_returnsEmptySet() {
        val recipe = Recipe(
            id = 1L,
            name = "Pizza",
            description = "Pizza con queso",
            estimatedTime = "30 minutos",
            imagePath = null
        )

        val errors = viewModel.getRecipeValidationErrors(recipe)

        assertEquals(emptySet<String>(), errors)
    }

    @Test
    fun getRecipeValidationErrors_withEmptyName_returnsNameError() {
        val recipe = Recipe(
            id = 1L,
            name = "",
            description = "Pizza con queso",
            estimatedTime = "30 minutos",
            imagePath = null
        )

        val errors = viewModel.getRecipeValidationErrors(recipe)

        assertEquals(setOf("nombre"), errors)
    }

    @Test
    fun getRecipeValidationErrors_withEmptyDescription_returnsDescriptionError() {
        val recipe = Recipe(
            id = 1L,
            name = "Pizza",
            description = "",
            estimatedTime = "30 minutos",
            imagePath = null
        )

        val errors = viewModel.getRecipeValidationErrors(recipe)

        assertEquals(setOf("descripcion"), errors)
    }

    @Test
    fun getRecipeValidationErrors_withEmptyEstimatedTime_returnsTimeError() {
        val recipe = Recipe(
            id = 1L,
            name = "Pizza",
            description = "Pizza con queso",
            estimatedTime = "",
            imagePath = null
        )

        val errors = viewModel.getRecipeValidationErrors(recipe)

        assertEquals(setOf("tiempo"), errors)
    }

    @Test
    fun getRecipeValidationErrors_withAllFieldsEmpty_returnsAllErrors() {
        val recipe = Recipe(
            id = 1L,
            name = "",
            description = "",
            estimatedTime = "",
            imagePath = null
        )

        val errors = viewModel.getRecipeValidationErrors(recipe)

        assertEquals(
            setOf("nombre", "descripcion", "tiempo"),
            errors
        )
    }
}
