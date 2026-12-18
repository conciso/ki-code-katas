# language: de
Funktionalität: Farbvorschläge passend zum Farbtyp
  Als Person mit einem bestimmten Farbtyp
  möchte ich nur Farben vorgeschlagen bekommen, die zu meinem Farbtyp passen,
  damit ich Kleidung wähle, die mir steht.

  Szenario: Farbtyp Winter bekommt nur passende Farben vorgeschlagen
    Angenommen ich bin Farbtyp "Winter"
    Wenn mir ein Vorschlag für Farben gemacht wird
    Dann enthält der Vorschlag nur Farben, die zum Farbtyp "Winter" passen

  Szenariogrundriss: Passende Farben sind im Vorschlag enthalten
    Angenommen ich bin Farbtyp "Winter"
    Wenn mir ein Vorschlag für Farben gemacht wird
    Dann enthält der Vorschlag die Farbe "<Farbe>"

    Beispiele:
      | Farbe       |
      | Schwarz     |
      | Reinweiß    |
      | Marineblau  |
      | Königsblau  |
      | Smaragdgrün |
      | Rubinrot    |
      | Eisblau     |

  Szenariogrundriss: Unpassende Farben sind nicht im Vorschlag enthalten
    Angenommen ich bin Farbtyp "Winter"
    Wenn mir ein Vorschlag für Farben gemacht wird
    Dann enthält der Vorschlag nicht die Farbe "<Farbe>"

    Beispiele:
      | Farbe     |
      | Beige     |
      | Camel     |
      | Orange    |
      | Senfgelb  |
      | Olivgrün  |
