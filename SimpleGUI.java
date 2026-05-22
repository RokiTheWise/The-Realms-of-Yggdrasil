/**
The SimpleGUI class has the stats of the GUI
@author Dexter Jethro C. Enriquez
@version 2024.12
*/
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;


public class SimpleGUI extends JFrame {
    GameMaster TROY;
    private final JFrame frame;

    private final int width, height;
    private final JLabel title;
    private final JTextArea console;
    private final JLabel player1Label;
    private final JLabel player2Label;
    private final JTextField player1Field;
    private final JTextField player2Field;
    private final JButton start;
    private final JButton attack;
    private final JButton swap;

    public SimpleGUI(int w, int h) {
        frame = new JFrame();
        width = w;
        height = h;

        title = new JLabel("The Realms of Yggdrasil", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));

        console = new JTextArea();
        console.setEditable(false);
        console.setLineWrap(true);
        console.setWrapStyleWord(true);
        console.setFont(new Font("Monospaced", Font.PLAIN, 13));

        player1Label = new JLabel("Player 1:");
        player1Field = new JTextField(15);
        player2Label = new JLabel("Player 2:");
        player2Field = new JTextField(15);

        start = new JButton("Start Game");
        attack = new JButton("Attack");
        swap = new JButton("Swap");
    }

    public void setUPGUI() {
        frame.setSize(width, height);
        frame.setTitle("The Realms of Yggdrasil");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel titlePanel = new JPanel();
        titlePanel.setBorder(new EmptyBorder(12, 10, 6, 10));
        titlePanel.add(title);

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        formPanel.setBorder(new EmptyBorder(6, 20, 6, 20));
        formPanel.add(player1Label);
        formPanel.add(player1Field);
        formPanel.add(player2Label);
        formPanel.add(player2Field);

        JPanel startPanel = new JPanel();
        startPanel.setBorder(new EmptyBorder(6, 20, 6, 20));
        start.setPreferredSize(new Dimension(200, 36));
        startPanel.add(start);

        JPanel actionPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        actionPanel.setBorder(new EmptyBorder(6, 20, 12, 20));
        actionPanel.add(attack);
        actionPanel.add(swap);

        JPanel controlsPanel = new JPanel();
        controlsPanel.setLayout(new BoxLayout(controlsPanel, BoxLayout.PAGE_AXIS));
        controlsPanel.add(titlePanel);
        controlsPanel.add(formPanel);
        controlsPanel.add(startPanel);
        controlsPanel.add(new JSeparator());
        controlsPanel.add(actionPanel);

        frame.getContentPane().setLayout(new BorderLayout());
        frame.getContentPane().add(controlsPanel, BorderLayout.NORTH);
        frame.getContentPane().add(new JScrollPane(console), BorderLayout.CENTER);

        frame.setVisible(true);
    }

    public void setUpButtonListeners() {
        ActionListener buttonListener = (ActionEvent ae) -> {
            Object o = ae.getSource();
            if (o == start) {
                String p1Name = player1Field.getText().trim();
                String p2Name = player2Field.getText().trim();
                if (p1Name.isEmpty()) p1Name = "Player 1";
                if (p2Name.isEmpty()) p2Name = "Player 2";
                Player p1 = new Player(p1Name);
                Player p2 = new Player(p2Name);
                TROY = new GameMaster(p1, p2);
                TROY.assembleDeck();
                attack.setEnabled(true);
                swap.setEnabled(true);
                console.setText("Welcome " + p1.getName() + " and " + p2.getName() + "!\n\n");
                console.append(TROY.dealCard("no"));
            } else if (o == attack) {
                if (TROY == null) return;
                console.append("\n" + TROY.play("ATTACK"));
                if (TROY.hasWinner()) {
                    attack.setEnabled(false);
                    swap.setEnabled(false);
                    console.append(TROY.gameReport());
                }
            } else if (o == swap) {
                if (TROY == null) return;
                console.append("\n" + TROY.play("SWAP"));
                if (TROY.hasWinner()) {
                    attack.setEnabled(false);
                    swap.setEnabled(false);
                    console.append(TROY.gameReport());
                }
            }
        };

        start.addActionListener(buttonListener);
        attack.addActionListener(buttonListener);
        swap.addActionListener(buttonListener);
    }
}
