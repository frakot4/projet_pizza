package vue;

import javax.swing.*;

import java.awt.*;

/**
 * @author Fanatitra RAKOTOMAVO
 */


public class Formulaire_vue extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;

    /**
     * aucun parametre
     * constructeur simple qui peremt de creer la page de formulaire notttament son affiaichage
     */

    public Formulaire_vue() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 206, 101));


        JLabel emailLabel = new JLabel("votre email");
        JLabel passwordLabel = new JLabel("votre mot de passe:");

        emailField = new JTextField();
        emailField.setPreferredSize(new Dimension(200, 20));
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(200, 20));
        loginButton = new JButton("coonection");
        loginButton.setBackground(new Color(211, 6, 17));

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;


        constraints.gridx = 0;
        constraints.gridy = 0;
        panel.add(emailLabel, constraints);

        constraints.gridx = 0;
        constraints.gridy = 1;
        panel.add(emailField, constraints);

        constraints.gridx = 0;
        constraints.gridy = 2;
        panel.add(passwordLabel, constraints);

        constraints.gridx = 0;
        constraints.gridy = 3;
        panel.add(passwordField, constraints);

        constraints.gridx = 0;
        constraints.gridy = 4;
        constraints.gridwidth = 2;
        panel.add(loginButton, constraints);


        add(panel);


        setSize(600, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public String getEmail() {
        return emailField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public JButton getLoginButton() {
        return loginButton;
    }

    public void visible() {
        this.setVisible(true);
    }
}