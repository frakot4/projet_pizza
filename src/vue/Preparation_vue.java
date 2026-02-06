package vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Fanatitra RAKOTOMAVO
 */

public class Preparation_vue extends JFrame {
    private List<JCheckBox> checkBoxes;
    private JButton button;

    private int capacite;

    /**
     * @param listeDetaillee Liste avec les details des differentes commande
     * @param ListeDescommandes Liste d'indentifiant de commande
     * @param capacite int representant la capacite du sac du livreur
     *
     * constructeur simple qui peremt de creer la page de preparation de course notamment son affiaichage
     */

    public Preparation_vue(List<List<String>> listeDetaillee, List<Integer> ListeDescommandes, int capacite) {
        setBackground(new Color(240, 206, 101));
        this.capacite = capacite;
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        checkBoxes = new ArrayList<>();
        for (int i = 0; i < ListeDescommandes.size(); i++) {
            JCheckBox checkBox = new JCheckBox("Commande numero : " + ListeDescommandes.get(i) + ", contenu de la commande : " + listeDetaillee.get(i));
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
        button = new JButton("sac complet");
        button.setBackground(new Color(211, 6, 17));
        button.setEnabled(false);
        add(button);
        setSize(600, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }


    public List<JCheckBox> getCheckBoxes() {
        return checkBoxes;
    }

    public JButton getButton() {
        return button;
    }

    public void visible() {
        this.setVisible(true);
    }

    public int getcapacite() {
        return capacite;
    }
}

