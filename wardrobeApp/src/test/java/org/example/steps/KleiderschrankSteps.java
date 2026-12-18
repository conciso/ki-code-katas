package org.example.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.de.Angenommen;
import io.cucumber.java.de.Dann;
import io.cucumber.java.de.Wenn;
import org.example.prototyp.Prototyp;
import org.example.prototyp.Spezifikation;
import org.graalvm.polyglot.Value;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.example.prototyp.Prototyp.text;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Schritte der Feature-Files. Jedes Szenario bekommt einen frisch gestarteten Prototyp.
 * Alle Schritte bedienen den Prototyp über seine Knöpfe und Felder.
 */
public class KleiderschrankSteps {

    private static final String PASST = "Passt zu Dir";
    private static final String PASST_NICHT = "Passt nicht";

    private Prototyp prototyp;
    private List<String> farbVorschlag;

    @Before
    public void startePrototyp() {
        prototyp = new Prototyp();
    }

    @After
    public void beendePrototyp() {
        prototyp.close();
    }

    /** Pflichtangaben mit Beispielwerten; einzelne Werte lassen sich überschreiben. */
    private static Map<String, String> pflichtangaben(String name) {
        Map<String, String> angaben = new LinkedHashMap<>();
        angaben.put("Name", name);
        angaben.put("Art", "Oberteil");
        angaben.put("Farbe", "Schwarz");
        angaben.put("Farbtyp", "Winter");
        return angaben;
    }

    private Value kleidungsstueck(String name) {
        return prototyp.kleidungsstuecke().stream()
                .filter(v -> name.equals(text(v, "name")))
                .findFirst()
                .orElseThrow(() -> new AssertionError("„" + name + "“ ist nicht im Kleiderschrank"));
    }

    // ---------- Ausgangslage ----------

    @Angenommen("mein Kleiderschrank ist leer")
    public void kleiderschrankIstLeer() {
        prototyp.leereKleiderschrank();
    }

    @Angenommen("in meinem Kleiderschrank ist nur das Kleidungsstück {string}")
    public void nurDasKleidungsstueck(String name) {
        prototyp.leereKleiderschrank();
        prototyp.fuegeHinzu(pflichtangaben(name));
    }

    @Angenommen("in meinem Kleiderschrank ist das Kleidungsstück {string} ohne Foto")
    public void kleidungsstueckOhneFoto(String name) {
        nurDasKleidungsstueck(name);
        assertFalse(kleidungsstueck(name).getMember("hasFoto").asBoolean(), "Kleidungsstück hat noch kein Foto");
    }

    @Angenommen("in meinem Kleiderschrank ist das Kleidungsstück {string} mit der Größe {string}")
    public void kleidungsstueckMitGroesse(String name, String groesse) {
        prototyp.leereKleiderschrank();
        Map<String, String> angaben = pflichtangaben(name);
        angaben.put("Größe", groesse);
        prototyp.fuegeHinzu(angaben);
    }

    @Angenommen("in meinem Kleiderschrank sind folgende Kleidungsstücke:")
    public void folgendeKleidungsstuecke(DataTable tabelle) {
        prototyp.leereKleiderschrank();
        for (Map<String, String> zeile : tabelle.asMaps()) {
            Map<String, String> angaben = pflichtangaben(zeile.get("Name"));
            angaben.putAll(zeile);
            prototyp.fuegeHinzu(angaben);
        }
    }

    @Angenommen("ich bin Farbtyp {string}")
    public void ichBinFarbtyp(String farbtyp) {
        prototyp.waehleFarbtyp(farbtyp);
    }

    // ---------- Handlungen ----------

    @Wenn("ich ein Kleidungsstück mit folgenden Angaben hinzufüge:")
    public void kleidungsstueckHinzufuegen(DataTable tabelle) {
        prototyp.fuegeHinzu(tabelle.asMap(String.class, String.class));
    }

    @Wenn("ich ein Kleidungsstück ohne {string} hinzufügen möchte")
    public void kleidungsstueckOhneAngabe(String pflichtangabe) {
        Map<String, String> angaben = pflichtangaben("Testkleidungsstück");
        assertTrue(angaben.containsKey(pflichtangabe), "„" + pflichtangabe + "“ ist keine Pflichtangabe");
        angaben.remove(pflichtangabe);
        prototyp.fuegeHinzu(angaben);
    }

    @Wenn("ich die Größe vom Kleidungsstück {string} auf {string} ändere")
    public void groesseAendern(String name, String groesse) {
        prototyp.oeffne(name);
        prototyp.klicke("edit");
        prototyp.fuelleAus("Größe", groesse);
        prototyp.klicke("save");
    }

