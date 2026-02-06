package vue;

import javax.swing.*;
import java.awt.*;

/**
 * @author Fanatitra RAKOTOMAVO
 */

public class Debut_vue extends JFrame {
    private JButton button;


    /**
     * aucun parametre n'est necessaire pour la vue de la page de Debut.
     * constructeur simple qui peremt de creer la page de Debut notttament son affiaichage.
     */
    public Debut_vue() {
        setLayout(new BorderLayout());


        ImageIcon imageIcon = new ImageIcon("./img/logo.PNG");


        Image image = imageIcon.getImage();
        Image imageReformatee = image.getScaledInstance(480, 480, Image.SCALE_SMOOTH);
        imageIcon = new ImageIcon(imageReformatee);


        JLabel imageLabel = new JLabel(imageIcon);


        button = new JButton("debuter une mission");
        button.setBackground(new Color(211, 6, 17));


        JPanel panel = new JPanel(new BorderLayout());
        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(button, BorderLayout.SOUTH);


        add(panel, BorderLayout.SOUTH);

        setSize(600, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public JButton getButton() {
        return button;
    }

    public void visible() {
        this.setVisible(true);
    }
}