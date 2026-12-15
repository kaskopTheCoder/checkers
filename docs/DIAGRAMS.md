## Diagrams

### Class diagram: client, protocol and server

```mermaid
classDiagram
    direction LR

    class Message {
        <<record>>
        +MessageType type
        +String payload
    }
    class MessageType {
        <<enumeration>>
        JOIN
        START
        MOVE
        STATE
        ERROR
        INFO
    }
    class MessageParser {
        +parse(line) Message
    }
    class MessageSerializer {
        +serialize(message) String
    }

    class ClientApp
    class ClientController {
        +start()
    }
    class GameView {
        <<interface>>
        +showMessage(text)
        +readInput() String
    }
    class ConsoleView
    class BoardRenderer {
        +renderBoard(raw) String
    }
    class ServerConnection {
        +connect()
        +send(message)
        +receive() Message
        +close()
    }

    class ServerApp
    class GameServer {
        +start()
    }
    class ClientHandler {
        +run()
    }
    class Lobby {
        +join(player) GameSession
    }
    class GameSession {
        +addPlayer(player)
        +handleMove(player, moveText)
        +isFull() boolean
    }
    class SessionStatus {
        <<enumeration>>
        WAITING
        PLAYING
    }
    class PlayerConnection {
        <<interface>>
        +send(message)
    }
    class SocketPlayerConnection
    class BoardDrawer {
        +drawBoard(board) String
    }
    class Game {
        <<core>>
        +makeMove(color, move) MoveResult
    }

    Message --> MessageType
    MessageParser ..> Message : creates
    MessageSerializer ..> Message : reads

    ClientApp ..> ClientController : creates
    ClientController --> GameView
    ClientController --> ServerConnection
    ClientController ..> BoardRenderer
    ConsoleView ..|> GameView
    ServerConnection ..> MessageParser
    ServerConnection ..> MessageSerializer

    ServerApp ..> GameServer : creates
    GameServer --> Lobby
    GameServer ..> ClientHandler : one per client
    ClientHandler --> Lobby
    ClientHandler --> GameSession
    ClientHandler ..> PlayerConnection
    ClientHandler ..> MessageParser
    SocketPlayerConnection ..|> PlayerConnection
    SocketPlayerConnection ..> MessageSerializer
    Lobby --> GameSession : creates
    GameSession --> SessionStatus
    GameSession --> PlayerConnection : white, black
    GameSession --> Game
    GameSession ..> BoardDrawer
```

### Class diagram: core (model, rules, game engine)

```mermaid
classDiagram
    direction LR

    class Game {
        -Color currentColor
        -GameStatus status
        +makeMove(color, move) MoveResult
        +getBoard() Board
        +getCurrentColor() Color
    }
    class MoveResult {
        <<record>>
        +boolean success
        +String message
        +Position capturedAt
    }
    class GameStatus {
        <<enumeration>>
        IN_PROGRESS
        FINISHED
    }
    class Board {
        +getPiece(position) Piece
        +isEmpty(position) boolean
        +place(position, piece)
        +remove(position) Piece
        +movePiece(from, to)
        +countPieces(color) int
    }
    class BoardFactory {
        +createBoard() Board
        +createEmptyBoard() Board
    }
    class Tile {
        +isBlackTile() boolean
        +isEmpty() boolean
    }
    class Piece {
        <<record>>
        +Color color
        +PieceType pt
    }
    class PieceType {
        <<enumeration>>
        COMMON
    }
    class Color {
        <<enumeration>>
        WHITE
        BLACK
    }
    class Position {
        <<record>>
        +int column
        +int row
        +parse(text) Position
    }
    class Move {
        <<record>>
        +Position from
        +Position to
        +parse(text) Move
    }
    class RuleSet {
        <<interface>>
        +validate(board, color, move) ValidationResult
    }
    class ClassicRuleSet
    class MoveRule {
        <<interface>>
        +check(board, piece, move) Optional
    }
    class SimpleMoveRule
    class SimpleCaptureRule
    class ValidationResult {
        <<record>>
        +boolean valid
        +String reason
        +Position capturedAt
    }

    Game --> Board
    Game --> RuleSet
    Game --> GameStatus
    Game ..> MoveResult : returns
    BoardFactory ..> Board : creates
    Board "1" *-- "64" Tile
    Tile --> Piece
    Tile --> Position
    Piece --> Color
    Piece --> PieceType
    Move --> Position
    ClassicRuleSet ..|> RuleSet
    ClassicRuleSet --> MoveRule : list of rules
    SimpleMoveRule ..|> MoveRule
    SimpleCaptureRule ..|> MoveRule
    RuleSet ..> ValidationResult
    MoveRule ..> ValidationResult
```

### Sequence diagram: joining a game and making a move

```mermaid
sequenceDiagram
    actor W as Client (white)
    actor B as Client (black)
    participant H as ClientHandler
    participant L as Lobby
    participant S as GameSession
    participant G as Game

    W->>H: JOIN
    H->>L: join(connection)
    L->>S: addPlayer (new session)
    S-->>W: INFO wait for the second player

    B->>H: JOIN
    H->>L: join(connection)
    L->>S: addPlayer
    S-->>W: START WHITE
    S-->>B: START BLACK

    W->>H: MOVE A3-B4
    H->>S: handleMove(connection, "A3-B4")
    S->>G: makeMove(WHITE, Move)
    G-->>S: MoveResult
    alt move accepted
        S-->>W: MOVE A3-B4
        S-->>B: MOVE A3-B4
        S-->>W: STATE board
        S-->>B: STATE board
    else move rejected
        S-->>W: ERROR reason
    end
```

### State diagram: game session

```mermaid
stateDiagram-v2
    [*] --> WAITING : first JOIN creates a session
    WAITING --> PLAYING : second player joins, START sent to both
    PLAYING --> PLAYING : move accepted, MOVE and STATE sent to both
    PLAYING --> PLAYING : move rejected, ERROR sent to the sender
```

### State diagram: whose turn it is (inside `Game`)

```mermaid
stateDiagram-v2
    [*] --> WhiteTurn : new game, white starts
    WhiteTurn --> BlackTurn : white makes a legal move
    BlackTurn --> WhiteTurn : black makes a legal move
    WhiteTurn --> WhiteTurn : illegal move or wrong player
    BlackTurn --> BlackTurn : illegal move or wrong player
```

## Project structure

```
src/main/java/com/matkac/checkers
├── client     ClientApp, ClientController, GameView, ConsoleView, ServerConnection, view/BoardRenderer
├── protocol   Message, MessageType, MessageParser, MessageSerializer
├── server     ServerApp, GameServer, ClientHandler, Lobby, GameSession, SessionStatus,
│              PlayerConnection, SocketPlayerConnection, BoardDrawer
└── core       model (Board, Tile, Piece, Position, Move ...), rules (RuleSet, MoveRule ...), game (Game ...)
src/test/java  unit tests for protocol, server session, model, rules and game
```