package tss;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class McdcTest {
    @ParameterizedTest(name = "MC/DC T{index} | n = {0} | rezultat așteptat = {1}")
    @CsvSource({
        "999, Numarul nu este valid",
        "100000, Numarul nu este valid",
        "1699, DA",
        "1000, NU",
        "1899, NU"
    })
    void conditieIndependenta(int n, String rezultatAsteptat) {
        assertEquals(rezultatAsteptat, PatratPerfect.calculeaza(n));
    }
}
