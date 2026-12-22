# Javamon
#### Ein interaktiver Pokedex zur gemeinsamen Erkundung der Pokemon-Welt. Pokemon-Sichtungen können auf einer interaktiven Karte eingetragen, entdeckt und ausgewertet werden, um Lebensräume, seltene Fundorte und Verbreitungsmuster zu identifizieren.

### Projekt-Struktur
- entities - data models
- server - tcp serversocket
- client - tcp client
- ui - mainframe & 2d map panel

## Setup 

### Dependencies
- javafx
- JDK 21 (azul zulu 21)

### Start
1. Starte `PokedexServer` (listens on port `4711`).
2. Starte JavaFX client vom root Ordner:
   ```bash
   mvn clean javafx:run