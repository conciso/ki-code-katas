# MVP

Das MVP ist die kleinste sinnvolle erste Version der App.

**Ziel:** Ich erfasse meinen Kleiderschrank digital und sehe, welche Kleidungsstücke zu meinem Farbtyp passen.

## Funktionen

| # | Funktion | Feature-File |
|---|---|---|
| 1 | Eigenen Farbtyp einmal festlegen (Frühling, Sommer, Herbst oder Winter) | fehlt noch |
| 2 | Kleidungsstück hinzufügen. Pflicht: Name, Art, Farbe, Farbtyp. Freiwillig: Foto, Größe, Marke | [hinzufügen](features/kleidungsstueck_hinzufuegen.feature), [Zusatzangaben](features/kleidungsstueck_zusatzangaben.feature), [Pflichtangaben](features/kleidungsstueck_pflichtangaben.feature), [Foto](features/kleidungsstueck_foto.feature) |
| 3 | Kleidungsstück ändern und entfernen | [ändern](features/kleidungsstueck_aendern.feature), [entfernen](features/kleidungsstueck_entfernen.feature) |
| 4 | Kleiderschrank als Liste anzeigen, filterbar nach Art (z. B. nur Jacken) | fehlt noch |
| 5 | Bei jedem Stück anzeigen, ob es zu meinem Farbtyp passt | [nach Farbtyp](features/kleidungsstuecke_nach_farbtyp.feature) |
| 6 | Farben vorschlagen, die zu meinem Farbtyp passen | [Farbvorschläge](features/farbvorschlaege.feature) |

## Nicht im MVP (kommt später)

- Outfits zusammenstellen
- Vorschläge passend zum Wetter
- Zählen, wie oft ein Stück getragen wurde
- Konto mit Anmeldung und Nutzung auf mehreren Geräten
- Kleiderschrank mit anderen teilen
- Farbe automatisch aus dem Foto erkennen

## Bildschirme

1. **Start:** Farbtyp wählen. Erscheint nur beim ersten Öffnen.
2. **Mein Kleiderschrank:** Liste aller Stücke mit Foto, Name und Markierung „passt zu mir“. Oben ein Filter nach Art, unten der Knopf „+ Hinzufügen“.
3. **Kleidungsstück erfassen:** Formular zum Eingeben oder Ändern der Angaben.
4. **Kleidungsstück ansehen:** Alle Angaben zu einem Stück, mit den Knöpfen „Ändern“ und „Entfernen“.
5. **Meine Farben:** Welche Farben zu meinem Farbtyp passen und welche nicht.

**Ablauf:** App öffnen → Farbtyp wählen → Kleidungsstücke erfassen → im Kleiderschrank sehen, was passt.

## Technik (Vorschlag)

- **Web-App im Browser:** Läuft auf Computer und Handy, ohne Installation und ohne App-Store.
- **Daten bleiben auf dem eigenen Gerät:** Gespeichert wird im Browser. Es gibt keinen Server und kein Konto. Das ist einfach und schützt die Daten.
- **Umgesetzt mit TypeScript und React:** Das sind weit verbreitete Werkzeuge für Web-Apps, mit vielen Anleitungen und Hilfen.
- **Feature-Files als automatische Tests:** Mit dem Werkzeug Cucumber werden die Feature-Files in `features/` direkt als Tests ausgeführt. So prüft man automatisch, ob die App macht, was beschrieben ist.

# BDD

Die Features sind als Gherkin-Feature-Files im Ordner `features/` beschrieben:

- [Kleidungsstück hinzufügen](features/kleidungsstueck_hinzufuegen.feature)
- [Zusätzliche Angaben zu einem Kleidungsstück](features/kleidungsstueck_zusatzangaben.feature)
- [Pflichtangaben beim Hinzufügen](features/kleidungsstueck_pflichtangaben.feature)
- [Foto zu einem Kleidungsstück](features/kleidungsstueck_foto.feature)
- [Kleidungsstück ändern](features/kleidungsstueck_aendern.feature)
- [Kleidungsstück entfernen](features/kleidungsstueck_entfernen.feature)
- [Farbvorschläge passend zum Farbtyp](features/farbvorschlaege.feature)
- [Kleidungsstücke nach Farbtyp anzeigen](features/kleidungsstuecke_nach_farbtyp.feature)

## Tests gegen den Klick-Prototyp

Die Feature-Files laufen als automatische Tests gegen den Klick-Prototyp:

```
mvn test
```

- Getestet wird die Kopie des Prototyps in `prototyp/Main.dc.html`. Wenn sich der Prototyp ändert, muss diese Kopie erneuert werden.
- Die Tests bedienen den Prototyp wie eine Person: Knöpfe drücken, Felder ausfüllen, ablesen, was angezeigt wird. Das Aussehen prüfen sie nicht.
- Jedes Szenario startet mit einem frischen Prototyp. Deshalb kommt bei jedem Lauf dasselbe Ergebnis heraus.
- Den Bericht gibt es danach unter `target/cucumber-report.html`.

# Farbtyp

Jedes Kleidungsstück hat einen **Farbtyp**. Er sagt, zu welchem Farbtyp das Stück passt.

Mögliche Farbtypen: Frühling, Sommer, Herbst, Winter

### Farbtyp Winter
Kühle, klare und kräftige Farben mit starkem Kontrast.

**Passende Farben**
- Grundfarben: Schwarz, Reinweiß, Anthrazit, Silbergrau, Marineblau
- Kräftige Farben: Königsblau, Smaragdgrün, Tannengrün, Rubinrot, Kirschrot, Pink, Fuchsia, Magenta, Violett, Lila, Zitronengelb
- Eisfarben: Eisblau, Eisrosa, Eismint, Eislila

**Unpassende Farben**
- Beige, Camel, Cremeweiß
- Orange, Terrakotta
- Senfgelb, Gold
- Olivgrün
- Rost- und Erdtöne
- Gedeckte Pastelltöne


