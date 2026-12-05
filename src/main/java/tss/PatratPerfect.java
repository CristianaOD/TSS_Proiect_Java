package tss;

public class PatratPerfect {
    static Boolean isPatratPerfect(Integer n) {
        Integer gasit = 0;
        for (int i = 1; i * i <= n; i++) {
            if (i * i == n) {
                gasit++;
            }
        }
        if (gasit == 1 && n >= 25)
            return true;
        else return false;
    }

    /**
     * Verifică dacă suma cifrelor zecimale este un pătrat perfect de cel puțin 25.
     *
     * @param n număr întreg, diferit de null
     * @return "Numarul nu este valid" în afara intervalului [1000, 99999].
     *         În interval, întoarce "DA" dacă suma respectă cerința și "NU" altfel.
     */
    public static String calculeaza(Integer n) {
        if (n >= 1000 && n <= 99999) {
            Integer nr = n, sum = 0;
            int c;
            while (nr > 0) {
                c = nr % 10;
                nr = nr / 10;
                sum = sum + c;
            }
            if (isPatratPerfect(sum))
                return "DA";
            else return "NU";
        } else {
            return "Numarul nu este valid";
        }
    }
}
