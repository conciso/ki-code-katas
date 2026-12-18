package org.example.prototyp;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Bedient den Klick-Prototyp aus {@code prototyp/Main.dc.html} wie eine Person:
 * Knöpfe drücken, Felder ausfüllen und ablesen, was die Bildschirme anzeigen.
 * <p>
 * Die Logik des Prototyps (JavaScript) läuft dafür mit GraalJS in der JVM.
 * Geprüft wird, was die Bildschirme anzeigen und was die Knöpfe tun, nicht das Aussehen.
 */
public class Prototyp implements AutoCloseable {

    public static final Path DATEI = Path.of("prototyp/Main.dc.html");

    /** Ersatz für die Laufzeit des Design-Canvas: nur das, was die Prototyp-Logik braucht. */
    private static final String LAUFZEIT = """
            class DCLogic {
              constructor(props) { this.props = props || {}; this.state = {}; }
              setState(teil) {
                const neu = typeof teil === 'function' ? teil(this.state, this.props) : teil;
                this.state = Object.assign({}, this.state, neu);
              }
              forceUpdate() {}
            }
            function eingabe(wert) { return { target: { value: wert } }; }
            function dateiAuswahl(name) { return { target: { files: [{ name: name, type: 'image/jpeg' }] } }; }
            // Ersatz für die Browser-Funktion, die einer gewählten Datei eine Adresse gibt
            globalThis.URL = { createObjectURL: (datei) => 'blob:test/' + datei.name };
            """;

    private static final Pattern LOGIK = Pattern.compile(
            "<script type=\"text/x-dc\"[^>]*>(.*?)</script>", Pattern.DOTALL);

    /** Beschriftung im Formular → Eingabe-Aktion im Prototyp. */
    private static final Map<String, String> FELDER = Map.of(
            "Name", "onName",
            "Art", "onArt",
            "Farbe", "onFarbe",
            "Farbtyp", "onFarbtyp",
            "Größe", "onGroesse",
            "Marke", "onMarke",
            "Material", "onMaterial",
            "Jahreszeit", "onJahreszeit",
            "Anlass", "onAnlass",
            "Lieblingsstück", "onLiebling");

    /** Auswahlfelder → Liste ihrer Optionen im Prototyp. */
    private static final Map<String, String> AUSWAHL = Map.of(
            "Art", "arten",
            "Farbe", "farbOptionen",
            "Farbtyp", "typen",
            "Jahreszeit", "jahreszeiten",
            "Anlass", "anlaesse",
            "Lieblingsstück", "jaNein");

    /** Pflichtangabe → Schlüssel der Fehlermeldung im Prototyp. */
    private static final Map<String, String> FEHLER = Map.of(
            "Name", "name", "Art", "art", "Farbe", "farbe", "Farbtyp", "farbtyp");

    private final Context context;
    private final Value komponente;

    public Prototyp() {
        context = Context.newBuilder("js")
                .option("engine.WarnInterpreterOnly", "false")
                .build();
        context.eval("js", LAUFZEIT + logik() + "\n;globalThis.__prototyp = new Component({});");
        komponente = context.getBindings("js").getMember("__prototyp");
    }

    private static String logik() {
        try {
            Matcher m = LOGIK.matcher(Files.readString(DATEI));
            if (!m.find()) {
                throw new IllegalStateException("Keine Prototyp-Logik in " + DATEI + " gefunden");
            }
            return m.group(1);
        } catch (IOException e) {
            throw new UncheckedIOException("Prototyp nicht lesbar: " + DATEI, e);
        }
    }

    // ---------- Grundbausteine ----------

    /** Was der Prototyp gerade anzeigt (die Werte, aus denen die Bildschirme gebaut werden). */
    public Value anzeige() {
        return komponente.invokeMember("renderVals");
    }

    public void klicke(String aktion) {
        Value handler = anzeige().getMember(aktion);
        if (handler == null || !handler.canExecute()) {
            throw new AssertionError("Im Prototyp gibt es keine Aktion „" + aktion + "“");
        }
        handler.executeVoid();
    }

    public List<Value> liste(String name) {
        Value werte = anzeige().getMember(name);
        List<Value> ergebnis = new ArrayList<>();
        for (long i = 0; i < werte.getArraySize(); i++) {
            ergebnis.add(werte.getArrayElement(i));
        }
        return ergebnis;
    }

    private void klickeEintrag(String listenName, String name, String aktion) {
        Value eintrag = liste(listenName).stream()
                .filter(v -> name.equals(text(v, "name")))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "„" + name + "“ wird im Prototyp nicht angezeigt (" + listenName + ")"));
        eintrag.getMember(aktion).executeVoid();
    }

    public static String text(Value v, String feld) {
        Value wert = v.getMember(feld);
        return wert == null || wert.isNull() ? null : wert.asString();
    }

    // ---------- Bedienung wie eine Person ----------

    public void waehleFarbtyp(String typ) {
        klickeEintrag("typen", typ, "pick");
        klicke("start");
    }

    public void zeigeAlleArten() {
        klickeEintrag("filters", "Alle", "pick");
    }

    public void zeigeKleiderschrank() {
        klicke("goSchrank");
        zeigeAlleArten();
    }

    public void leereKleiderschrank() {
        zeigeAlleArten();
        while (!liste("visible").isEmpty()) {
            liste("visible").get(0).getMember("open").executeVoid();
            klicke("remove");
        }
    }

    public void fuegeHinzu(Map<String, String> angaben) {
        klicke("newItem");
        angaben.forEach(this::fuelleAus);
        klicke("save");
    }

    public void fuelleAus(String feld, String wert) {
        String aktion = FELDER.get(feld);
        if (aktion == null) {
            throw new AssertionError("Das Formular im Prototyp hat kein Feld „" + feld + "“");
        }
        String optionen = AUSWAHL.get(feld);
        if (optionen != null && liste(optionen).stream().noneMatch(o -> wert.equals(text(o, "name")))) {
            throw new AssertionError("Im Feld „" + feld + "“ kann man „" + wert + "“ nicht auswählen");
        }
        Value ereignis = context.getBindings("js").getMember("eingabe").execute(wert);
        anzeige().getMember(aktion).executeVoid(ereignis);
    }

    /** Wählt in der Detailansicht über „Foto hinzufügen“ eine Bilddatei aus. */
    public void waehleFoto(String dateiname) {
        Value ereignis = context.getBindings("js").getMember("dateiAuswahl").execute(dateiname);
        Value handler = anzeige().getMember("onFoto");
        if (handler == null || !handler.canExecute()) {
            throw new AssertionError("Im Prototyp kann man kein Foto auswählen");
        }
        handler.executeVoid(ereignis);
    }

    public void oeffne(String name) {
        zeigeAlleArten();
        klickeEintrag("visible", name, "open");
    }

    public List<Value> kleidungsstuecke() {
        zeigeAlleArten();
        return liste("visible");
    }

    /** Das Kleidungsstück, das gerade in der Detailansicht offen ist. */
    public Value offenesKleidungsstueck() {
        return anzeige().getMember("sel");
    }

    public boolean zeigtHinweisFuer(String pflichtangabe) {
        Value fehler = anzeige().getMember("err").getMember(FEHLER.get(pflichtangabe));
        return fehler != null && !fehler.isNull() && fehler.asBoolean();
    }

    public List<String> passendeFarben() {
        klicke("goFarben");
        return liste("passend").stream().map(v -> text(v, "name")).toList();
    }

    @Override
    public void close() {
        context.close();
    }
}
