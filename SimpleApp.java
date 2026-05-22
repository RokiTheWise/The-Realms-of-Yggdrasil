/**
The SimpleApp class intializes the GUI
@author Dexter Jethro C. Enriquez 
@version 2024.12
*/
public class SimpleApp {
    public static void main(String[] args){
        SimpleGUI guis = new SimpleGUI(300, 600);
        guis.setUPGUI();
        guis.setUpButtonListeners();
    }
}


    