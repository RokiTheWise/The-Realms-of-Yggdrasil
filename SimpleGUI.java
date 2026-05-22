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
    private final JLabel turnLabel;
    private final JLabel tokens1Label;
    private final JLabel tokens2Label;
    private final JButton start;
    private final JButton attack;
    private final JButton swap;
    private final JButton howToPlay;

    private static final String HOW_TO_PLAY_HTML = """
        <html><body style='font-family: SansSerif; width: 420px;'>
        <b>GOAL</b>
        <p>Be the first player to earn 3 tokens.</p>
        <b>SETUP</b>
        <p>Each player draws 5 cards. The card at index 0 is your active card.</p>
        <b>ON YOUR TURN</b>
        <table cellpadding='4'>
          <tr><td valign='top'><b>ATTACK</b></td>
              <td>Your active card hits the opponent's active card.<br>
                  Damage = your card's Power (modified by type).<br>
                  If the opponent's card hits 0 HP it is discarded,<br>
                  they draw a replacement, and you earn a token.</td></tr>
          <tr><td valign='top'><b>SWAP</b></td>
              <td>Promote your strongest benched card to active (free action).</td></tr>
        </table>
        <b>TYPE MATCHUPS</b>
        <table cellpadding='3'>
          <tr><td><i>Resistant (&frac12; damage)</i></td>
              <td>Dragon vs Ghost &nbsp;|&nbsp; Ghost vs Fairy &nbsp;|&nbsp; Fairy vs Dragon</td></tr>
          <tr><td valign='top'><i>Weak (&times;2 damage)</i></td>
              <td>Dragon &rarr; Fairy, Human<br>
                  Fairy &rarr; Ghost, Human<br>
                  Ghost &rarr; Dragon, Human<br>
                  Human &rarr; all non-Human</td></tr>
        </table>
        <b>WINNING</b>
        <p>First player to 3 tokens wins!</p>
        </body></html>""";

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

        turnLabel = new JLabel("Turn: —", SwingConstants.CENTER);
        turnLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        tokens1Label = new JLabel("Player 1:  ○ ○ ○", SwingConstants.CENTER);
        tokens2Label = new JLabel("Player 2:  ○ ○ ○", SwingConstants.CENTER);

        start = new JButton("Start Game");
        attack = new JButton("Attack");
        swap = new JButton("Swap");
        howToPlay = new JButton("How to Play");
    }

    public void setUPGUI() {
        frame.setSize(width, height);
        frame.setTitle("The Realms of Yggdrasil");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBorder(new EmptyBorder(12, 10, 6, 10));
        titlePanel.add(title, BorderLayout.CENTER);
        titlePanel.add(howToPlay, BorderLayout.EAST);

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

        JPanel turnPanel = new JPanel();
        turnPanel.setBorder(new EmptyBorder(6, 20, 2, 20));
        turnPanel.add(turnLabel);

        JPanel tokensPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        tokensPanel.setBorder(new EmptyBorder(2, 20, 4, 20));
        tokensPanel.add(tokens1Label);
        tokensPanel.add(tokens2Label);

        JPanel actionPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        actionPanel.setBorder(new EmptyBorder(4, 20, 12, 20));
        actionPanel.add(attack);
        actionPanel.add(swap);

        JPanel controlsPanel = new JPanel();
        controlsPanel.setLayout(new BoxLayout(controlsPanel, BoxLayout.PAGE_AXIS));
        controlsPanel.add(titlePanel);
        controlsPanel.add(formPanel);
        controlsPanel.add(startPanel);
        controlsPanel.add(new JSeparator());
        controlsPanel.add(turnPanel);
        controlsPanel.add(tokensPanel);
        controlsPanel.add(actionPanel);

        frame.getContentPane().setLayout(new BorderLayout());
        frame.getContentPane().add(controlsPanel, BorderLayout.NORTH);
        frame.getContentPane().add(new JScrollPane(console), BorderLayout.CENTER);

        frame.setVisible(true);
    }

    private void updateTurnLabel() {
        if (TROY == null) return;
        String name = (TROY.turnCounter % 2 != 0)
            ? TROY.player1.getName()
            : TROY.player2.getName();
        turnLabel.setText("Turn: " + name);
    }

    private String tokenDisplay(int count) {
        return (count >= 1 ? "●" : "○") + " " +
               (count >= 2 ? "●" : "○") + " " +
               (count >= 3 ? "●" : "○");
    }

    private void updateTokenLabels() {
        if (TROY == null) return;
        tokens1Label.setText(TROY.player1.getName() + "  " + tokenDisplay(TROY.player1.getTokens()));
        tokens2Label.setText(TROY.player2.getName() + "  " + tokenDisplay(TROY.player2.getTokens()));
    }

    public void setUpButtonListeners() {
        ActionListener buttonListener = (ActionEvent ae) -> {
            Object o = ae.getSource();
            if (o == howToPlay) {
                JOptionPane.showMessageDialog(frame, new JLabel(HOW_TO_PLAY_HTML),
                    "How to Play", JOptionPane.INFORMATION_MESSAGE);
            } else if (o == start) {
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
                updateTurnLabel();
                updateTokenLabels();
            } else if (o == attack) {
                if (TROY == null) return;
                console.append("\n" + TROY.play("ATTACK"));
                if (TROY.hasWinner()) {
                    attack.setEnabled(false);
                    swap.setEnabled(false);
                    turnLabel.setText("Game Over");
                    updateTokenLabels();
                    console.append(TROY.gameReport());
                } else {
                    updateTurnLabel();
                    updateTokenLabels();
                }
            } else if (o == swap) {
                if (TROY == null) return;
                console.append("\n" + TROY.play("SWAP"));
                if (TROY.hasWinner()) {
                    attack.setEnabled(false);
                    swap.setEnabled(false);
                    turnLabel.setText("Game Over");
                    updateTokenLabels();
                    console.append(TROY.gameReport());
                } else {
                    updateTurnLabel();
                    updateTokenLabels();
                }
            }
        };

        howToPlay.addActionListener(buttonListener);
        start.addActionListener(buttonListener);
        attack.addActionListener(buttonListener);
        swap.addActionListener(buttonListener);
    }
}
