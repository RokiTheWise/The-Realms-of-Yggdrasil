/**
The SimpleGUI class has the stats of the GUI
@author Dexter Jethro C. Enriquez
@version 2024.12
*/
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;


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
    private final JLabel turnCounterLabel;
    private final JLabel turnLabel;
    private final JLabel tokens1Label;
    private final JLabel tokens2Label;
    private String customDeckPath = null;
    private final JButton importDeck;
    private final JButton clearDeck;
    private final JLabel deckStatusLabel;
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
        console.setMargin(new Insets(6, 8, 6, 8));

        player1Label = new JLabel("Player 1:");
        player1Field = new JTextField(15);
        player2Label = new JLabel("Player 2:");
        player2Field = new JTextField(15);

        turnCounterLabel = new JLabel("Turn: —", SwingConstants.CENTER);
        turnCounterLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        turnLabel = new JLabel("Player: —", SwingConstants.CENTER);
        turnLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        tokens1Label = new JLabel("Player 1:  ○ ○ ○", SwingConstants.CENTER);
        tokens2Label = new JLabel("Player 2:  ○ ○ ○", SwingConstants.CENTER);

        importDeck = new JButton("Import Deck");
        clearDeck = new JButton("Clear Deck");
        clearDeck.setEnabled(false);
        deckStatusLabel = new JLabel("<html><i>Default deck — click Import to use a custom deck</i></html>", SwingConstants.CENTER);

        start = new JButton("Start Game");
        attack = new JButton("Attack");
        swap = new JButton("Swap");
        howToPlay = new JButton("How to Play");

        attack.setEnabled(false);
        swap.setEnabled(false);
    }

    public void setUPGUI() {
        frame.setSize(width, height);
        frame.setMinimumSize(new Dimension(450, 550));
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

        JPanel deckPanel = new JPanel(new GridLayout(1, 3, 8, 0));
        deckPanel.setBorder(new EmptyBorder(2, 20, 2, 20));
        deckPanel.add(importDeck);
        deckPanel.add(clearDeck);
        deckPanel.add(deckStatusLabel);

        JPanel startPanel = new JPanel();
        startPanel.setBorder(new EmptyBorder(6, 20, 6, 20));
        start.setPreferredSize(new Dimension(200, 36));
        startPanel.add(start);

        JPanel turnPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        turnPanel.setBorder(new EmptyBorder(6, 20, 2, 20));
        turnPanel.add(turnCounterLabel);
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
        controlsPanel.add(deckPanel);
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

    private void scrollToBottom() {
        console.setCaretPosition(console.getDocument().getLength());
    }

    private void setFormLocked(boolean locked) {
        player1Field.setEnabled(!locked);
        player2Field.setEnabled(!locked);
        importDeck.setEnabled(!locked);
        clearDeck.setEnabled(!locked && customDeckPath != null);
    }

    private void updateTurnLabel() {
        if (TROY == null) return;
        String name = (TROY.turnCounter % 2 != 0)
            ? TROY.player1.getName()
            : TROY.player2.getName();
        turnLabel.setText("Player: " + name);
        turnCounterLabel.setText("Turn: " + (TROY.turnCounter - 1));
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
            if (o == importDeck) {
                JFileChooser chooser = new JFileChooser(System.getProperty("user.dir"));
                chooser.setFileFilter(new FileNameExtensionFilter("Text files (*.txt)", "txt"));
                if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                    customDeckPath = chooser.getSelectedFile().getAbsolutePath();
                    deckStatusLabel.setText("<html>Custom deck: <b>" + chooser.getSelectedFile().getName() + "</b></html>");
                    clearDeck.setEnabled(true);
                }
            } else if (o == clearDeck) {
                customDeckPath = null;
                deckStatusLabel.setText("<html><i>Default deck — click Import to use a custom deck</i></html>");
                clearDeck.setEnabled(false);
            } else if (o == howToPlay) {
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
                if (customDeckPath != null) {
                    if (TROY.assembleCustomDeck(customDeckPath).equals("notWork")) {
                        console.setText("Could not load deck file. Using default deck.\n\n");
                        customDeckPath = null;
                        deckStatusLabel.setText("<html><i>Default deck — click Import to use a custom deck</i></html>");
                        TROY.assembleDeck();
                    }
                } else {
                    TROY.assembleDeck();
                }
                start.setText("Restart Game");
                start.setEnabled(false);
                attack.setEnabled(false);
                swap.setEnabled(false);
                setFormLocked(true);
                turnCounterLabel.setText("Turn: 0");
                turnLabel.setText("Player: —");
                console.setText("Welcome " + p1.getName() + " and " + p2.getName() + "!\n\nDealing cards...\n\n");

                String[] dealSteps = TROY.dealCard("no").split("\n\n");
                final int[] step = {0};
                new Timer(300, dealEvent -> {
                    if (step[0] < dealSteps.length && !dealSteps[step[0]].isBlank()) {
                        console.append(dealSteps[step[0]].trim() + "\n\n");
                        turnCounterLabel.setText("Turn: " + (step[0] + 1));
                        scrollToBottom();
                        step[0]++;
                    } else {
                        ((Timer) dealEvent.getSource()).stop();
                        start.setEnabled(true);
                        attack.setEnabled(true);
                        swap.setEnabled(true);
                        updateTurnLabel();
                        updateTokenLabels();
                        scrollToBottom();
                    }
                }).start();
            } else if (o == attack) {
                if (TROY == null) return;
                console.append("\n" + TROY.play("ATTACK"));
                if (TROY.hasWinner()) {
                    attack.setEnabled(false);
                    swap.setEnabled(false);
                    setFormLocked(false);
                    turnLabel.setText("Game Over");
                    turnCounterLabel.setText("Turn: " + (TROY.turnCounter - 1));
                    start.setText("New Game");
                    updateTokenLabels();
                    console.append(TROY.gameReport());
                } else {
                    updateTurnLabel();
                    updateTokenLabels();
                }
                scrollToBottom();
            } else if (o == swap) {
                if (TROY == null) return;
                console.append("\n" + TROY.play("SWAP"));
                if (TROY.hasWinner()) {
                    attack.setEnabled(false);
                    swap.setEnabled(false);
                    setFormLocked(false);
                    turnLabel.setText("Game Over");
                    turnCounterLabel.setText("Turn: " + (TROY.turnCounter - 1));
                    start.setText("New Game");
                    updateTokenLabels();
                    console.append(TROY.gameReport());
                } else {
                    updateTurnLabel();
                    updateTokenLabels();
                }
                scrollToBottom();
            }
        };

        importDeck.addActionListener(buttonListener);
        clearDeck.addActionListener(buttonListener);
        howToPlay.addActionListener(buttonListener);
        start.addActionListener(buttonListener);
        attack.addActionListener(buttonListener);
        swap.addActionListener(buttonListener);
    }
}
