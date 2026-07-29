package ru.monomyth.cliccAppiumTestSuite.pageobjects

import io.appium.java_client.AppiumBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.By

/**
 * A base Page Object for game screens - "Easy" and "Crazy" modes use it as-is, while "Hard" inherits
 * from it with minimal modifications due to its unique UI deviation (timer)
 *
 * @author MonomythConvegence
 */

open class GamePage(driver: AndroidDriver) : BasePage(driver) {
    //selectors
    val scoreValue: By =
        AppiumBy.xpath("//android.widget.TextView[@resource-id='com.clicc:id/puntuacion']")
    val recordValue: By =
        AppiumBy.xpath("//android.widget.TextView[@resource-id='com.clicc:id/record']")

    val targetColor: By =
        AppiumBy.xpath("//android.widget.TextView[@resource-id='com.clicc:id/color']")

    val topLeftButton: By = AppiumBy.xpath("(//android.widget.Button)[1]")
    val topRightButton: By = AppiumBy.xpath("(//android.widget.Button)[2]")
    val bottomLeftButton: By = AppiumBy.xpath("(//android.widget.Button)[3]")
    val bottomRightButton: By = AppiumBy.xpath("(//android.widget.Button)[4]")

    val toast: By = AppiumBy.xpath("//android.widget.Toast")

    fun getScore(): Int {
        return driver.findElement(scoreValue).text.toInt()
    }


    /**
     * Reads the correct color text from UI and uses in-code descriptions of the color buttons to
     * click the correct one.
     *
     * @return Boolean that reflects if the score was properly incremented after a "correct" click.
     */
    fun pressCorrectColorAndConfirmScoreIncrease(): Boolean {
        val correctText = driver.findElement(targetColor).text.uppercase()
        val oldScore = getScore()

        if (driver.findElement(topLeftButton).text == correctText)
            click(
                driver.findElement(
                    topLeftButton
                )

            ) else if (driver.findElement(topRightButton).text == correctText) click(
            driver.findElement(
                topRightButton
            )
        ) else if (driver.findElement(bottomLeftButton).text == correctText) click(
            driver.findElement(
                bottomLeftButton
            )
        ) else if (driver.findElement(bottomRightButton).text == correctText) click(
            driver.findElement(
                bottomRightButton
            )
        )
        return (getScore() == oldScore + 1)
    }

    /**
     * Reads the correct color text from UI and uses in-code descriptions of the color buttons to
     * click the  first button that does not match.
     *
     * @return a nullable String from that we try to read from the toast that should follow the
     * "incorrect" button press.
     */
    fun pressIncorrectColorAndGetToastText(): String? {
        val correctText = driver.findElement(targetColor).text.uppercase()

        if (driver.findElement(topLeftButton).text != correctText) click(
            driver.findElement(
                topLeftButton
            )
        ) else if (driver.findElement(topRightButton).text != correctText) click(
            driver.findElement(
                topRightButton
            )
        ) else if (driver.findElement(bottomLeftButton).text != correctText) click(
            driver.findElement(
                bottomLeftButton
            )
        ) else if (driver.findElement(bottomRightButton).text != correctText) click(
            driver.findElement(
                bottomRightButton
            )
        )

        return try {
            driver.findElement(toast).text
        } catch (e: Exception) {
            null
        }

    }

    fun returnToMainMenu(): MainMenuPage {
        pressBack()
        return MainMenuPage(driver)
    }
}


