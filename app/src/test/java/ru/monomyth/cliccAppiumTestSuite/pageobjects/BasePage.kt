package ru.monomyth.cliccAppiumTestSuite.pageobjects

import io.appium.java_client.TouchAction
import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration
import java.util.concurrent.TimeoutException
import io.appium.java_client.touch.offset.PointOption
import org.openqa.selenium.By
import org.openqa.selenium.interactions.Action

//todo add javadocs + mention the reason for all the overwrites (selenium)
open class BasePage(protected val driver: AndroidDriver) {

    protected val wait: WebDriverWait = WebDriverWait(driver, Duration.ofSeconds(5))

    fun click(element: WebElement) {
        wait.until(ExpectedConditions.elementToBeClickable(element))
        element.click()
    }

    fun sendKeys(element: WebElement, text: String) {
        wait.until(ExpectedConditions.visibilityOf(element))
        element.clear()
        element.sendKeys(text)
    }

    fun getText(element: WebElement): String {
        wait.until(ExpectedConditions.visibilityOf(element))
        return element.text
    }

    /**
     * Script chosen over PointerInput for being more concise and readable
     */
    fun tapCoordinates(x: Int,y: Int) {
        driver.executeScript("mobile: clickGesture", mapOf(
            "x" to x,
            "y" to y
        ))
    }

    fun isDisplayed(by: By, timeoutSeconds: Long = 1): Boolean {
        return try {
            WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.visibilityOf(driver.findElement(by)))
            true
        } catch (e: Exception) {
            false
        }
    }

    fun pressBack() {
        driver.pressKey(KeyEvent(AndroidKey.BACK))
    }

    fun pressHome() {
        driver.pressKey(KeyEvent(AndroidKey.HOME))
    }

    fun relaunchApp(){
        flagWritingWait()
        driver.terminateApp("com.clicc")
        wait.until { driver -> (driver as AndroidDriver).currentPackage != "com.clicc" }
        driver.activateApp("com.clicc")
        wait.until { driver -> (driver as AndroidDriver).currentPackage=="com.clicc" }
    }

    /**
     * App's code writes flags (likely using SharedPrefs) without use of either
     * lifecycle scope management or async - closing the app aborts the process.
     * While normally this would be a bug, for the purposes of this portfolio project I am knowingly
     * choosing to accommodate it in order to demonstrate the test cases working properly.
     * In a real project this would be raised to the dev team as a ticket. Likewise, use of sleep()
     * would also be normally avoided if at all possible.
     *
     * The method contains a hardcoded wait using sleep() with a minimal delay to ensure that the
     * flags are updated
     */
    private fun flagWritingWait(){
        Thread.sleep(50L) //a genuine magic number
    }


}