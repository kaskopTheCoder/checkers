# Checkers (Warcaby) – iteration 1

Client–server checkers (8x8) played in the console.
Course: *Technologie programowania – 2026, Lista 4*.
Repository: https://github.com/kaskopTheCoder/checkers/tree/mateusz

| Author | Part |
| --- | --- |
| Kacper Śliwiński | `core`: model, rules, game engine |
| Mateusz Kamieniak | `protocol`, `server`, `client` |

## Implemented

- sockets, one thread per client, two players per game (first is white, second is black),
- moves typed as `A3-B4`, validated **on the server**, sent to both players, board shown after each move,
- rules: initial setup, white starts, alternating turns, a man moves 1 tile diagonally forward, single capture (forward and backward).

Not in this iteration: mandatory capture, multi-capture, kings, end of game.

## Run

Requirements: JDK 17+ (tested on 21), Maven (built into IntelliJ).

1. Run `server/ServerApp` (port **5050**).
2. Run `client/ClientApp` twice (enable `Allow multiple instances` in the run configuration).
3. In each client type `join`, then moves like `A3-B4`. `quit` closes the client.

Tests: `mvn test`

A wrong move returns `ERROR` only to the sender, and the turn does not change.

## Protocol

One line per message: `TYPE payload`.

| Type | Direction | Payload |
| --- | --- | --- |
| `JOIN` | client → server | none |
| `START` | server → client | `WHITE` or `BLACK` |
| `MOVE` | both | e.g. `A3-B4` (sent to both after validation) |
| `STATE` | server → client | board as text, rows separated by `\|` |
| `ERROR` | server → client | reason, only to the sender |
| `INFO` | server → client | information |

## Design patterns

| Pattern | Where | Why |
| --- | --- | --- |
| Adapter | `PlayerConnection`, `SocketPlayerConnection` | session does not know about sockets, easy to test with a fake |
| Facade | `Lobby`, `GameSession`, `Game` | `ClientHandler` does not know how players are paired or how the engine works |
| State (simplified) | `SessionStatus` | moves accepted only while `PLAYING` |
| Observer (simplified) | `GameSession.handleMove` | move and board go to both players (two fixed receivers) |
| Factory | `MessageParser`, `BoardFactory` | text format and start position created in one place |
| Chain of Responsibility| `MoveRule` | each rule validates its own move type |
| Strategy | `RuleSet` | allows to change rules without doing changes in `Game` |
| MVC / MVP | `GameView`, `ClientController`, `ServerConnection` | console can be replaced by a GUI |
| Strategy | `RuleSet`, `MoveRule` | new rules can be added without changing `Game` |

## UML diagrams

Class, sequence and state diagrams: [docs/DIAGRAMS.md](docs/DIAGRAMS.md)
