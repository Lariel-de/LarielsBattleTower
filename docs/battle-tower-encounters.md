# Battle Tower: Encounter- und Trainerkonzept (Pixelmon 1.21.1)

Dieses Dokument ist ein Balancing- und Rostervorschlag, keine Implementierung der Bossstufen. Es verändert weder das vorhandene Datapack noch Commands. Pokémon-Namen sind die englischen Speziesnamen, wie sie sich für spätere Pixelmon-Spawn- und Trainer-Commands eignen. Die Auswahl schließt Legendäre, Mysteriöse, Ultra Beasts, Paradox-Pokémon und Regigigas aus.

## 1. Wilde Boss-Pokémon

### Bewertungsmodell

Der Power Score (PS) ist ein interner Richtwert, kein Spielwert:

`PS = 0,85 × BST + Fähigkeiten-/Moveset-Modifikator + Rollen-/Meta-Modifikator`

BST bleibt der größte Einzelbeitrag. Modifikatoren berücksichtigen, ob die Fähigkeit tatsächlich nutzbar ist, STAB-Abdeckung und Typenkombination, Initiative, Bulk, Setup und den bekannten Druck im regulären Kampfsystem. Als Richtlinie: Fähigkeit etwa −30 bis +35, Moveset/Rolle etwa −20 bis +25, bekannte Kampfstärke etwa −15 bis +20. Der konkrete Boss-Satz und die Bossstufe können die endgültige Platzierung um eine Ebene verschieben. Der PS wird auf eine ganze Zahl gerundet.

Beispiele für manuelle Korrekturen:

- **Azumarill:** Huge Power und Prioritäts-/Setupoptionen geben einen deutlichen Bonus; trotz BST 420 ist es kein frühes Ebenen-Pokémon.
- **Breloom:** Technician, Spore und gefährlicher STAB rechtfertigen einen deutlichen Bonus gegenüber BST 460.
- **Slaking:** Truant ist ein außergewöhnlich großer Malus (Richtwert etwa −100); die BST 670 führt allein nicht in die Spitzengruppe.
- **Regigigas:** vollständig ausgeschlossen, nicht lediglich heruntergestuft.
- Sehr schwache oder stark situationsabhängige Fähigkeiten erhalten einen Malus. Der Bonus gilt nur, wenn Fähigkeit und brauchbares Moveset für den Boss tatsächlich vorgesehen sind.

Die folgenden Bereiche sind Sortierfenster, keine harte Zulassungsschranke; die Überlappung fängt manuelle Einordnungen auf. „Typische BST“ bezeichnet den Schwerpunkt des Pools. Für Abwechslung sollte ein Spawn-Pool mehrere Typen und offensive wie defensive Rollen enthalten.

