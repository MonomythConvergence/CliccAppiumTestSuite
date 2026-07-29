package ru.monomyth.cliccAppiumTestSuite.tests

import io.qameta.allure.Allure
import io.qameta.allure.Description
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import ru.monomyth.cliccAppiumTestSuite.pageobjects.GamePage
import ru.monomyth.cliccAppiumTestSuite.pageobjects.MainMenuPage

/**
 * A compact user happy-path scenario sequence that serves as a smoke test.
 *
 * Since this test is not modular it's structured as a series of steps to allow us to pinpoint the
 * exact point where it fails.
 *
 * Important:
 * Step 6 *always* fails, however that is unquestionably a bug and thus this is expected behavior.
 *
 * @author MonomythConvergence
 */

class HappyPathSmokeTest : BaseTest() {
    @Test
    @Tag("smoke")
    @DisplayName("Happy-path single test sequence. Also used for smoke-testing.")
    @Description("Scenario: User opens the app. interacts with the system message, chooses " +
            "a game mode and gives it a quick try before closing the game and coming back later -" +
            "\nWe need to ensure that all the basic functionality is working correctly. ")
    fun happyPathTest() {
        var mainMenuPage = MainMenuPage(driver)

        Allure.step("1. Verify popup on initial screen") { _: Allure.StepContext -> //required to resolve overload ambiguity
            assertTrue(
                mainMenuPage.isDisplayed(mainMenuPage.popupAcceptButton),
                "Popup was not displayed"
            )
        }

        Allure.step("2. Dismiss popup via 'Accept' and confirm 'Easy' game mode button") { _: Allure.StepContext ->
            mainMenuPage.click(driver.findElement(mainMenuPage.popupAcceptButton))
            assertTrue(
                mainMenuPage.isDisplayed(mainMenuPage.easyButton),
                "'Accept' could not be clicked or 'Easy' game mode button was not found"
            )
        }

        var easyGamePage = Allure.step<GamePage>("3. Start Easy Game") { _: Allure.StepContext ->
            val page = mainMenuPage.startEasyGame()
            assertNotNull(page, "Failed to start Easy Game")
            page
        }

        Allure.step("4. Press correct color and confirm an increase in score") { _: Allure.StepContext ->
            assertTrue(
                easyGamePage.pressCorrectColorAndConfirmScoreIncrease(),
                "Failed to click a correct color button/Score increase not observed"
            )
        }

        Allure.step("5. Press incorrect color and confirm the toast message") { _: Allure.StepContext ->
            assertTrue(
                easyGamePage.pressIncorrectColorAndGetToastText() == "You have surpassed your record with: 1",
                "Failed to click an incorrect color button/correct Toast message did not appear"
            )
        }

        Allure.step("6. Return to main menu and confirm hi-score increase") { _: Allure.StepContext ->
            mainMenuPage = easyGamePage.returnToMainMenu()
            assertTrue(
                driver.findElement(mainMenuPage.scoreValue).text == "1",
                "Failed to return to the main menu/hi-score mismatch"
            )
        }

        Allure.step("7. Restart the app and confirm retention of the hi-score") { _: Allure.StepContext ->
            mainMenuPage.relaunchApp()
            mainMenuPage= MainMenuPage(driver)
            assertTrue(
                driver.findElement(mainMenuPage.scoreValue).text == "1",
                "Hi-score was not retained after restart"
            )
        }

        // If failing to set a new record is to be included in the smoke/happy test then the
        // String to check when failing to update the hi-score is "You have not surpassed your score"

        assert(true)
    }
}