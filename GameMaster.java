/**
The GameMaster class manages the flow and organization of the game. It supports features such as dealing cards,
playing the game,checking the resistances and weaknesses of a card, and dealing damage. Moreover, it also allows
printing the game summary, and 
@author Dexter Jethro C. Enriquez 
@version 2024.12
*/

import java.io.*;
import java.util.*;


public class GameMaster {
    int turnCounter;
    ArrayList<Card> deck = new ArrayList<>();
    Player player1;
    Player player2;
    Player activePlayer;
    Player defendingPlayer;

/**
Constructor initializes the players, as well as the turncounter
@param a the instance of a player that will be player 1
@param b the instance of a player that will be player 2
*/
    public GameMaster(Player a, Player b){
        player1 = a;
        player2 = b;
        turnCounter = 1;
    }

/**
manages the entire game and prints out a messsage of what the previous action did including but not limited to 
discarding, attacking, drawing cards, and ending the game
@param action the action to be done on a round
@return all the events that has happened during a round
*/
    public String play(String action){
        String attackReport = "";
        String discardReport = "";
        String deckReport = "";
        String tokenReport = "";
        String winReport = "";
        int firstNull = 0;
        if (turnCounter % 2 == 0){
            activePlayer = player2;
            defendingPlayer = player1;
        }else{
            activePlayer = player1;
            defendingPlayer = player2;
        }

        if (action.equals("SWAP")){
            String pastActiveCard = activePlayer.getActiveCard().getName();
            turnCounter++; 
            return "   " + activePlayer.getName() + " swaps out " + pastActiveCard + "...\n   " 
            + activePlayer.swap();
        }else if (action.equals(("ATTACK"))){
            attackReport = "   " + activePlayer.getName()  + " attacks with " + activePlayer.getActiveCard().getName() + 
            ".\n" + dealDamage(activePlayer.getActiveCard(), defendingPlayer.getActiveCard());
            if (defendingPlayer.getActiveCard().getHealth() <= 0){
                discardReport = "   " + defendingPlayer.getName() + " discards " + defendingPlayer.getActiveCard().getName() + ".\n";
                defendingPlayer.discard();
                if (deck.size() > 0){
                    for (int i=1 ; i<5; i++){
                        if (defendingPlayer.cardInHand[i] == null){
                            firstNull = i;
                            break;
                        }
                    }
                    if (deck.size() == 1){
                        defendingPlayer.cardInHand[firstNull] = deck.get(0);
                        deck.remove(0);
                    }else if (deck.get(0).getHealth() * deck.get(0).getPower() 
                    > deck.get( 1).getHealth() * deck.get( 1).getPower()){
                        defendingPlayer.cardInHand[firstNull] = deck.get(0);
                        deck.remove(0);
                        deck.add(deck.get(0));
                        deck.remove(0);

                    }else{
                        defendingPlayer.cardInHand[firstNull] = deck.get(1);
                        deck.add(deck.get(0));
                        deck.remove(0);
                        deck.remove(0);
                    }
                    deckReport = "   " + defendingPlayer.getName() + " draws " + defendingPlayer.cardInHand[firstNull].getName() + ".\n";
                }else{
                    deckReport = "   " + "The deck is empty.\n";
                }
                activePlayer.claimToken();
                tokenReport = "   " + activePlayer.getName() + " gets a token!\n";
                if (hasWinner() == true){
                    winReport = activePlayer.getName() + " wins!!!\n";
                }
            }

            turnCounter++;
            return attackReport + discardReport + deckReport + tokenReport + winReport;



        }else{ 
            return "Please repeat your input.";
        }
    }


/**
Checks if the defending card is resistant to the attacking card
@param type1 card type of the card being attacked (target-card)
@param type2 card type of the card attacking (card-in-play)
@return true or false depending if it is resistant or not
*/
    public Boolean checkResistance(String type1, String type2){
        if (type1.equalsIgnoreCase("Dragon") && type2.equalsIgnoreCase("Ghost")){
            return true;
        } else if (type1.equalsIgnoreCase("Ghost") && type2.equalsIgnoreCase("Fairy")){
            return true;
        }else if (type1.equalsIgnoreCase("Fairy") && type2.equalsIgnoreCase("Dragon")){
            return true;
        } else{
            return false;
        }
        
    }

/**
Checks if the defending card is weak against the attacking card
@param type1 card type of the card being attacked (target-card)
@param type2 card type of the card attacking (card-in-play)
@return true or false depending if it is weak or not
*/
    public Boolean checkWeakness(String type1, String type2){
        if ((type1.equalsIgnoreCase("Dragon") && type2.equalsIgnoreCase("Fairy")) || (type1.equalsIgnoreCase("Dragon") && type2.equalsIgnoreCase("Human"))){
            return true;
        } else if ((type1.equalsIgnoreCase("Fairy") && type2.equalsIgnoreCase("Ghost")) || (type1.equalsIgnoreCase("Fairy") && type2.equalsIgnoreCase("Human"))){
            return true;
        }else if ((type1.equalsIgnoreCase("Ghost") && type2.equalsIgnoreCase("Dragon")) || (type1.equalsIgnoreCase("Ghost") && type2.equalsIgnoreCase("Human"))){
            return true;
        }else if(type1.equalsIgnoreCase("Human") && !"Human".equals(type2)){
            return true;
        }else{
            return false;
        }
    }
 
/**
deals/distributes cards in the beginning of the game
@param random the state whether the players want the first 10 cards dealt to be random or not
@return messages showing the cards that are being dealt
the use of random should also be credited from Stack Overflow. Math.random() explanation. 
Retrieved from https://stackoverflow.com/questions/7961788/math-random-explanation
*/
    public String dealCard(String random){
        String returnReport = "";
        int cardToGetIndex = 0; 
        if (deck.size() > 10){
        while (turnCounter <= 10){
            if (random.equalsIgnoreCase("YES")){
                cardToGetIndex = (int) (Math.random() * deck.size());
            }
            if (turnCounter % 2 != 0){
                if (player1.handIsFull() == false){
                player1.drawCard(deck.get(cardToGetIndex));
                turnCounter++;
                returnReport = returnReport + player1.getName() + " draws " + deck.get(cardToGetIndex).getName() + "\n\n";
                deck.remove(cardToGetIndex);
                }else{
                    returnReport = returnReport + player1.getName() + "'s hand is full...\n\n";
                }
            }else{
                if (player2.handIsFull() == false){
                    player2.drawCard(deck.get(cardToGetIndex));
                    turnCounter++;
                    returnReport = returnReport + player2.getName() + " draws " + deck.get(cardToGetIndex).getName() + "\n\n";
                    deck.remove(cardToGetIndex);
                    }else{
                        returnReport = returnReport + player2.getName() + "'s hand is full...\n\n";
                    }
            }
            
        }
    }else{
        int iniDeckSize = deck.size();
            while (turnCounter <= iniDeckSize && turnCounter <= 10){
            if (random.equalsIgnoreCase("YES")){
                cardToGetIndex = (int) (Math.random() * deck.size());
            }
            if (turnCounter % 2 != 0){
                if (player1.handIsFull() == false){
                player1.drawCard(deck.get(cardToGetIndex));
                turnCounter++;
                returnReport = returnReport + player1.getName() + " draws " + deck.get(cardToGetIndex).getName() + "\n\n";
                deck.remove(cardToGetIndex);
                }else{
                    returnReport = returnReport + player1.getName() + "'s hand is full...\n\n";
                }
            }else{
                if (player2.handIsFull() == false){
                    player2.drawCard(deck.get(cardToGetIndex));
                    turnCounter++;
                    returnReport = returnReport + player2.getName() + " draws " + deck.get(cardToGetIndex).getName() + "\n\n";
                    deck.remove(cardToGetIndex);
                    }else{
                        returnReport = returnReport + player2.getName() + "'s hand is full...\n\n";
                    }
            }
            
        }

    }
        return returnReport;
    }

/**
deals a certain amount of damage to the target card, factoring weaknesses and resistance
@param inplay the active card attacking card
@param target the target card or defending card
@return message that shows the amount of damage dealt to card and the remaining card left
*/
    public String dealDamage(Card inPlay, Card target){
        String rWReport = "";
        int activePower = inPlay.getPower();
        Boolean isResistant = checkResistance(target.getType(), inPlay.getType());
        Boolean isWeak = checkWeakness(target.getType(), inPlay.getType());
        if (isResistant == true){
            rWReport  = "      " + target.getType() + " is resistant to " + inPlay.getType() +".\n";
            activePower = activePower / 2;
            
        } else if (isWeak == true){
            rWReport  = "      " + target.getType() + " is weak to " + inPlay.getType() +".\n";
            activePower = activePower * 2;      
        }

        target.takeDamage(activePower);
        return rWReport 
        + "   " + inPlay.getName() + " deals " + activePower + " damage on " + target.getName()
        + ".\n   " + target.getName() + " has " + target.getHealth() + " health left.\n";
        
    }

/**
determines if there is already a winner (player with 3 tokens)
@return true or false depending on whether a player has already reached 3 tokens
*/
    public boolean hasWinner(){
        if (player1.getTokens() == 3 || player2.getTokens() == 3){
            return true;
        }else{
            return false;
        }
    }

/**
gets the summary of the game showing the number of turns and the hand of both players
@return the number of turns and the status report of both players
*/
    public String gameReport(){
        return 
        "\n\n---=== GAME SUMMARY ===---\n This game lasted " + (turnCounter - 1) +" turns.\n" 
        + player1.statusReport() 
        + "\n\n" + player2.statusReport() + "\n";
    }

/**
adds cards to the deck of cards
*/
    public void assembleDeck()
    {
        deck.add( new Card( "Dragon", "Aquira", 174, 26 ) );
        deck.add( new Card( "Ghost", "Brawn", 130, 48 ) );
        deck.add( new Card( "Fairy", "Cerulea", 162, 29 ) );
        deck.add( new Card( "Dragon", "Demi", 147, 28 ) );
        deck.add( new Card( "Ghost", "Elba", 155, 37 ) );
        deck.add( new Card( "Fairy", "Fye", 159, 42 ) );
        deck.add( new Card( "Dragon", "Glyede", 129, 26 ) );
        deck.add( new Card( "Ghost", "Hydran", 163, 35 ) );
        deck.add( new Card( "Fairy", "Ivy", 146, 45 ) );
        deck.add( new Card( "Dragon", "Jet", 170, 24 ) );
        deck.add( new Card( "Ghost", "Kineti", 139, 21 ) );
        deck.add( new Card( "Fairy", "Levi", 160, 43 ) );
        deck.add( new Card( "Dragon", "Meadow", 134, 29 ) );
        deck.add( new Card( "Ghost", "Naidem", 165, 26 ) );
        deck.add( new Card( "Fairy", "Omi", 145, 21 ) );
        deck.add( new Card( "Dragon", "Puddles", 170, 34 ) );
        deck.add( new Card( "Ghost", "Quarrel", 151, 29 ) );
        deck.add( new Card( "Fairy", "Raven", 168, 32 ) ); 
        deck.add( new Card( "Dragon", "Surge", 128, 27 ) );
        deck.add( new Card( "Ghost", "Takiru", 140, 26 ) );
        deck.add( new Card( "Fairy", "Ustelia", 163, 47 ) );
        deck.add( new Card( "Dragon", "Verwyn", 145, 25 ) );
        deck.add( new Card( "Ghost", "Wyverin", 158, 32 ) );
        deck.add( new Card( "Fairy", "Xios", 155, 27 ) );
        deck.add( new Card( "Dragon", "Yora", 159, 44 ) );
        deck.add( new Card( "Ghost", "Zulu", 125, 46 ) );
        deck.add(new Card("Human", "Pig God",300, 10 ));
        deck.add(new Card("Human", "Child Emperor",120, 45 ));
        deck.add(new Card("Human", "Caped Baldy",500, 50 ));
        
    }
/**
adds a custom deck of cards from a file inputted by the user/s. also prints a statement if the file is unable
to be found.
@return the status if it works or not, which will be read in the console
*/
    public String assembleCustomDeck(String custom) {
        boolean fileFound;
        FileReader reader = null;
            fileFound = true;
            try{
                reader = new FileReader(custom);
                Scanner inp = new Scanner( reader );
                do{
                    deck.add(new Card(inp.next(), inp.next(), inp.nextInt(), inp.nextInt()));
                }while(inp.hasNext() || inp.hasNextInt());
                return "Works";
            }catch(FileNotFoundException f){
                fileFound = false;
                System.out.println("File is not found. please try again.");
                return "notWork";
    }
}
}