| Ebene | Empfohlener PS | Typische BST | Wilde Encounter-Kandidaten | Einordnung und erwartete Schwierigkeit |
|---|---:|---:|---|---|
| 1 | 300–370 | 280–420 | Luvdisc, Ledian, Delcatty, Spinda, Dustox, Beautifly, Kricketune, Wormadam, Watchog, Furret, Mightyena, Bibarel, Dunsparce | Einfache, meist geradlinige Gegner. Geringe Basiswerte oder begrenzte Rollen; einzelne Status- und Coverage-Moves verhindern, dass jeder Kampf nur ein Schlagabtausch ist. **Sehr leicht.** |
| 2 | 340–420 | 350–470 | Ariados, Pachirisu, Sudowoodo, Wigglytuff, Persian, Noctowl, Jumpluff, Cherrim, Lumineon, Maractus, Stantler, Seaking, Swalot, Masquerain | Erste brauchbare Status-, Support- oder Nischenfähigkeiten, aber wenige sichere Setup-Gelegenheiten. **Leicht.** |
| 3 | 380–450 | 400–500 | Golduck, Rapidash, Fearow, Sandslash, Liepard, Swoobat, Kecleon, Grumpig, Magcargo, Simisage, Simisear, Simipour, Floatzel, Unfezant, Arbok | Höhere Entwicklung und klarere Rollen; Gegner können durch Coverage oder eine gute Fähigkeit einzelne unvorbereitete Teams bestrafen. **Leicht bis moderat.** |
| 4 | 410–490 | 430–515 | Lanturn, Torkoal, Cacturne, Whiscash, Banette, Claydol, Drifblim, Girafarig, Muk, Stunfisk, Kingler, Qwilfish, Eelektross, Armaldo | Mehr Bulk, Immunitäten und Statusdruck. Ein einzelner starker Angreifer lässt sich noch durch gute Typenwahl beantworten. **Moderat.** |
| 5 | 430–530 | 420–525 | Azumarill, Breloom, Scrafty, Hitmontop, Hitmonlee, Hitmonchan, Toxicroak, Miltank, Crawdaunt, Leafeon, Glaceon, Flareon, Vaporeon, Jolteon, Espeon, Umbreon, Sylveon | Die ersten deutlichen Fähigkeit-/Set-Boni; Azumarill und Breloom liegen absichtlich über ihrer BST-Klasse. Teams sollten nun Resistenzen und Status nicht ignorieren. **Moderat.** |
| 6 | 460–560 | 465–555 | Gyarados, Arcanine, Milotic, Flygon, Houndoom, Heracross, Donphan, Scizor, Kingdra, Togekiss, Weavile, Mamoswine, Rotom, Krookodile, Chandelure | Zuverlässige voll entwickelte Angreifer und defensive Antworten. Setup-Sweeper, Priorität und starke Typenkombinationen kommen häufiger vor. **Moderat bis anspruchsvoll.** |
| 7 | 480–580 | 480–560 | Volcarona, Cloyster, Hippowdon, Gliscor, Gardevoir, Gallade, Darmanitan, Conkeldurr, Reuniclus, Excadrill, Bisharp, Braviary, Mandibuzz, Tyrantrum, Aurorus | Bedrohliche Rollen wie Setup, Wallbreaking, Hazard-Kontrolle oder Wetter-Synergie. Die meisten Kämpfe verlangen mindestens einen Wechsel oder eine klare Antwort auf den Lead. **Anspruchsvoll.** |
| 8 | 500–600 | 490–570 | Aegislash, Gengar, Starmie, Alakazam, Serperior, Porygon-Z, Empoleon, Primarina, Incineroar, Rillaboom, Cinderace, Greninja, Hawlucha, Toxapex, Ferrothorn, Slaking | Hohe Initiative und starke Fähigkeiten treffen auf echte defensive Kerne. Serperior (Contrary) und Greninja (Protean/Battle Bond, sofern verfügbar) brauchen passende Moveset-Modifikatoren. Slaking erhält wegen Truant einen außergewöhnlich starken Malus. **Schwer.** |
| 9 | 520–620 | 510–600 | Corviknight, Dragalge, Goodra, Noivern, Duraludon, Kingambit, Gholdengo, Volcarona (Setup-Set), Aegislash (offensiv), Gyarados (Dragon Dance), Scizor (Swords Dance), Mimikyu, Golisopod, Tsareena, Palossand | Spürbarer Sprung in Set-Qualität: Setup-Sweeper, starke defensive Pivots und Wallbreaker. Goodra ist ein einzelner Pseudo-Legendary-Vorbote; die Pseudo-Legendary-Gruppe wird erst ab Ebene 10 zum Schwerpunkt. **Sehr schwer.** |
| 10 | 540–650 | 530–600 | Dragonite, Tyranitar, Salamence, Metagross, Garchomp, Hydreigon, Goodra, Kommo-o, Haxorus, Dragapult, Lucario, Gardevoir, Gyarados, Scizor, Mawile | Pseudo-Legendaries sind jetzt reguläre Pool-Kandidaten. Mega-fähige Spezies dürfen erstmals vorkommen; ein Mega-Einsatz sollte ein bewusstes Boss-Feature sein, nicht die zufällige Standardannahme. **Endgame-Einstieg.** |
| 11 | 560–680 | 550–600 | Dragonite, Tyranitar, Salamence, Metagross, Garchomp, Hydreigon, Goodra, Kommo-o, Dragapult, Volcarona, Aegislash, Gyarados, Scizor, Lucario, Altaria, Medicham | Starke Sets mit klarer Win Condition und Teamunterstützung. Pseudo-Legendaries und Mega-Optionen sind häufig, aber unterschiedliche Archetypen halten die Begegnungen variabel. **Endgame.** |
| 12 | 580–700 | 570–600 | Dragonite, Tyranitar, Salamence, Metagross, Garchomp, Hydreigon, Goodra, Kommo-o, Dragapult, Metagross (Mega-Option), Salamence (Mega-Option), Gardevoir, Lucario, Mawile, Gyarados, Absol | Die stärksten legalen Encounter: optimierte Fähigkeiten, Coverage, Setup oder defensive Utility. Mega-Formen nur dann berücksichtigen, wenn sie im konkreten Pixelmon-Setup unterstützt und explizit aktiviert werden. **Spitzenboss-Niveau.** |

