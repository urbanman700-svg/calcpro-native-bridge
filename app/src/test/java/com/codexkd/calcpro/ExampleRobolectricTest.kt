package com.codexkd.calcpro

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class ExampleRobolectricTest {
  @Test
  fun useAppContext() {
    val appContext = ApplicationProvider.getApplicationContext<Context>()
    assertEquals("com.codexkd.calcpro", appContext.packageName)
  }
}