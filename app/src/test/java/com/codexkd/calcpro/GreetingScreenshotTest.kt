package com.codexkd.calcpro

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.codexkd.calcpro.ui.theme.CalcProTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GreetingScreenshotTest {
  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun greeting_displaysHelloAndroid() {
    composeTestRule.setContent {
      CalcProTheme {
        Greeting("Android")
      }
    }
    composeTestRule.onNodeWithText("Hello Android!").assertExists()
  }
}