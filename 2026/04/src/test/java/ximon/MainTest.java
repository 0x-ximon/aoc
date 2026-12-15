package ximon;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

public class MainTest {

    @Test
    public void testFirst() {
        final List<String> data =
                List.of("rgbrgbrgbr", "?rv", "o??v???y", "??bg?v??", "??b?????", "???");

        final int firstExpected = 16;
        final int firstActual = Lib.first(data);
        assertEquals(firstExpected, firstActual);
    }

    @Test
    public void testSecond() {

        final List<String> data =
                List.of(
                        "rro??",
                        "?g",
                        "?g???",
                        "??r?????",
                        "??g?",
                        "??",
                        "yy?v?o",
                        "???v",
                        "b?g??",
                        "?y??v?or",
                        "????r?o",
                        "??",
                        "?????",
                        "?r??v?r");

        final int secondExpected = 16;
        final int secondActual = Lib.second(data);
        assertEquals(secondExpected, secondActual);
    }
}
