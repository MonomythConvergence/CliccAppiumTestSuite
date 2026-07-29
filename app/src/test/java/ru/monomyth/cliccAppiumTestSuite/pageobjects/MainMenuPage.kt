package ru.monomyth.cliccAppiumTestSuite.pageobjects

import io.appium.java_client.AppiumBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.By

/**
 * Main menu's Page Object.
 * Allows for interactions with game modes' buttons and the initial popup.
 * TODO: will later feature working with options/sub-menu
 *
 * @author MonomythConvergence
 */
class MainMenuPage(driver: AndroidDriver) : BasePage(driver) {
    //popup selectors
    val popupDeclineButton: By = AppiumBy.xpath("//android.widget.Button[@text='Decline']")
    val popupAcceptButton: By = AppiumBy.xpath("//android.widget.Button[@text='Accept']")

    //main menu selectors
    val easyButton: By = AppiumBy.xpath("//android.widget.Button[@text='EASY']")
    val scoreValue: By =
        AppiumBy.xpath("//android.widget.TextView[@resource-id='com.clicc:id/record_h']")

    //sub-menu selectors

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

    fun startEasyGame(): GamePage {
        click(driver.findElement(easyButton))
        return GamePage(driver)
    }
}
