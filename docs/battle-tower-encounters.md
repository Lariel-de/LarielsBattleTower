# Battle Tower: PowerScore, Bosse und Trainer (Pixelmon 1.21.1 / 9.4.3)

Dieses Konzept ist jetzt mit den Ressourcen im Mod verknuepft. Der vollstaendige, nach PowerScore sortierbare Katalog steht in [`battle-tower-powerscores.csv`](battle-tower-powerscores.csv). Er enthaelt die 1.029 Speziesdefinitionen aus Pixelmon 9.4.3, jeweils mit Basisform, Basiswertsumme (BST), PowerScore, Ebene und Pixelmon-Tags. Formen mit eigenen Kampfwerten sind nicht als separate Spezieszeilen aufgefuehrt.

## 1. Wilde Boss-Pokemon

### PowerScore-Modell

Der PowerScore (PS) ist eine Sortierhilfe, kein Pixelmon-Spielwert:

`PS = BST + gezielter Faehigkeits-/Rollen-Modifikator`

BST stammt aus den Basis-Kampfwerten der Pixelmon-Speziesdefinition. Der Modifikator ist normalerweise 0; dokumentierte Ausnahmen bilden gezielt starke oder einschraenkende Faehigkeiten/Rollen ab. Der Wert wird auf eine ganze Zahl gerundet. Das Modell ist absichtlich nachvollziehbar und kann bei neuen Sets manuell angepasst werden.

Wichtige Modifikatoren: Azumarill +45, Medicham +40, Diggersby/Shedinja/Serperior +35, Breloom/Aegislash +30, Mimikyu/Kingambit/Dracovish/Maushold +25; starke Competitive-/Setup-Rollen wie Gyarados, Scizor, Volcarona, Toxapex, Greninja, Dragonite, Dragapult und die Pseudo-Legendaries erhalten +15 bis +20. Slaking erhaelt wegen Truant -90, Regigigas -70, Unown -50, Luvdisc -45, Archeops -25 und Delcatty -25. Die CSV enthaelt den tatsaechlich verwendeten Modifikator je Spezies.

Alle Spezies im Pixelmon-Katalog sind bewertet, einschliesslich Legendärer, Mysteriöser, Ultra Beasts und Paradox-Pokemon. Diese sind damit nicht automatisch fuer jeden Kampf geeignet: sie landen durch ihre Werte ueberwiegend auf hohen Ebenen. Ein Boss-Set, eine Form oder ein Mega kann die Schwierigkeit weiter veraendern; solche Varianten muessen bei Bedarf separat bewertet werden.

| Ebene / Bosstier | PowerScore | Anzahl Spezies | Erwartete Schwierigkeit |
|---|---:|---:|---|
| 00 | <=270 | 91 | Sehr leicht |
| 01 | 271-320 | 169 | Leicht |
| 02 | 321-360 | 86 | Leicht |
| 03 | 361-400 | 51 | Leicht bis moderat |
| 04 | 401-440 | 103 | Moderat |
| 05 | 441-480 | 120 | Moderat |
| 06 | 481-520 | 193 | Anspruchsvoll |
| 07 | 521-560 | 89 | Anspruchsvoll |
| 08 | 561-600 | 94 | Schwer |
| 09 | 601-640 | 11 | Sehr schwer |
| 10 | 641-680 | 20 | Endgame |
| 11 | >=681 | 2 | Spitzenboss |

Die Ebenen sind bewusst `level00` bis `level11` benannt, passend zu den vorhandenen BossTier-Definitionen. Die Anzahl stammt aus der CSV und schliesst Pixelmons `MissingNo`-Definition ein; sie ist keine Spawn-Gewichtung. Hohe Ebenen haben kleinere Pools und sollen entsprechend selten bzw. gezielt eingesetzt werden.

### Spawn-Commands

Pixelmons `/pokespawn` akzeptiert den BossTier als Pokemon-Spec `boss:<tier>`. Diese Beispiel-Commands spawnen je ein Pokemon auf dem zugehoerigen Tier:

| Ebene | Command | Ebene | Command |
|---|---|---|---|
| 00 | `/pokespawn Caterpie boss:level00` | 06 | `/pokespawn Scizor boss:level06` |
| 01 | `/pokespawn Pikachu boss:level01` | 07 | `/pokespawn Arcanine boss:level07` |
| 02 | `/pokespawn Elekid boss:level02` | 08 | `/pokespawn Gholdengo boss:level08` |
| 03 | `/pokespawn Butterfree boss:level03` | 09 | `/pokespawn Dragonite boss:level09` |
| 04 | `/pokespawn Pelipper boss:level04` | 10 | `/pokespawn Mewtwo boss:level10` |
| 05 | `/pokespawn Darmanitan boss:level05` | 11 | `/pokespawn Arceus boss:level11` |

Ersetze den Speziesnamen durch einen Eintrag der gewuenschten Ebene in der CSV. `boss:level00` bis `boss:level11` entspricht den IDs in `src/main/resources/data/pixelmon/bosstiers/`. Die Ebene bestimmt den vorhandenen Pixelmon-BossTier (unter anderem Level-/Drop-Konfiguration), nicht die Speziesauswahl.

## 2. NPC-Trainer

Die 12 Pixelmon-Presets liegen je Ebene in einem eigenen Ordner unter `src/main/resources/data/larielsbattletower/pixelmon/npc/preset/battle_tower/`. Jede Party wird beim Erzeugen des NPCs mit `pixelmon:random_combination` aus der angegebenen Liste gezogen. Untere Ebenen haben mehr Auswahl als Teamplaetze; ab Ebene 08 werden sechs aus einem groesseren Pool gezogen. So sind wiederholte Begegnungen nicht identisch.

| Ebene | Trainer | Thema | Party bei Spawn |
|---|---|---|---|
| 00 | Mira | Erste Schritte und einfache Rollen | 3 aus 10 |
| 01 | Taro | Status und kleine Tricks | 3-4 aus 10 |
| 02 | Kira | Coverage und offensive Wechsel | 4 aus 10 |
| 03 | Niko | Wasser-Pokemon und Tempo | 4-5 aus 10 |
| 04 | Sora | Defensive Utility und Trick Room | 4-5 aus 10 |
| 05 | Sol | Sonne und Feuer-/Pflanzen-Druck | 4-5 aus 10 |
| 06 | Bram | Sand, Boden und Stahl | 5-6 aus 10 |
| 07 | Inez | Terrain, Setup und offensive Synergien | 5-6 aus 10 |
| 08 | Vale | Stahl-Kern und seltene starke Spezies | 6 aus 10 |
| 09 | Rhea | Pseudo-Legendaries und Hyper Offense | 6 aus 11 |
| 10 | Oren | Legendäre/Mysteriöse Endgame-Auswahl | 6 aus 16 |
| 11 | Astra | Finalpruefung mit Arceus/Eternatus im Pool | 6 aus 8 |

Die Presets sind normale Pixelmon-NPC-Preset-IDs und koennen direkt gespawnt werden:

```text
/npc spawn larielsbattletower:battle_tower/level00/mira
/npc spawn larielsbattletower:battle_tower/level01/taro
/npc spawn larielsbattletower:battle_tower/level02/kira
/npc spawn larielsbattletower:battle_tower/level03/niko
/npc spawn larielsbattletower:battle_tower/level04/sora
/npc spawn larielsbattletower:battle_tower/level05/sol
/npc spawn larielsbattletower:battle_tower/level06/bram
/npc spawn larielsbattletower:battle_tower/level07/inez
/npc spawn larielsbattletower:battle_tower/level08/vale
/npc spawn larielsbattletower:battle_tower/level09/rhea
/npc spawn larielsbattletower:battle_tower/level10/oren
/npc spawn larielsbattletower:battle_tower/level11/astra
```

Ein vorhandener Random-NPC-Command kann diese IDs als Auswahl verwenden; seine Implementierung bleibt unangetastet. Nach Einbau des Mods bzw. Neuladen der Datapacks stehen die Presets im Pixelmon-NPC-Preset-Register bereit. Die Trainer verwenden Advanced-AI, Einzelkaempfe und feste Teamlevel von 5 bis 60; Mega, Dynamax und Terakristallisierung sind nicht aktiviert.