    @Wenn("ich das Kleidungsstück {string} entferne")
    public void entfernen(String name) {
        prototyp.oeffne(name);
        prototyp.klicke("remove");
    }

    @Wenn("ich ein Foto zum Kleidungsstück {string} hinzufüge")
    public void fotoHinzufuegen(String name) {
        prototyp.oeffne(name);
        prototyp.waehleFoto("foto.jpg");
    }

    @Wenn("ich mir meine Kleidungsstücke anzeigen lasse")
    public void kleidungsstueckeAnzeigen() {
        prototyp.zeigeKleiderschrank();
    }

    @Wenn("mir ein Vorschlag für Farben gemacht wird")
    public void farbVorschlag() {
        farbVorschlag = prototyp.passendeFarben();
    }

    // ---------- Erwartungen ----------

    @Dann("enthält mein Kleiderschrank {int} Kleidungsstück(e)")
    public void anzahlKleidungsstuecke(int anzahl) {
        assertEquals(anzahl, prototyp.kleidungsstuecke().size(), "Anzahl Kleidungsstücke im Kleiderschrank");
    }

    @Dann("das Kleidungsstück {string} hat die Art {string}")
    public void hatDieArt(String name, String art) {
        assertEquals(art, text(kleidungsstueck(name), "art"));
    }

    @Dann("das Kleidungsstück {string} hat die Größe {string}")
    public void hatDieGroesse(String name, String groesse) {
        prototyp.oeffne(name);
        assertEquals(groesse, text(prototyp.offenesKleidungsstueck(), "groesseText"),
                "Größe in der Detailansicht");
    }

    @Dann("hat das Kleidungsstück {string} die Größe {string}")
    public void hatDieGroesseUmgestellt(String name, String groesse) {
        hatDieGroesse(name, groesse);
    }

    @Dann("ich erhalte den Hinweis, dass {string} fehlt")
    public void hinweisFehlt(String pflichtangabe) {
        assertTrue(prototyp.zeigtHinweisFuer(pflichtangabe),
                "Hinweis für fehlende Angabe „" + pflichtangabe + "“ wird angezeigt");
    }

    @Dann("wird das Foto beim Kleidungsstück {string} angezeigt")
    public void fotoWirdAngezeigt(String name) {
        assertTrue(kleidungsstueck(name).getMember("hasFoto").asBoolean(), "Foto in der Liste");
        prototyp.oeffne(name);
        Value offen = prototyp.offenesKleidungsstueck();
        assertTrue(offen.getMember("hasFoto").asBoolean(), "Foto in der Detailansicht");
        assertEquals("blob:test/foto.jpg", text(offen, "foto"), "angezeigtes Foto");
    }

    @Dann("sind folgende Kleidungsstücke als passend markiert:")
    public void alsPassendMarkiert(DataTable tabelle) {
        pruefeMarkierung(tabelle, PASST);
    }

    @Dann("folgende Kleidungsstücke sind als nicht passend markiert:")
    public void alsNichtPassendMarkiert(DataTable tabelle) {
        pruefeMarkierung(tabelle, PASST_NICHT);
    }

    private void pruefeMarkierung(DataTable tabelle, String markierung) {
        for (Map<String, String> zeile : tabelle.asMaps()) {
            String name = zeile.get("Name");
            assertEquals(markierung, text(kleidungsstueck(name), "badgeText"), "Markierung bei „" + name + "“");
        }
    }

    @Dann("enthält der Vorschlag die Farbe {string}")
    public void vorschlagEnthaelt(String farbe) {
        assertTrue(farbVorschlag.contains(farbe),
                "„" + farbe + "“ fehlt im Vorschlag " + farbVorschlag);
    }

    @Dann("enthält der Vorschlag nicht die Farbe {string}")
    public void vorschlagEnthaeltNicht(String farbe) {
        assertFalse(farbVorschlag.contains(farbe),
                "„" + farbe + "“ ist im Vorschlag " + farbVorschlag);
    }

    @Dann("enthält der Vorschlag nur Farben, die zum Farbtyp {string} passen")
    public void vorschlagNurPassend(String farbtyp) {
        List<String> erlaubt = Spezifikation.passendeFarben(farbtyp);
        List<String> falsch = farbVorschlag.stream().filter(f -> !erlaubt.contains(f)).toList();
        assertTrue(falsch.isEmpty(),
                "Diese Farben passen laut spezifikation.md nicht zu „" + farbtyp + "“: " + falsch);
    }
}