**Pool-Pflege:** Seltene oder schwache Kandidaten (zum Beispiel Delcatty oder Luvdisc) sind bewusst auf frühe Ebenen beschränkt. Kandidaten, die auf mehreren Ebenen stehen, sind Varianten mit anderem Set oder klarer Bossstufe; für eine strikt duplikatfreie Zufallsauswahl nur eine Ebene pro Spezies behalten. Die Kandidatenliste ist ein kuratierter Kampfpool, keine Behauptung, dass jede existierende Spezies als Boss geeignet ist. Vor der Umsetzung sind verfügbare Pixelmon-Fähigkeiten, Formen und Movesets der installierten Version zu prüfen.

## 2. Trainer-Bosse

Jeder Trainer hat ein eigenständiges Thema. Pokémon in Klammern sind Set-/Formhinweise, keine zusätzlichen Spezies. Die Teamgröße steigt mit der Ebene; die oberen Teams simulieren gezielte Wesen, EVs, Items und Movesets. Keine der Teams enthält Legendäre, Mysteriöse, Ultra Beasts oder Paradox-Pokémon.

### Ebene 1 — Mira, „Erste Schritte“

- **Thema:** Einfache ausgewogene Grundlagen.
- **Team:** Furret (schneller Scout und einfache Coverage), Butterfree (Status/Support), Sudowoodo (langsamer physischer Angreifer).
- **Strategie:** Einfache Wechsel zwischen drei Rollen; kein Setup-Zwang und keine komplizierte Synergie.
- **Stärken:** Deckt mehrere Schadensarten ab; Butterfree kann unvorsichtige Angreifer stören.
- **Schwächen:** Niedrige Werte, vorhersehbare Rollen, keine sichere Antwort auf starke Gesteins- oder Elektro-Attacken.
- **Passende Schwierigkeit:** Zwei bis drei Pokémon und einfache Sets vermitteln den Kampfablauf, ohne frühe Teams zu überfordern.

### Ebene 2 — Taro, „Kleine Tricks“

- **Thema:** Status und einfache Utility.
- **Team:** Noctowl (Support und Spezial-Bulk), Ariados (Gift-/Käferdruck), Lanturn (defensiver Pivot und Elektro-/Wasser-Coverage), Jumpluff (schneller Status-Support).
- **Strategie:** Statusfenster schaffen und mit Lanturn oder Ariados Schaden aufbauen; Jumpluff zwingt erste Wechsel.
- **Stärken:** Status, mehrere Resistenzen und unterschiedliche Angriffstypen.
- **Schwächen:** Keine starke Setup-Win-Condition; langsame oder schwache Angriffe lassen sich ausheilen.
- **Passende Schwierigkeit:** Vier Pokémon und eine erkennbare, aber leicht zu durchschauende Grundidee.

