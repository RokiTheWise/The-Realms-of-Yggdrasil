/**
The GameConsole provids the user with a console interface which reads input using a scanner.
@author Dexter Jethro C. Enriquez 
@version 2024.12

*/
import java.util.Scanner;

/**
The main method which has a scanner to read user inputs. it also provides players an option to have the cards dealt
randomly or run a custom set of cards.
*/
public class GameConsole {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Player player1 = new Player(args[0]);
        Player player2 = new Player(args[1]);
        GameMaster TROY = new GameMaster(player1, player2);

        System.out.println("Welcome " + player1.getName() + " and " + player2.getName() + "!");
        System.out.println("The game begins.\n");
        System.out.print("Would you like to import a deck? (YES/NO): ");
        String wantCustom = in.next().toUpperCase();
        if (wantCustom.equals("YES")){
            String fileFound;
            do{
            System.out.print("\nPlease enter the filename of your deck (MUST END WITH .txt): ");
            fileFound = TROY.assembleCustomDeck(in.next());
            } while (fileFound.equals("notWork"));

        }else{
            TROY.assembleDeck();
        }

        System.out.print("\n\nWould you like a randomized deck? (YES/NO): ");
        System.out.print("\n" + TROY.dealCard(in.next().toUpperCase()));

        while(TROY.hasWinner() == false){
        System.out.print("\nAttack or Swap? ");
        System.out.print(TROY.play(in.next().toUpperCase()));
        }

        System.out.println(TROY.gameReport());

    }
}