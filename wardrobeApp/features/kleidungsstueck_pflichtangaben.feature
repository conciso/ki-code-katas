# language: de
Funktionalität: Pflichtangaben beim Hinzufügen
  Als Person mit einem Kleiderschrank
  möchte ich auf fehlende Pflichtangaben hingewiesen werden,
  damit jedes Kleidungsstück vollständig erfasst ist.

  Szenariogrundriss: Ohne Pflichtangabe wird das Kleidungsstück nicht gespeichert
    Angenommen mein Kleiderschrank ist leer
    Wenn ich ein Kleidungsstück ohne "<Pflichtangabe>" hinzufügen möchte
    Dann enthält mein Kleiderschrank 0 Kleidungsstücke
    Und ich erhalte den Hinweis, dass "<Pflichtangabe>" fehlt

    Beispiele:
      | Pflichtangabe |
      | Name          |
      | Art           |
      | Farbe         |
      | Farbtyp       |
