# Battle Tower: PowerScore, Bosses und Trainer (Pixelmon 1.21.1 / 9.4.3)

Die Battle Tower hat elf Ebenen: `level00` bis `level10`. Der vollstaendige Spezieskatalog liegt in [`battle-tower-powerscores.csv`](battle-tower-powerscores.csv). Er bewertet alle 1.029 Speziesdefinitionen der installierten Pixelmon-Version und ordnet sie einer Ebene zu. Die bisher in `level09` zusammengefassten legendären und mystischen Spezies bilden jetzt `level10`.

## PowerScore und Spawn-Auswahl

Der PowerScore (PS) ist ein interner Sortierwert, kein Pixelmon-Spielwert:

`PS = BST + Faehigkeits-/Rollen-Modifikator`

BST ist die Summe der sechs Basis-Kampfwerte der Pixelmon-Basisform. Der normalerweise null betragende Modifikator bildet relevante Faehigkeiten, Setup-Rollen und starke/limitierte Movesets ab. Beispiele: Azumarill +45, Medicham +40, Shedinja/Serperior +35, Breloom +30; Slaking -90 wegen Truant, Regigigas -70 wegen Slow Start. Saemtliche angewandten Modifikatoren und Tags stehen pro Spezies in der CSV. Formen, Mega-Formen und Boss-Sets koennen gesonderte Werte rechtfertigen.

| Ebene / BossTier | PowerScore | Spezies | Extra-Level | Boss-BT |
|---|---:|---:|---:|---:|
| 00 | <=270 | 91 | 0 | 5 |
| 01 | 271-320 | 169 | 2 | 10 |
| 02 | 321-360 | 86 | 4 | 15 |
| 03 | 361-400 | 51 | 6 | 20 |
| 04 | 401-440 | 103 | 8 | 25 |
| 05 | 441-480 | 120 | 10 | 30 |
| 06 | 481-520 | 193 | 12 | 35 |
| 07 | 521-560 | 89 | 14 | 40 |
| 08 | 561-600 | 94 | 16 | 45 |
| 09 | 601-640 | 11 | 18 | 50 |
| 10 | >=641 | 22 | 20 | 55 |

Die Boss-Pokemon werden mit den entsprechenden Pixelmon-Tiers gespawnt. Ein Beispiel pro Ebene:

| Ebene | Command | Ebene | Command |
|---|---|---|---|
| 00 | `/pokespawn Caterpie boss:level00` | 06 | `/pokespawn Scizor boss:level06` |
| 01 | `/pokespawn Pikachu boss:level01` | 07 | `/pokespawn Arcanine boss:level07` |
| 02 | `/pokespawn Elekid boss:level02` | 08 | `/pokespawn Gholdengo boss:level08` |
| 03 | `/pokespawn Butterfree boss:level03` | 09 | `/pokespawn Dragonite boss:level09` |
| 04 | `/pokespawn Pelipper boss:level04` | 10 | `/pokespawn Arceus boss:level10` |
| 05 | `/pokespawn Darmanitan boss:level05` |  |  |

Ersetze den Speziesnamen durch einen Eintrag derselben Ebene in der CSV. Hoehere Bosstiers erhoehen die Belohnung und den Levelvorsprung stufenweise; die Species-Power steigt zusaetzlich mit jeder Ebene. Mega-Bosse bleiben ab Ebene 06 aktiviert.

## Trainer

Es gibt zehn Trainer-Presets je Ebene (110 insgesamt), abgelegt in `src/main/resources/data/larielsbattletower/pixelmon/npc/preset/battle_tower/level00/` bis `level10/`. Ihre zufaellig zusammengestellten Parties verwenden pro Preset eine kuratierte Liste von zehn Kandidaten derselben PowerScore-Ebene. Die Teamgroesse waechst von drei auf sechs Pokemon; die Trainer nutzen Advanced-AI und feste Teamlevel als Untergrenze. Themen und Typen duerfen sich ueberschneiden, insbesondere in den kleineren Pools der obersten Ebenen.

