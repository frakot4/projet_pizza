

package vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Box;

/**
 * @author Fanatitra RAKOTOMAVO
 */

public class Course_vue extends JFrame {
    private List<JCheckBox> checkBoxes;
    private JButton button;
    private JLabel chrono;
    private int secondsPassed = 0;

    private List<List<String>> addresses;

    private List<Integer> ListeDescommandes;

    /**
     * @param listeDeAddresses Liste avec les details des differentes commande
     * @param ListeDescommandes Liste d'indentifiant de commande
     * @param capacite int representant la capacite du sac du livreur
     *
     * constructeur simple qui peremt de creer la page de course notamment son affiaichage
     */
    public Course_vue(List<List<String>> listeDeAddresses, List<Integer> ListeDescommandes, int capacite) {
        this.addresses = listeDeAddresses;
        this.ListeDescommandes = ListeDescommandes;

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        add(Box.createVerticalGlue());
        checkBoxes = new ArrayList<>();
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 206, 101));

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        for (int i = 0; i < listeDeAddresses.size(); i++) {
            JCheckBox checkBox = new JCheckBox("commande numero °" + ListeDescommandes.get(i) + ", à livre à " + listeDeAddresses.get(i));
            checkBoxes.add(checkBox);
            add(checkBox);
            checkBox.addItemListener(new ItemListener() {
                @Override
                public void itemStateChanged(ItemEvent e) {
                    boolean allChecked = checkBoxes.stream().allMatch(JCheckBox::isSelected);
                    button.setEnabled(allChecked);
                }
            });
        }
        button = new JButton("course fini");
        button.setBackground(new Color(211, 6, 17));
        button.setEnabled(false);
        panel.add(button);


        chrono = new JLabel("Time: 00:00");
        panel.add(chrono);

        getContentPane().add(panel);
        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);


        new javax.swing.Timer(1000, e -> {
            secondsPassed++;
            chrono.setText("Time: " + formatTime(secondsPassed));
        }).start();
    }

    public Course_vue() {

    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public List<JCheckBox> getCheckBoxes() {
        return checkBoxes;
    }

    public JButton getButton() {
        return button;
    }

    public List<List<String>> getAddresses() {
        return addresses;
    }

    public List<Integer> getListeDescommandes() {
        return ListeDescommandes;
    }

    public void visible() {
        this.setVisible(true);
    }
}
