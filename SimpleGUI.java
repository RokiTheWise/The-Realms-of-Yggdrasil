/**
The SimpleGUI class has the stats of the GUI
@author Dexter Jethro C. Enriquez
@version 2024.12
*/
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class SimpleGUI extends JFrame{
    GameMaster TROY;
    private JFrame frame;

    private int width, height;
    private JLabel title;
    private JTextArea console;
    private JLabel player1;
    private JLabel player2;
    private TextField player1Field;
    private TextField player2Field;
    private JLabel AorS;
    private JButton start;
    private JButton attack;
    private JButton swap;
    private JLabel blank;

    public SimpleGUI(int w, int h){
        
        frame = new JFrame();
        width = w;
        height = h;
        title = new JLabel("The Realms of Yggdrasil");
        console = new JTextArea();
        player1 = new JLabel("Player 1:");
        player1Field = new TextField("");
        player2 = new JLabel("Player 2:");
        player2Field = new TextField("");
        AorS  = new JLabel("Attack or Swap?");
        start = new JButton("Start Game");
        attack = new JButton("Attack");
        swap = new JButton("Swap");
        blank = new JLabel("");


    }

    public void setUPGUI(){
        Container cp = frame.getContentPane();
        cp.setLayout(new GridLayout(7, 2));
        frame.setSize(width, height);
        frame.setTitle("The Realms of Yggdrasil");
        cp.add(title);
        cp.add(blank);
        cp.add(player1);
        cp.add(player1Field);
        cp.add(player2);
        cp.add(player2Field);
        cp.add(start);
        cp.add(AorS);
        cp.add(attack);
        cp.add(swap);
        cp.add(console);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void setUpButtonListeners(){
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                Object o = ae.getSource();
                if (o == start) {
                    Player player1 = new Player(player1Field.getText());
                    Player player2 = new Player(player2Field.getText());
                    GameMaster TROY = new GameMaster(player1, player2);
                    console.setText("Welcome " + player1.getName() + " and " + player2.getName() + "!");
                    console.append(TROY.dealCard("no"));
                } else if (o == attack) {
                    
                } 
            }
            
        };
    
        start.addActionListener(buttonListener);
        attack.addActionListener(buttonListener);
    }
}




