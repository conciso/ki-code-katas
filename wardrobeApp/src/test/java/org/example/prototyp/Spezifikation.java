package org.example.prototyp;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Liest die passenden Farben eines Farbtyps aus {@code spezifikation.md}. */
public final class Spezifikation {

    private static final Path DATEI = Path.of("spezifikation.md");

    private Spezifikation() {
    }

    public static List<String> passendeFarben(String farbtyp) {
        List<String> zeilen;
        try {
            zeilen = Files.readAllLines(DATEI);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        int abschnitt = zeilen.indexOf("### Farbtyp " + farbtyp);
        if (abschnitt < 0) {
            throw new AssertionError("spezifikation.md beschreibt den Farbtyp „" + farbtyp + "“ nicht");
        }
        int start = -1;
        for (int i = abschnitt + 1; i < zeilen.size() && !zeilen.get(i).startsWith("#"); i++) {
            if (zeilen.get(i).trim().equals("**Passende Farben**")) {
                start = i + 1;
                break;
            }
        }
        if (start < 0) {
            throw new AssertionError("spezifikation.md nennt keine passenden Farben für „" + farbtyp + "“");
        }
        List<String> farben = new ArrayList<>();
        for (int i = start; i < zeilen.size() && zeilen.get(i).startsWith("- "); i++) {
            String eintrag = zeilen.get(i).substring(2);
            int doppelpunkt = eintrag.indexOf(':');
            if (doppelpunkt >= 0) {
                eintrag = eintrag.substring(doppelpunkt + 1);
            }
            Arrays.stream(eintrag.split(",")).map(String::trim).filter(s -> !s.isEmpty()).forEach(farben::add);
        }
        return farben;
    }
}
