# Pocket Battle Network

Ein rundenbasiertes Multiplayer-Kampfspiel im Pixel-Art-Stil. Jeder Spieler stellt ein Team aus drei Monstern zusammen und tritt über eine Server-Verbindung gegen einen anderen Spieler an, auch auf zwei verschiedenen Rechnern. Wer zuerst kein kampffähiges Monster mehr hat, verliert.

![Kampfszene](Screenshots/background_frame1.png)

## Features

- **Team-Builder:** Wähle drei von 20 Monstern aus fünf Typ-Gruppen
- **Typen, Stärken und Schwächen:** Jedes Monster hat eigene Attacken und Typvorteile
- **Rundenbasierte Kämpfe** mit Angriffs-, Wechsel- und Verteidigungslogik
- **Online-Multiplayer:** Zwei Spieler auf getrennten Rechnern über eine Server-Verbindung
- **Sechs Maps:** Strand, Unterwasser, Eislandschaft, Vulkan, Stadt und Wald

## Screenshots

| Monsterauswahl | Map-Auswahl |
|---|---|
| ![Monsterauswahl](Screenshots/character_select_screen.png) | ![Map-Auswahl](Screenshots/map_select_screen.png) |

## Spielablauf

1. Beide Spieler verbinden sich mit dem Server.
2. Jeder wählt drei Monster für sein Team.
3. Eine der sechs Maps wird ausgewählt.
4. Abwechselnd werden Attacken gewählt und ausgeführt.
5. Das Team, dessen Monster alle kampfunfähig sind, verliert.

## Spielen

**Voraussetzung:** Java openjdk version "1.8.0_492" installiert

1. Server starten: `java -jar PocketBattleServer.jar`
2. Client starten: `java -jar PocketBattleNetwork.jar` (auf beiden Rechnern)
3. Im Client die IP-Adresse des Servers eintragen.

## Technik

- **Sprache:** Java
- **Grafik/UI:** JavaFX
- **Netzwerk:** Client-Server-Architektur Sockets
- **Tools:** Git, GitHub

## Mein Beitrag

Entstanden im Team mit zwei Partnern. Ich war verantwortlich für:
- **UI-Entwicklung:** Monster- und Map-Auswahl, Kampfoberfläche, Startmenü, Musik und Soundeffekte, Animation, Pixel-Art Grafiken erstellen
- **Teile der Spiellogik:** Verbindung von Spiellogik und UI, Schadensberechnung mit Typvorteilen

## Was ich gelernt habe

- Zusammenarbeit im Team mit Git
- Aufbau einer UI, die auf Netzwerkzustände reagiert
- Rundenbasierte Spielzustände sauber modellieren

## Team

- [Amra Licina]: UI, Spiellogik
- [Sinem Öztürk]: Spiellogik, Server
- [Robin M.]: Netzwerkverbindung
- 
