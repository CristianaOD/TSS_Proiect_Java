package tss;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CauzaEfectTest {
    @ParameterizedTest(name = "1c · R{index} | n = {0} | rezultat așteptat = {1}")
    @CsvSource({
        "43, Numarul nu este valid",
        "9999, DA",
        "1899, NU"
    })
    void regula(int n, String rezultatAsteptat) {
        assertEquals(rezultatAsteptat, PatratPerfect.calculeaza(n));
    }
}
