package tss;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ValoriFrontieraTest {
    @ParameterizedTest(name = "1b · Test {index} | n = {0} | rezultat așteptat = {1}")
    @CsvSource({
        "999, Numarul nu este valid",
        "1000, NU",
        "99999, NU",
        "100000, Numarul nu este valid",
        "1699, DA"
    })
    void frontiera(int n, String rezultatAsteptat) {
        assertEquals(rezultatAsteptat, PatratPerfect.calculeaza(n));
    }
}
