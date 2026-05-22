/**
The Card class supports the various characteristics of a card namely, type, name, health and power, which can all be
obtained with the get() methods. Furthermore, the class also allows the card to take damage. 
@author Dexter Jethro C. Enriquez
@version 2024.12
*/

public class Card{
    private final String type;
    private final String name;
    private int health;
    private final int power;
    

/**
 Constructor intializes the type, name, health, and power according to their respective values indicated in the card profile.
 @param t the type of the card
 @param n the name of the card
 @param h the health of the card
 @param p the power of the card
*/
    public Card(String t, String n, int h, int p){
        type = t;
        name = n;
        health = h;
        power = p;
    }

/**
Gets the name of the card
@return the name assigned to the card
*/
    public String getName(){
        return name;
    }
    
/**
Gets the type of the card
@return the type assigned to the card
*/
    public String getType(){
        return type;
    }

/**
Gets the health of the card
@return the remaining health of the card
*/
    public int getHealth(){
        return health;
    }

/**
Gets the power of the card
@return the amount of power the card has
*/
    public int getPower(){
        return power;
    }

/**
Deducts some amount of damage to the health of the card
@param d the damage dealt to the card (the amount to be deducted)
*/
    public void takeDamage(int d){
        health = health - d;
    }

}