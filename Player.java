/**
The Player class is a class that shows the features of an instance of a player that has cards in its hand. 
It supports claiming of a token, discardinga card, drawing a card,showing the state of the hand, printing 
the status of the player, and swapping cards. Furthermore, the class also allows getting the active card, 
name, and amount of tokens.
@author Dexter Jethro C. Enriquez 
@version 2024.12
*/


public class Player {
    private String playerName;
    private int tokenCount;
    public Card[] cardInHand;
    private int i;
    private boolean isFull;
    
/**
 Constructor intializes the name of the player, the initial token card, the array of cards, and the state of fullness of the hand
 @param n the name of the player
*/
    public Player(String n){
        playerName = n;
        tokenCount = 0;
        cardInHand = new Card[5];
        isFull = false;
    }
/**
Draws a card from the deck as long as there is space in the hand
@param c the card to be drawn
*/
    public void drawCard(Card c){
        i = 0;
        while (i < 5){
            if (cardInHand[i] == null){
                cardInHand[i] = c;
                break;
            }else{
                i++; 
            }
        if (cardInHand[4] != null){
            isFull = true;
        }
        }
    }

/**
Removes the eliminated active card and shifts all cards up, leaving null in the last cell
It may also make the active card null, in the case that there is no card to promote
*/
    public void discard(){
        if (cardInHand[1] != null){
            cardInHand[0] = cardInHand[1];
            cardInHand[1] = cardInHand[2];
            cardInHand[2] = cardInHand[3];
            cardInHand[3] = cardInHand[4];
            cardInHand[4] = null;
        }else{
        cardInHand[0] = null;
        }
        isFull = false;
    }
/**
Gets the index of the "strongest" card
@return the index of the card with the highest determining product (power multiplied with health)
*/
    private int findCard(){
        
        int highestDProduct = -1;
        int dProduct = 0;
        i = 1;
        int count;

        while (i<5){
            if (cardInHand[i] != null){
                highestDProduct = i;
                dProduct = cardInHand[i].getPower()*cardInHand[i].getHealth();
                break;
            }else{
                i++;
            }
        }
        if (highestDProduct == -1){
            return highestDProduct;
        }else{
            for (count = 1; count <= 4; count++ ){
                if (dProduct < cardInHand[count].getPower()*cardInHand[count].getHealth()){
                    dProduct = cardInHand[count].getPower()*cardInHand[count].getHealth();
                    highestDProduct = count;
                }
            }
            return  highestDProduct;
        }
    }

/**
Swaps the active card with the card in the hand with the highest determining product
@return the report showing the name of the new active card and its health
*/
    public String swap(){
        if (findCard() == -1){
            return playerName + " has no other card to swap with. Turn forfeited";
        }else{
            Card temp = cardInHand[0];
            cardInHand[0] = cardInHand[findCard()];
            cardInHand[findCard()] = temp;
            return cardInHand[0].getName() + " is now active with " + cardInHand[0].getHealth() + " health.\n";
        }
    }
/**
Adds a token to the tokencount of the player
*/
    public void claimToken(){
        tokenCount++;
    }

/**
Gets the current active card of the player
@return the active card that is the one in index 0
*/
    public Card getActiveCard(){
        return cardInHand[0];
    }

/**
Gets the name of the player
@return the name assigned to the player
*/
    public String getName(){
        return playerName;
    }

/**
Gets the token count of the player
@return the amount of token the player has
*/
    public int getTokens(){
        return tokenCount;
    }

/**
Gets the state of the player's hand if it has 5 cards or not
@return a true or false statement if the player's hand is full or not
*/
    public boolean handIsFull(){
        return isFull;
    }

/**
gets the name of the cards of a player and their respective health points
@return the status report hat displays the name and health of the cards in a player's hand
 */
    public String statusReport(){
        String spacename = "           ";
        String spacenumber = "   ";
        int handScan;
        Card substi = new Card("Dragon", "---", 0, 0);
        for (handScan = 0; handScan < 5; handScan++){
            if (cardInHand[handScan] == null){
                cardInHand[handScan] = substi;
            }
        }
            
        
        return playerName + 
         "\n" + spacename.substring(0, 11 - cardInHand[0].getName().length()) + cardInHand[0].getName()+ " :" + spacenumber.substring(0, 4 - Integer.toString(cardInHand[0].getHealth()).length()) + cardInHand[0].getHealth()
        +"\n" + spacename.substring(0, 11 - cardInHand[1].getName().length()) + cardInHand[1].getName()+ " :" + spacenumber.substring(0, 4 - Integer.toString(cardInHand[1].getHealth()).length()) + cardInHand[1].getHealth()
        +"\n" + spacename.substring(0, 11 - cardInHand[2].getName().length()) + cardInHand[2].getName()+ " :" + spacenumber.substring(0, 4 - Integer.toString(cardInHand[2].getHealth()).length()) + cardInHand[2].getHealth()
        +"\n" + spacename.substring(0, 11 - cardInHand[3].getName().length()) + cardInHand[3].getName()+ " :" + spacenumber.substring(0, 4 - Integer.toString(cardInHand[3].getHealth()).length()) + cardInHand[3].getHealth()
        +"\n" + spacename.substring(0, 11 - cardInHand[4].getName().length()) + cardInHand[4].getName()+ " :" + spacenumber.substring(0, 4 - Integer.toString(cardInHand[4].getHealth()).length()) + cardInHand[4].getHealth();
    
    }

}

