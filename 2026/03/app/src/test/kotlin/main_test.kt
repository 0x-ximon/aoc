import kotlin.test.Test
import kotlin.test.assertEquals

class TestMain {
    @Test
    fun testFirst() {
        val data: List<String> =
            listOf(
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
            )

        val firstExpected = 5
        val firstActual = first(data)
        assertEquals(firstExpected, firstActual)
    }

    @Test
    fun testSecond() {
        val data: List<String> =
            listOf(
                "..#....",
                "....#..",
                ".#....#",
                "...#...",
                "#....#.",
                "..#....",
                "....#..",
            )

        val secondExpected = 6
        val secondActual = second(data)
        assertEquals(secondExpected, secondActual)
    }
}
