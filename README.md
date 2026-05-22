# The Realms of Yggdrasil

A two-player, turn-based card battle game written in Java. Players draw from a shared deck, attack with active cards, and race to claim 3 tokens.

## Files

| File | Purpose |
| --- | --- |
| [Card.java](Card.java) | Card with type, name, health, and power |
| [Player.java](Player.java) | Player hand (5 cards), tokens, draw/discard/swap |
| [GameMaster.java](GameMaster.java) | Turn flow, deck, damage, type matchups, win check |
| [GameConsole.java](GameConsole.java) | Console entry point (Scanner input) |
| [SimpleApp.java](SimpleApp.java) | GUI entry point |
| [SimpleGUI.java](SimpleGUI.java) | Swing GUI with turn counter, token display, and deck import |
| [newCards.txt](newCards.txt) | Sample custom deck |

## Build & Run

Compile everything from the project directory:

```
javac *.java
```

### Console version

```
java GameConsole <player1Name> <player2Name>
```

Prompts you to import a custom deck, randomize the deal, then loop on `ATTACK` / `SWAP` until someone wins.

### GUI version

```
java SimpleApp
```

## How to Play

- Each player draws 5 cards into their hand. The card at index 0 is the **active** card.
- On your turn, choose `ATTACK` (the active card hits the opponent's active card) or `SWAP` (promote your strongest benched card to active).
- When a card's health drops to 0 or below, it's discarded, the opponent draws from the deck, and the attacker earns a token.
- **First player to 3 tokens wins.**

### Card types and matchups

Types: `Dragon`, `Ghost`, `Fairy`, `Human`.

- **Resistant** (incoming damage halved):
  - Dragon resists Ghost
  - Ghost resists Fairy
  - Fairy resists Dragon
- **Weak** (incoming damage doubled):
  - Dragon weak to Fairy, Human
  - Fairy weak to Ghost, Human
  - Ghost weak to Dragon, Human
  - Human weak to anything non-Human

## Custom Decks

Each card is one line, whitespace-separated:

```
<Type> <Name> <Health> <Power>
```

**Constraints:** name must be a single word with no spaces, max 11 characters. Health must be at most 4 digits (≤ 9999).

**GUI:** click **Import Deck** before starting a game to browse for a `.txt` file. Click **Clear Deck** to revert to the built-in deck.

**Console:** answer `YES` at the import prompt and enter the filename (must end in `.txt`).

See [newCards.txt](newCards.txt) for an example.