### Ebene 3 — Kira, „Wechselspiel“

- **Thema:** Typenabdeckung und offensive Wechsel.
- **Team:** Golduck (flexibler Spezialangreifer), Rapidash (schneller physischer Druck), Sandslash (Boden-Coverage), Liepard (schneller Störer), Grumpig (spezieller Pivot).
- **Strategie:** Wechsel bestrafen und gegnerische Schwächen mit breiter Coverage treffen; kein einzelner Sweep ist nötig.
- **Stärken:** Gute offensive Typenvielfalt und mehrere brauchbare Wechseloptionen.
- **Schwächen:** Dünne defensive Synergie; starke Priorität und robuste Wasser-/Boden-Antworten begrenzen das Team.
- **Passende Schwierigkeit:** Fünf Pokémon und gezielte Coverage erfordern mehr als bloß den eigenen stärksten Angriff.

### Ebene 4 — Niko, „Nasser Einsatz“

- **Thema:** Regen-Team, noch ohne perfekte Wetterkontrolle.
- **Team:** Pelipper (Regen-Setter und Pivot), Lanturn (Elektro-Immunität/Volt-Absorption, sofern Fähigkeit verfügbar), Kingler (physischer Regen-Angreifer), Qwilfish (Hazards und physische Utility), Ludicolo (Regen-Sweeper).
- **Strategie:** Pelipper setzt Regen; Ludicolo und Kingler nutzen das Tempo-/Schadensfenster, während Qwilfish Wechsel erschwert.
- **Stärken:** Gute Wasser-Offensive und ein klarer, für Spieler lesbarer Synergieplan.
- **Schwächen:** Wetterabhängig; Elektro-Attacken und ein Wetterwechsel nehmen dem Kern Tempo.
- **Passende Schwierigkeit:** Fünf synergierende Pokémon stellen erstmals eine echte Team-Identität dar, bleiben aber durch den Wetter-Setter verwundbar.

### Ebene 5 — Sora, „Raumkontrolle“

- **Thema:** Trick Room mit langsamen Angreifern.
- **Team:** Carbink (Trick-Room-Setter und Support), Reuniclus (langsamer Spezial-Sweeper), Torkoal (langsamer Fire-Angreifer), Crawdaunt (Wallbreaker), Azumarill (Priorität und physischer Druck).
- **Strategie:** Trick Room schafft ein begrenztes Angriffsfenster; Carbink oder Reuniclus richten es ein, danach greifen langsame Pokémon zuerst an. Azumarill bleibt mit Priorität unabhängig davon gefährlich.
- **Stärken:** Sehr hoher Schaden im Trick Room; Azumarill ist durch Huge Power eine bewusste PS-Ausnahme.
- **Schwächen:** Setter früh unter Druck setzen, Schutz-/Stallzüge nutzen oder Trick Room auslaufen lassen.
- **Passende Schwierigkeit:** Klare Synergie und ein starker Einzelgegner, aber noch wenig Redundanz bei der Raumkontrolle.

### Ebene 6 — Sol, „Sonnenwende“

- **Thema:** Sonne und Feuer-/Pflanzen-Synergie.
- **Team:** Torkoal (Sonnen-Setter und physisch robuster Support), Venusaur (Chlorophyll-Sweeper), Arcanine (schneller Angreifer), Heliolisk (Sonne-Synergie und Coverage), Shiftry (physischer Sonnen-Angreifer).
- **Strategie:** Torkoal aktiviert Sonne; Venusaur nutzt Initiative, während Feuer-Angriffe verstärkt werden. Heliolisk und Shiftry verbreitern die offensive Abdeckung.
- **Stärken:** Hoher Tempo- und Schadensdruck, starke Initiative unter Sonne.
- **Schwächen:** Abhängigkeit vom Wetter, Verwundbarkeit gegen Gestein und gute Feuer-Resistenzen; Torkoal aus dem Spiel nehmen schwächt den Kern.
- **Passende Schwierigkeit:** Fünf Pokémon mit mehreren gegenseitig unterstützten Rollen belohnen gezielte Vorbereitung.

