# language: de
Funktionalität: Zusätzliche Angaben zu einem Kleidungsstück
  Als Person mit einem Kleiderschrank
  möchte ich zu einem Kleidungsstück weitere Angaben machen,
  damit ich es später besser wiederfinde.

  Szenario: Kleidungsstück mit zusätzlichen Angaben hinzufügen
    Angenommen mein Kleiderschrank ist leer
    Wenn ich ein Kleidungsstück mit folgenden Angaben hinzufüge:
      | Name           | Schwarzer Pullover |
      | Art            | Oberteil           |
      | Farbe          | Schwarz            |
      | Farbtyp        | Winter             |
      | Marke          | Esprit             |
      | Größe          | M                  |
      | Material       | Wolle              |
      | Jahreszeit     | Winter             |
      | Anlass         | Alltag             |
      | Lieblingsstück | ja                 |
    Dann enthält mein Kleiderschrank 1 Kleidungsstück
    Und das Kleidungsstück "Schwarzer Pullover" hat die Größe "M"
