package vue;

import javax.swing.*;
import java.awt.*;

/**
 * @author Fanatitra RAKOTOMAVO
 */

public class Fin_Vue extends JFrame {
    public JButton boutonPournouveellecourse;
    public JButton BoutonDeconnection;

    /**
     * aucun parametre
     * constructeur simple qui peremt de creer la page de fin de course notttament son affiaichage
     */

    public Fin_Vue() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 206, 101));


        boutonPournouveellecourse = new JButton("commencer une nouvelle course");
        BoutonDeconnection = new JButton("deconnexion");

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;


        constraints.gridx = 0;
        constraints.gridy = 0;
        panel.add(boutonPournouveellecourse, constraints);

        constraints.gridx = 0;
        constraints.gridy = 1;
        panel.add(BoutonDeconnection, constraints);


        add(panel);


        setSize(600, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void visible() {
        this.setVisible(true);
    }
}