### Ebene 7 — Bram, „Sandmaschine“

- **Thema:** Sandsturm, Stahl/Boden und defensiver Kern.
- **Team:** Hippowdon (Sand-Setter und physische Wall), Excadrill (Sand-Rush-Sweeper), Gigalith (zweiter Setter und spezieller Bulk), Gastrodon (Wasser-/Elektro-Antwort), Skarmory (physische Defensive und Hazards), Krookodile (schneller Cleaner mit Moxie, sofern verfügbar).
- **Strategie:** Sand erzeugt konstante Präsenz; Excadrill nutzt Sand Rush, während Gastrodon und Skarmory gefährliche Antworten abfangen.
- **Stärken:** Gute defensive Wechsel, Hazard-Druck und ein gefährlicher Wetter-Sweeper.
- **Schwächen:** Wasser-/Pflanzen-Coverage und Wetterkontrolle; mehrere Teammitglieder teilen Schwächen gegen Kampf.
- **Passende Schwierigkeit:** Vollständiges Sechserteam mit Setter, Sweeper, defensiven Antworten und Cleaner.

### Ebene 8 — Inez, „Terrain-Taktik“

- **Thema:** Terrain-Kontrolle und offensive Synergien.
- **Team:** Pincurchin (Elektro-Terrain-Setter), Raichu (Terrain-Nutzer und schneller Angreifer), Indeedee (Psychic Terrain und Support; Form nach Verfügbarkeit), Hatterene (langsamer Spezialangreifer und Status-Abwehr), Hawlucha (Setup-Sweeper), Rillaboom (Grassy Terrain-Pivot).
- **Strategie:** Terrain verändert Priorität, Heilung und Angriffsdruck. Die gegnerische Priorität wird situativ eingeschränkt; Hawlucha oder Hatterene nutzt das geschaffene Fenster.
- **Stärken:** Mehrere mögliche Win Conditions und gute Bestrafung passiver Züge.
- **Schwächen:** Terrain-Kollisionen und -Wechsel; der Trainer muss die Reihenfolge der Setter sinnvoll wählen.
- **Passende Schwierigkeit:** Sechs Pokémon, deren Stärke aus Timing und Teamaufstellung statt nur aus BST kommt.

### Ebene 9 — Vale, „Stahlwerk“

- **Thema:** Steel-Balance mit Hazards, Pivoting und Setup.
- **Team:** Skarmory (physische Wall und Hazards), Magnezone (Stahl-Falle/ Spezialangreifer, Magnet Pull sofern verfügbar), Scizor (Priorität und Setup), Empoleon (spezieller Pivot und Wasser-Coverage), Aegislash (offensiv/defensiver Rollenwechsel), Corviknight (Pivot und Defog/Removal sofern verfügbar).
- **Strategie:** Hazards und Wechsel erzwingen, passende defensive Antworten rotieren und mit Scizor oder Aegislash ein Endgame vorbereiten.
- **Stärken:** Viele Resistenzen, mehrere defensive Wechsel und gute Priorität.
- **Schwächen:** Feuer- und Boden-Attacken; Status und wiederholter Chip-Schaden stören den Pivot-Kern.
- **Passende Schwierigkeit:** Kompetitive Rollen sind vorhanden, aber die gemeinsame Feuer-/Boden-Schwäche ist eine erkennbare Team-Lücke.

### Ebene 10 — Rhea, „Drachensturm“

