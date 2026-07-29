package ru.monomyth.cliccAppiumTestSuite.tests

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.MethodOrderer
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestMethodOrder
import org.junit.jupiter.api.condition.EnabledIf
import ru.monomyth.cliccAppiumTestSuite.pageobjects.MainMenuPage

/**
 * Test suite for fresh installation's popup behavior
 * Expected behavior -
 * 1. Popup appears in the UI
 * 2. Anything but an explicit user click on the "Agree" button results in popup re-appearing
 * on later launches
 *
 * The first test (firstLaunchFeaturesAPopup) is critical
 *
 * @author MonomythConverence
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation::class) // used to facilitate critical test running first
class StartupTest : BaseTest() {

    companion object {
        var criticalTestPassed = false
        @JvmStatic  // still needed despite being coded in Kotlin, otherwise @EnabledIf will fail
        fun criticalTestPassed(): Boolean = criticalTestPassed
    }

    @Test
    @DisplayName("New users are expected to be shown a popup on first launch")
    @Order(1)
    @Tag("critical")
    fun firstLaunchFeaturesAPopup() {
        val mainMenuPage = MainMenuPage(driver)

        val popupVisibility = mainMenuPage.isDisplayed(mainMenuPage.popupAcceptButton)
                && mainMenuPage.isDisplayed(mainMenuPage.popupDeclineButton)
        if (popupVisibility) criticalTestPassed=true // now all the followup tests can be meaningfully ran.

        assertTrue(
            popupVisibility,
            "Critical: Popup was expected on the first launch but could not be detected" +
                    "\nAborting subsequent popup tests"
        )


    }

    @Test
    @DisplayName("After clicking \"Agree\" on popup it no longer reappears on subsequent launches")
    @EnabledIf("criticalTestPassed")
    fun clickingAgreeMakesPopupGoAway() {
        val mainMenuPage = MainMenuPage(driver)
        mainMenuPage.click(driver.findElement(mainMenuPage.popupAcceptButton))
        mainMenuPage.relaunchApp()
        assertFalse(
            mainMenuPage.isDisplayed(mainMenuPage.popupAcceptButton),
            "Popup expected to disappear but it still present on relaunch after clicking \"Agree\""
        )
    }

    @Test
    @DisplayName("If user relaunches the app when encountering the popup without any interactions with the app the popup re-appears")
    @EnabledIf("criticalTestPassed")
    fun relaunchingAppOnPopupCausesItToReappear() {
        val mainMenuPage = MainMenuPage(driver)
        mainMenuPage.relaunchApp()
        assertTrue(
            mainMenuPage.isDisplayed(mainMenuPage.popupAcceptButton),
            "Popup expected to re-appear but it no longer does - simply relaunching the app should not cause this"
        )
    }

    @Test
    @DisplayName("When clicking \"Decline\" on popup it does reappears on subsequent launch")
    @EnabledIf("criticalTestPassed")
    fun clickingDeclineResultsInPopupReappearing() {
        val mainMenuPage = MainMenuPage(driver)
        mainMenuPage.click(driver.findElement(mainMenuPage.popupDeclineButton))
        mainMenuPage.relaunchApp()
        assertTrue(
            mainMenuPage.isDisplayed(mainMenuPage.popupAcceptButton),
            "Popup expected to re-appear but it no longer does - clicking on \"Decline\" should not cause this"
        )
    }

    @Test
    @DisplayName("When dismissing the popup via clicking outside of its window it re-appears on subsequent launch")
    @EnabledIf("criticalTestPassed")
    fun clickingOutsideOfPopupResultsInPopupReappearing() {
        val mainMenuPage = MainMenuPage(driver)
        mainMenuPage.tapBottomRight()
        mainMenuPage.relaunchApp()
        assertTrue(
            mainMenuPage.isDisplayed(mainMenuPage.popupAcceptButton),
            "Popup expected to re-appear but it no longer does - dismissing it via clicking outside its window should not cause this"
        )
    }

    @Test
    @DisplayName("When dismissing the popup via back-press re-appears on subsequent launch")
    @EnabledIf("criticalTestPassed")
    fun doingABackPressOnPopupResultsInPopupReappearing() {
        val mainMenuPage = MainMenuPage(driver)
        mainMenuPage.pressBack()
        mainMenuPage.relaunchApp()
        assertTrue(
            mainMenuPage.isDisplayed(mainMenuPage.popupAcceptButton),
            "Popup expected to re-appear but it no longer does - dismissing it via clicking outside its window should not cause this"
        )
    }

}
