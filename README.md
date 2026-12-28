# Play 9

made this bc i was bored for Terra
official rules: https://officialgamerules.org/game-rules/play-nine-the-card-game-of-golf-rules/
<img width="702" height="766" alt="image" src="https://github.com/user-attachments/assets/d9ef53c3-8a73-44a9-89c4-bf1300bbc301" />
This version has tons of bugs bc I wasn't able to play test it much

A Java version of Play 9

## Run on macOS

1. Download `Play9-macOS.zip` from the Releases section.
2. Unzip the download.
3. Keep `Play9.app` and `Run-Play9.command` together.
4. Double-click `Run-Play9.command` to start the game.

The packaged app includes Java, so you don’t need to install it. If macOS blocks the launcher, right-click it, choose **Open**, then confirm.

## How to play

The goal is to finish with the lowest score. A game has nine rounds (“holes”). Each player has eight cards arranged in two rows of four. At the start of a round, players turn two cards face up.

On a turn, draw a card from the draw pile or discard pile. Use it to replace one of your cards, discarding the replaced card, or—if you drew from the draw pile—discard it and turn over one of your face-down cards. Try to make matching cards line up vertically; matching pairs cancel out when scoring.

When a player has turned over all eight cards, the other players get one final turn. Then everyone reveals any remaining face-down cards and scores the round. After nine rounds, the player with the lowest total score wins.

Follow the prompts in the program to take your turns.

## Source files

The Java source files are in `src/`:

- `driver.java` — application entry point
- `Cards.java` — card class
