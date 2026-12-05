package tss;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClaseEchivalentaTest {
    @ParameterizedTest(name = "1a · C{index} | n = {0} | rezultat așteptat = {1}")
    @CsvSource({
        "1789, DA",
        "1233, NU",
        "27, Numarul nu este valid",
        "102000, Numarul nu este valid"
    })
    void partitie(int n, String rezultatAsteptat) {
        assertEquals(rezultatAsteptat, PatratPerfect.calculeaza(n));
    }
}
