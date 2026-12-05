import major.mutation.Config;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;

public final class RuleazaMajor {
    private static final String[] SUITE = {
        "ClaseEchivalentaTest", "ValoriFrontieraTest", "CauzaEfectTest", "McdcTest"
    };

    public static void main(String[] args) throws Exception {
        if ("--mutant".equals(args[0])) {
            System.out.println(String.join(",", evalueazaSuite(Integer.parseInt(args[1]))));
            return;
        }

        Path jurnal = Path.of(args[0]);
        int[] mutanti;
        try (var linii = Files.lines(jurnal)) {
            mutanti = linii.filter(linie -> !linie.isBlank())
                .mapToInt(linie -> Integer.parseInt(linie.substring(0, linie.indexOf(':'))))
                .toArray();
        }
        if (mutanti.length == 0) {
            throw new IllegalStateException("Major nu a generat mutanți.");
        }
        String[] referinta = ruleazaProces(0);
        if (!Arrays.stream(referinta).allMatch("SUPRAVIETUITOR"::equals)) {
            throw new IllegalStateException("Rularea de referință a eșuat: " + String.join(",", referinta));
        }

        List<Callable<String[]>> executii = new ArrayList<>();
        for (int mutant : mutanti) {
            executii.add(() -> ruleazaProces(mutant));
        }
        ExecutorService procese = Executors.newFixedThreadPool(4);
        List<Future<String[]>> rezultate;
        try {
            rezultate = procese.invokeAll(executii);
        } finally {
            procese.shutdownNow();
        }

        List<String> matrice = new ArrayList<>();
        matrice.add("mutant," + String.join(",", SUITE));
        int[] ucisi = new int[SUITE.length];
        int[] expirari = new int[SUITE.length];
        int ucisiFunctional = 0;
        for (int i = 0; i < mutanti.length; i++) {
            String[] stari = rezultate.get(i).get();
            matrice.add(mutanti[i] + "," + String.join(",", stari));
            for (int j = 0; j < stari.length; j++) {
                if (esteUcis(stari[j])) {
                    ucisi[j]++;
                }
                if ("TIMEOUT".equals(stari[j])) {
                    expirari[j]++;
                }
            }
            if (Arrays.stream(stari, 0, 3).anyMatch(RuleazaMajor::esteUcis)) {
                ucisiFunctional++;
            }
        }
        Files.write(Path.of(args[1]), matrice, StandardCharsets.UTF_8);
        for (int j = 0; j < SUITE.length; j++) {
            System.out.printf(Locale.ROOT, "%s: %d/%d (%.2f%%), dintre care %d timeout%n",
                SUITE[j], ucisi[j], mutanti.length, 100.0 * ucisi[j] / mutanti.length, expirari[j]);
        }
        System.out.printf(Locale.ROOT, "Punctul 1, reunit: %d/%d (%.2f%%)%n",
            ucisiFunctional, mutanti.length, 100.0 * ucisiFunctional / mutanti.length);
    }

    private static boolean esteUcis(String stare) {
        return "UCIS".equals(stare) || "TIMEOUT".equals(stare);
    }

    private static String[] evalueazaSuite(int mutant) throws Exception {
        Config.__M_NO = mutant;
        ExecutorService executori = Executors.newFixedThreadPool(SUITE.length, sarcina -> {
            Thread fir = new Thread(sarcina);
            fir.setDaemon(true);
            return fir;
        });
        List<Callable<String>> verificari = new ArrayList<>();
        try {
            for (String suita : SUITE) {
                verificari.add(() -> evalueazaSuita(suita));
            }
            List<Future<String>> rezultate = executori.invokeAll(verificari, 5, TimeUnit.SECONDS);
            String[] stari = new String[SUITE.length];
            for (int i = 0; i < stari.length; i++) {
                Future<String> rezultat = rezultate.get(i);
                stari[i] = rezultat.isCancelled() ? "TIMEOUT" : rezultat.get();
            }
            return stari;
        } finally {
            executori.shutdownNow();
        }
    }

    private static String evalueazaSuita(String suita) {
        var cerere = LauncherDiscoveryRequestBuilder.request()
            .selectors(selectClass("tss." + suita)).build();
        var rezumat = new SummaryGeneratingListener();
        LauncherFactory.create().execute(cerere, rezumat);
        var rezultat = rezumat.getSummary();
        if (rezultat.getTestsStartedCount() == 0 || rezultat.getTestsAbortedCount() != 0) {
            throw new IllegalStateException("Suita nu a putut fi evaluată: " + suita);
        }
        return rezultat.getTotalFailureCount() == 0 ? "SUPRAVIETUITOR" : "UCIS";
    }

    private static String[] ruleazaProces(int mutant) throws Exception {
        String java = ProcessHandle.current().info().command().orElseThrow();
        Process proces = new ProcessBuilder(java, "-cp", System.getProperty("java.class.path"),
            RuleazaMajor.class.getName(), "--mutant", Integer.toString(mutant))
            .redirectErrorStream(true).start();
        if (!proces.waitFor(25, TimeUnit.SECONDS)) {
            proces.destroyForcibly();
            throw new IllegalStateException("Procesul Major nu a răspuns pentru mutantul " + mutant);
        }
        String iesire = new String(proces.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
        String ultimaLinie = iesire.lines().filter(linie -> !linie.isBlank())
            .reduce((anterioara, ultima) -> ultima).orElse("");
        String[] stari = ultimaLinie.split(",");
        if (proces.exitValue() != 0 || stari.length != SUITE.length) {
            throw new IllegalStateException("Mutantul " + mutant + ": " + iesire);
        }
        return stari;
    }
}
