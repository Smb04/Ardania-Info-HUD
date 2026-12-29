# Ardania Info HUD – Releases v2.0.3

Ab Version **2.0.0** werden **1.21.x** und **26.x** wieder als **zwei getrennte Release-Trains** veröffentlicht. Beide enthalten denselben Funktionsumfang, unterscheiden sich aber in Zielversion, Java-Anforderung und Build-Datei.

| Release-Train | Minecraft | Java | Loader | Datei | Release Notes |
| --- | --- | --- | --- | --- | --- |
| **1.21.x** | 1.21.8 – 1.21.11 | 21+ | Fabric ≥ 0.16.13 | `ardania-info-hud-mc1.21.x-2.0.3.jar` | [RELEASE_NOTES_MC1.21.x.md](RELEASE_NOTES_MC1.21.x.md) |
| **26.x** | 26.2 – 26.3 | 25+ | Fabric ≥ 0.19.5 | `ardania-info-hud-mc26.x-2.0.3.jar` | [RELEASE_NOTES_MC26.x.md](RELEASE_NOTES_MC26.x.md) |

---

## 🔧 Hotfix in v2.0.3

* **Fallback-Neustart-Erkennung:** BungeeCord-Verbindungsfehler beim Serverneustart (`Die Verbindung zum Server ist fehlgeschlagen: io.netty.channel.AbstractChannel$AnnotatedConnectException`, auch mehrzeilig) werden jetzt als Fallback-Signal erkannt (bleiben im Chat sichtbar).
* **Verriegelter `FALLBACK`-Zustand:** Nach einer Fallback-Meldung können veraltete globale Tablisten-Header den Zustand nicht mehr zurück auf `HAUPTSERVER` schalten, bis ein manueller Override oder echte Ardania-Befehle zurückkehren (inkl. 5 s Grace bei Weltwechseln).

## 🔧 Hotfix in v2.0.2

* **AFK-Schutz & LabyMod-Fix:** Ausgehende AFK-Befehle (inkl. Aliase, Gründe und LabyMod AutoText/Hotkeys) werden über `ConnectionMixin` direkt auf Paketebene abgefangen. Nur eindeutige Systemmeldungen für den *eigenen* Spieler ändern den lokalen AFK-Status; eine 10 s-Grace-Periode, blockierte passive Trigger und Reset bei Join/Disconnect garantieren, dass im AFK/Auto-AFK keine Befehle bis zur Bewegung gesendet werden.
* **`/jobs`-Trigger geschärft:** `isJobNotification()` verlangt echte Statusänderungen (Level-Up, `MAX`, angenommen/verlassen usw.); bei laufender Fremdabfrage wird kein Hintergrund-Sync ausgelöst; eigene manuelle Abfragen aktualisieren den Sync-Zeitstempel.
* **Fallback-Server-Schutz:** Frische Tablisten-Prüfung nach Weltwechseln, sofortige `[F]`-/Fallback-Erkennung (inkl. `Lobby`, `Wartelobby`, `Limbo`), `/ontime`-Block bei fehlenden Ardania-Befehlen und auf **5 s** erweiterte Fehler-/Berechtigungs-Stummschaltung.

## 🔧 Hotfix in v2.0.1

* **LabyClient- & Screen-Pause:** Die Sync-Queue pausiert nun bei *jedem* geöffneten Screen (inkl. LabyMods `LabyScreenRenderer`, Vanilla-Chat, Inventar/Kisten) plus **2,5 s Nachlaufzeit** nach dem Schließen bzw. Absenden einer Chat-Nachricht.
* **`J`-Taste im Chat geschützt:** `syncKey` und `toggleKey` lösen nicht mehr aus, solange ein Screen/Chat geöffnet ist.
* **Keine ungewollten `/jobs stats`-Ausgaben im Chat:** `/jobs quests` (u. a. `browse`/`top`/`info`) schaltet die Unterdrückung nicht mehr ab; Tagesquest-Meldungen (`[ArdaniaJobs] ... tägliche Aufgaben ...`) triggern keinen automatischen Job-Sync mehr; doppelte Queue-Ausführung verhindert.
* **`/ontime`-Fix nach Stillstand:** Längeres Unterdrückungsfenster (**8 s**) für den BungeeCord-/Proxy-Befehl, automatische Mit-Unterdrückung der zugehörigen `§m`-Trenn- und Leerzeilen, und aktives Chatten zählt nun als Aktivität.

---

## 📦 Downloads

Beide JARs liegen nach dem Build unter:

```text
build/distributions/mc1.21.x/ardania-info-hud-mc1.21.x-2.0.3.jar
build/distributions/mc26.x/ardania-info-hud-mc26.x-2.0.3.jar
```

## 🚀 Veröffentlichung

Beide Builds (**26.x** für `26.2–26.3` und **1.21.x** für `1.21.8–1.21.11`) wurden separat gebaut, automatisiert getestet und im Spiel auf **26.3** sowie **1.21.8** erfolgreich verifiziert.

## 🛠️ Build

```powershell
# Beide Targets bauen und testen
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-all.ps1 `
  -JavaHome "C:\Users\Sven Biller\.jdks\openjdk-25.0.2"
```

Jeder Lauf führt die 100 Unit-Tests aus (Parser 45, Detector 24, Sync 24, Layout/Config 7).
