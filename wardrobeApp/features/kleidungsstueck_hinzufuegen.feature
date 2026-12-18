# language: de
Funktionalität: Kleidungsstück hinzufügen
  Als Person mit einem Kleiderschrank
  möchte ich ein neues Kleidungsstück erfassen,
  damit es in meinem digitalen Kleiderschrank ist.

  Szenario: Kleidungsstück mit den Pflichtangaben hinzufügen
    Angenommen mein Kleiderschrank ist leer
    Wenn ich ein Kleidungsstück mit folgenden Angaben hinzufüge:
      | Name    | Blaue Jeansjacke |
      | Art     | Jacke            |
      | Farbe   | Marineblau       |
      | Farbtyp | Winter           |
    Dann enthält mein Kleiderschrank 1 Kleidungsstück
    Und das Kleidungsstück "Blaue Jeansjacke" hat die Art "Jacke"
