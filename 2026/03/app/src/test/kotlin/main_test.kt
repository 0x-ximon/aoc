import kotlin.test.Test
import kotlin.test.assertEquals

class TestMain {
    val data: List<String> =
        listOf(
            "#.#.#",
            ".....",
            "#.#.#",
            ".....",
            "#.#.#",
        )

    @Test
    fun testFirst() {
        val firstExpected = 5
        val firstActual = first(data)
        assertEquals(firstExpected, firstActual)
    }

    @Test
    fun testSecond() {
        val secondExpected = 0
        val secondActual = second(data)
        assertEquals(secondExpected, secondActual)
    }
}
