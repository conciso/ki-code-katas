# language: de
Funktionalität: Kleidungsstücke nach Farbtyp anzeigen
  Als Person mit einem bestimmten Farbtyp
  möchte ich sehen, welche meiner Kleidungsstücke zu meinem Farbtyp passen,
  damit ich schnell passende Kleidung finde.

  Grundlage:
    Angenommen in meinem Kleiderschrank sind folgende Kleidungsstücke:
      | Name               | Farbe       | Farbtyp  |
      | Schwarzer Pullover | Schwarz     | Winter   |
      | Grünes Kleid       | Smaragdgrün | Winter   |
      | Beige Hose         | Beige       | Herbst   |
      | Orange Bluse       | Orange      | Frühling |

  Szenario: Farbtyp Winter sieht passende Kleidungsstücke
    Angenommen ich bin Farbtyp "Winter"
    Wenn ich mir meine Kleidungsstücke anzeigen lasse
    Dann sind folgende Kleidungsstücke als passend markiert:
      | Name               |
      | Schwarzer Pullover |
      | Grünes Kleid       |
    Und folgende Kleidungsstücke sind als nicht passend markiert:
      | Name         |
      | Beige Hose   |
      | Orange Bluse |
