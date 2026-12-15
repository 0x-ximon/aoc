package ximon;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

public class MainTest {
    private final List<String> data =
            List.of("rgbrgbrgbr", "?rv", "o??v???y", "??bg?v??", "??b?????", "???");

    @Test
    public void testFirst() {
        final int firstExpected = 16;
        final int firstActual = Lib.first(data);
        assertEquals(firstExpected, firstActual);
    }

    @Test
    public void testSecond() {
        final int secondExpected = 0;
        final int secondActual = Lib.second(data);
        assertEquals(secondExpected, secondActual);
    }
}