Beim Kampfstart skaliert das Mod die temporaeren Battle-Pokemon jedes Battle-Tower-Trainers auf das Maximum aus dem hoechsten Spieler-Pokemon und dem hoechsten Preset-Teamlevel. Kein Trainer wird dadurch unter seine feste Ebenen-Untergrenze skaliert; ist das Spielerteam hoeher, steigt das gesamte gegnerische Team auf dieses Level. Pixelmon kopiert das Trainerteam fuer den Kampf, sodass die Skalierung temporaer bleibt und das gespeicherte Preset-Team unveraendert ist. Die Pixelmon-NPC-Preset-Codec bietet kein BossTier-Feld fuer Trainer, daher wird die Skalierung ueber Pixelmons temporaere Battle-Level umgesetzt. Die Preset-Namen beginnen mit `BT Ebene NN - `; dieses Praefix dient dem Runtime-Hook als Erkennung und muss fuer weitere Battle-Tower-Trainer beibehalten werden.

| Ebene | Preset-Namen | Team bei Spawn | Level | BT bei Sieg | bossCounter bei Sieg |
|---|---|---:|---:|---:|---:|
| 00 | Mira, Lio, Nia, Theo, Mina, Finn, Yuki, Olli, Rina, Kian | 3 aus 10 | 5 | 25 | 5 |
| 01 | Taro, Maya, Luca, Emma, Ben, Zoey, Erik, Mila, Noah, Tara | 4 aus 10 | 10 | 40 | 5 |
| 02 | Kira, Alex, Jette, Leon, Hana, Jannik, Amira, Joris, Lena, Mats | 4 aus 10 | 15 | 60 | 5 |
| 03 | Niko, Elif, Paul, Juna, Emil, Freya, Tom, Aylin, Luis, Greta | 5 aus 10 | 20 | 80 | 5 |
| 04 | Sora, Enno, Maja, Viktor, Nele, Robin, Keno, Liv, Oskar, Selma | 5 aus 10 | 25 | 100 | 5 |
| 05 | Sol, Aria, Felix, Jule, Dante, Carla, Mika, Ronja, Pepe, Ivo | 5 aus 10 | 30 | 125 | 5 |
| 06 | Bram, Yara, Malte, Lasse, Miro, Tilda, Sam, Ella, Juri, Nora | 6 aus 10 | 35 | 150 | 5 |
| 07 | Inez, Axel, Miko, Rieke, David, Alva, Kalle, Pia, Timo, Lara | 6 aus 10 | 40 | 180 | 5 |
| 08 | Vale, Vera, Marco, Anne, Hannes, Ralf, Elisa, Benno, Lene, Silas | 6 aus 10 | 45 | 220 | 5 |
| 09 | Rhea, Arno, Clara, Enya, Fiete, Jo, Maren, Per, Nova, Justus | 6 aus 10 | 50 | 275 | 5 |
| 10 | Astra, Oren, Nives, Kato, Lian, Hilda, Jaro, Suri, Tarek, Vela | 6 aus 10 | 55 | 350 | 5 |

Alle Trainer-Presets addieren beim erfolgreichen `pixelmon:win_battle`-Event sowohl die oben genannte BT-Belohnung als auch `bossCounter 5` direkt dem Spieler; Niederlagen geben keine dieser Belohnungen. Die Trainer geben pro Ebene mehr BT als ein einzelner Boss derselben Ebene, weil ein Trainerkampf ein groesseres Team und Advanced-AI umfasst. Die Auszahlung steigt in jeder Ebene.

Die Begruessungen verwenden Uebersetzungsschluessel statt fest codiertem Text. Pixelmon wertet diese als translatable Components aus den Dateien `assets/larielsbattletower/lang/de_de.json` und `assets/larielsbattletower/lang/en_us.json` aus.

Beispiel-Spawn: `/npc spawn larielsbattletower:battle_tower/level00/mira` oder `/npc spawn larielsbattletower:battle_tower/level10/astra`. Der Preset-Identifier folgt fuer alle Trainer dem Schema `larielsbattletower:battle_tower/<Ebene>/<kleingeschriebener-Name>`; dadurch kann der vorhandene Random-NPC-Command die 110 Presets auswaehlen.

Die feste Trainer-Auszahlung steigt mit jeder Ebene und liegt ueber der entsprechenden Einzelboss-Belohnung, da Trainer sechs Pokemon und Advanced-AI einsetzen. BossTier-JSONs steuern weiterhin nur die einzeln gespawnten Boss-Pokemon; Trainer skalieren separat im Kampf.