- **Thema:** Pseudo-Legendaries und Hyper Offense.
- **Team:** Garchomp (Hazard-Lead oder Wallbreaker), Salamence (Intimidate-Pivot oder Setup), Dragapult (schneller Cleaner), Tyranitar (spezieller Bulk und Sand-Druck), Lucario (Setup/Extreme-Speed-Cleaner), Gyarados (Dragon Dance; Mega-Option nur falls ausdrücklich aktiviert).
- **Strategie:** Frühe Hazards oder Pivoting erzeugen Chip-Schaden; zwei bis drei Setup-/Cleaner-Optionen verhindern, dass eine einzelne Antwort das Team stoppt.
- **Stärken:** Hohe Initiative und starke Win Conditions, gute physische Durchschlagskraft.
- **Schwächen:** Eis-Coverage und robuste Feen-Antworten; bei falschem Setup-Timing verliert das Team Tempo.
- **Passende Schwierigkeit:** Erste Ebene mit regelmäßigem Pseudo-Legendary-Einsatz und Endgame-Anspruch; gezielte EVs und Items sind angemessen.

### Ebene 11 — Oren, „Unnachgiebig“

- **Thema:** Statuskontrolle und defensiver Competitive-Balance-Kern.
- **Team:** Gliscor (physischer Pivot/Status- oder Hazard-Utility), Toxapex (defensive Regeneration und Status), Ferrothorn (Hazards und Leech-Seed-Druck), Clefable (Support/Setup oder Unaware, sofern verfügbar), Gholdengo (Status-/Hazard-Kontrolle und Spezialdruck), Mega Venusaur (defensiver Win-Condition-Pivot; Mega nur bei aktivierter Mechanik).
- **Strategie:** Chip-Schaden und Status erzwingen, wichtige Antworten gesund halten und mit Gholdengo oder Mega Venusaur den Kampf schließen.
- **Stärken:** Hohe Langlebigkeit, Statusresistenz und starke Antworten auf viele offensive Archetypen.
- **Schwächen:** Feuerdruck, Taunt und gezielte Wallbreaker; die defensive Strategie kann gegen sehr schnellen Setup-Druck kippen.
- **Passende Schwierigkeit:** Endgame-Boss mit abgestimmten EVs, Items und Rollen; die Verteidigung ist stark, aber nicht universell.

### Ebene 12 — Astra, „Letzter Prüfstein“

- **Thema:** Balanced Competitive, mehrere Win Conditions.
- **Team:** Mega Metagross (schneller physischer Breaker; nur bei aktivierter Mega-Mechanik), Dragonite (Multiscale-Setup), Kingambit (später Cleaner mit Supreme Overlord, sofern verfügbar), Rotom-Wash (Pivot und Feuer-/Wasser-Antwort), Volcarona (Setup-Sweeper), Garchomp (Hazard-Druck und Wallbreaker).
- **Strategie:** Rotom-Wash und Garchomp erzeugen günstige Wechsel und Chip; Dragonite oder Volcarona erzwingt Ressourcen, Kingambit schließt ein geschwächtes Endgame. Mega Metagross hält den unmittelbaren offensiven Druck hoch.
- **Stärken:** Mehrere unabhängige Win Conditions, Pivoting, Setup und starke offensive Präsenz.
- **Schwächen:** Keine einzelne sichere Antwort auf jede Bedrohung; Status, Hazards und gezielte Priorität können Setup-Fenster verhindern. Die Teamreihenfolge und Itemverteilung müssen deshalb stimmig sein.
- **Passende Schwierigkeit:** Finalboss-Niveau. Sechs gezielt trainierte Pokémon, sinnvolle EV-/Wesen-/Item-Sets und eine klare Kampfplanung sind angemessen. Ohne Mega-Unterstützung Metagross normal einsetzen und die zusätzliche Stärke nicht stillschweigend voraussetzen.

## Command-Übergabe

Für die spätere Integration pro Encounter mindestens **Spezies, Ebene/Power-Score, Bossstufe und optionales Set-Profil** getrennt halten. Die vorhandenen Bossstufen bleiben dabei unverändert und werden erst bei der Spawn-/Trainer-Erstellung per bestehendem Command übergeben. Mega-Formen, alternative Formen und optionale Fähigkeiten müssen gegen die konkrete Pixelmon-Version geprüft und explizit konfiguriert werden; dieses Konzept setzt sie nicht automatisch voraus.
