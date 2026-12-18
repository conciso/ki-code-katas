# CLAUDE.md

Kleiderschrank-App (wardrobeApp): Man erfasst seine Kleidung digital und sieht, was zum eigenen Farbtyp passt (Frühling, Sommer, Herbst, Winter). Das Projekt ist Teil eines AI Coding Dojos und arbeitet spezifikationsgetrieben: erst `spezifikation.md`, dann Feature-Files, dann Klick-Prototyp, dann Tests.

## Struktur

- `spezifikation.md`: MVP (Funktionen, Bildschirme, Technik), Links auf die Feature-Files, Farbtypen mit passenden und unpassenden Farben. Die Quelle der Wahrheit.
- `features/*.feature`: BDD-Szenarien in Gherkin, auf Deutsch (`# language: de`).
- `prototyp/Main.dc.html`: lokale Kopie des Klick-Prototyps (siehe unten).
- `src/test/java/org/example/`
  - `FeaturesTest.java`: JUnit-Suite, führt alle Files aus `features/` mit Cucumber aus.
  - `steps/KleiderschrankSteps.java`: Schritt-Definitionen (deutsche Annotationen `@Angenommen`, `@Wenn`, `@Dann`).
  - `prototyp/Prototyp.java`: bedient den Prototyp wie eine Person (Knöpfe, Felder, Anzeige).
  - `prototyp/Spezifikation.java`: liest die passenden Farben eines Farbtyps aus `spezifikation.md`.
- `src/main/java/org/example/Main.java`: noch die IntelliJ-Vorlage, keine App-Logik.

## Befehle

```
mvn test
```

Java 21, Maven. Bericht danach unter `target/cucumber-report.html`. Jedes Szenario startet mit einem frischen Prototyp, das Ergebnis ist bei jedem Lauf gleich.

## Klick-Prototyp

- Der Prototyp ist ein Claude-Artefakt (Design-Canvas): https://claude.ai/artifact/8uRbB3LT22KTzmbQLVYvph (Slug `4001ccdf-a606-4de1-b86d-2a3d0dc2097a`, Datei `project/Main.dc.html`). Er ist privat.
- `prototyp/Main.dc.html` ist eine Kopie davon. **Beide müssen gleich bleiben:** Änderungen erst lokal machen, mit `mvn test` prüfen, dann ins Artefakt übertragen. Wurde das Artefakt im Browser geändert, zuerst die lokale Kopie erneuern.
- Die Tests führen nur die Logik im `<script type="text/x-dc">`-Block mit GraalJS aus (`renderVals()`, Handler wie `save`, `onName`). Sie prüfen, was angezeigt wird und was Knöpfe tun, nicht das Aussehen. Browser-Funktionen, die die Logik braucht, werden in `Prototyp.LAUFZEIT` nachgebildet (z. B. `URL.createObjectURL`).
- Neue Felder oder Aktionen im Prototyp müssen auch in `Prototyp.java` eingetragen werden (`FELDER`, `AUSWAHL`, `FEHLER`).
- Gestaltet mit dem Conciso-Designsystem (Klassen wie `.btn`, `.chip`, `.badge`, `.field`, Tokens `var(--…)`).

## Konventionen

- **Sprache:** Spezifikation, Feature-Files, Oberfläche und Antworten auf Deutsch, in einfacher, wenig technischer Sprache. In der Oberfläche Du-Form, deutsche Anführungszeichen „…“, keine Gedankenstriche.
- **Feature-Files:** klein und in sich abgeschlossen, ein Szenario je Datei, keine gemeinsame `Grundlage` über Dateien hinweg. Jedes Szenario legt seine Ausgangslage selbst fest (z. B. „mein Kleiderschrank ist leer“). Neue Feature-Files in `spezifikation.md` verlinken.
- **Schritte:** Ausgangslage, Handlungen und Prüfungen laufen über die Bedienung des Prototyps, nicht über direktes Setzen von Daten.
- **Pflichtangaben** eines Kleidungsstücks: Name, Art, Farbe, Farbtyp. Alles andere ist freiwillig.
- Fehlt etwas im Prototyp, schlägt der Test mit einer klaren Meldung fehl. Nicht die Feature-Files anpassen, damit Tests grün werden, sondern nachfragen.
