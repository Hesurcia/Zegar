

import org.example.Main;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ZegarTest {

    @Test
    void Zero() {
        assertEquals(
                "Y OOOO OOOO OOOOOOOOOOO OOOO",
                Main.convertTime("00:00:00")
        );
    }

    @Test
    void Popoludnie() {
        assertEquals(
                "O RROO RRRO YYROOOOOOOO YYOO",
                Main.convertTime("13:17:01")
        );
    }

    @Test
    void OstatniaSekunda() {
        assertEquals(
                "O RRRR RRRO YYRYYRYYRYY YYYY",
                Main.convertTime("23:59:59")
        );
    }

}
