The game developed in the project is a custom UNO. The main focus of this project was to apply knowledge of JAVA
and OOP Programming, as it is my first JAVA project. The UI was minimally done as it wasn't the main focus.

Setup and running instructions
To run the app simply open the maven panel ---> plugins. javafx/javafx:run and click the file.

Game and rules

The game consists of 108 cards with:
0 - 9, reverse, skip, draw 2 in blue, red, yellow and green

Wildcard and Draw 4

Outside of wildcards and draw 4s which can always be played, a player can only play a card if the top card matches it in value or
color. On a player's turn they are allowed to stack cards up if they have the same value. 

If a player doesn't have any cards to play they can draw one.

A player can also draw even though he has playable cards if he chooses to.

Some cards are special:
Wildcard - allows the user to choose a color and any card of that color can be played on top of the wildcard
Draw4 - also chooses color while forcing the next player to draw 4 cards (cumulative) if he doesn't have defense for it
Draw2 - cumulative draw to next person +2
Reverse - reverses the direction of game and in case of any draw it sends the effect back to previous player
Skip  - skips a player and in case of draw blocks its effects
0 - forces everybody to swap cards in the direction of the game

The objective of the game is to have 0 cards. That is UNO. The last cards has to be regular and cannot be special.
If a player unos with a special card he will have to draw one card.

In case of a normal game,  as soon as a player wins th game ends but with knockout the game ends when only one person
is left (loser)