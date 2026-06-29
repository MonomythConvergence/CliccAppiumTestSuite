package ru.monomyth.cliccAppiumTestSuite.config

import java.util.Properties


/**
 * Class for reading parameters from config.properties input file
 * todo decide if this approach is a good fit for the project - so far there seems to be little need for test parameters to begin with
 *
 * @author MonomythConvergence
 */
class TestConfig {

    companion object {
        private val PROPERTIES = Properties()

        init {
            try {
                val input =
                    TestConfig::class.java.classLoader?.getResourceAsStream("config.properties")
                if (input == null) {
                    throw IllegalStateException("Не найден config.properties в resources")
                }
                input.use { PROPERTIES.load(it) }
            } catch (e: Exception) {
                throw RuntimeException("Не удалось загрузить config.properties", e)
            }
        }
    }
//todo continue - need to ascertain that the getter is needed/works

    /**
     * Возвращает значение из файла по ключу-параметру.
     *
     * @param key строка-ключ свойства
     * @return String с искомым значением
     */
    operator fun get(key: String): String = PROPERTIES.getProperty(key)
}