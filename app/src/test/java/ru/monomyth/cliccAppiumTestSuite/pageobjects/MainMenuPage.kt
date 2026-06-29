package ru.monomyth.cliccAppiumTestSuite.pageobjects

import io.appium.java_client.AppiumBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.By

/**
 * //todo
 */
class MainMenuPage(driver: AndroidDriver) : BasePage(driver) {
    val popupDeclineButton: By = AppiumBy.xpath("//android.widget.Button[@text='Decline']")
    val popupAcceptButton: By = AppiumBy.xpath("//android.widget.Button[@text='Accept']")
    val easyButton : By = AppiumBy.xpath("//android.widget.Button[@text='EASY']")

    /**
     * Clicks bottom-right space on the screen, used to dismiss popup window on startup.
     * Coordinates are sourced from the driver and adjusted to avoid screen edges that
     * might interact with system panels instead of the app window.
     */
    fun tapBottomRight() {
        val size = driver.manage().window().size
        val safeWidthCoordinate = (size.width * 0.9).toInt()
        val safeHeightCoordinate = (size.height * 0.9).toInt()

        tapCoordinates(safeWidthCoordinate, safeHeightCoordinate)
    }
}
