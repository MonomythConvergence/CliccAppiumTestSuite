package ru.monomyth.cliccAppiumTestSuite.tests

import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.options.UiAutomator2Options
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import java.net.URL
import java.time.Duration

/**
 * Base test class.
 * Sets up the test environment (Appium settings, ensuring that apk is always installed fresh for modular testing)
 *
 * @author MonomythConvergence
 */
open class BaseTest {
    protected lateinit var driver: AndroidDriver

    @BeforeEach
    fun setUp() {
        val capabilities = UiAutomator2Options().apply {
            setPlatformName("Android")
            setAutomationName("UiAutomator2")
            setDeviceName("emulator-5554")

            setApp(System.getProperty("user.dir")+"/testapk/app-release.apk")
            setAppPackage("com.clicc")
            setNoReset(false)
            setFullReset(true)
        }

        driver = AndroidDriver(URL("http://127.0.0.1:4723"), capabilities)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5))
    }

    @AfterEach
    fun tearDown() {
        driver.quit()
    }
}