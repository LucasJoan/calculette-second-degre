
package com.tp.calculette.ui;

import com.tp.calculette.logic.QuadraticSolver;

import javax.swing.*;
import java.awt.*;

public class CalculatorFrame extends JFrame {

    private final JTextField champA = new JTextField();
    private final JTextField champB = new JTextField();
    private final JTextField champC = new JTextField();

    private final JTextArea zoneResultat = new JTextArea(6, 25);

    public CalculatorFrame() {

        setTitle("Calculette du second degré");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Conteneur principal
        JPanel principal = new JPanel(new BorderLayout(10, 15));

        principal.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Titre
        JLabel titre = new JLabel(
                "Résolution d'une équation du second degré",
                SwingConstants.CENTER
        );

        titre.setFont(new Font("Arial", Font.BOLD, 18));

        // Formulaire
        JPanel formulaire = new JPanel(new GridLayout(3, 2, 10, 10));

        formulaire.add(new JLabel("Coefficient a :"));
        formulaire.add(champA);

        formulaire.add(new JLabel("Coefficient b :"));
        formulaire.add(champB);

        formulaire.add(new JLabel("Coefficient c :"));
        formulaire.add(champC);

        // Bouton
        JButton boutonCalculer = new JButton("Résoudre");

        // Zone de résultat
        zoneResultat.setEditable(false);
        zoneResultat.setLineWrap(true);
        zoneResultat.setWrapStyleWord(true);
        zoneResultat.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(zoneResultat);

        // Action du bouton
        boutonCalculer.addActionListener(event -> calculer());

        // Partie inférieure
        JPanel bas = new JPanel(new BorderLayout(10, 10));

        bas.add(boutonCalculer, BorderLayout.NORTH);
        bas.add(scrollPane, BorderLayout.CENTER);

        // Assemblage
        principal.add(titre, BorderLayout.NORTH);
        principal.add(formulaire, BorderLayout.CENTER);
        principal.add(bas, BorderLayout.SOUTH);

        setContentPane(principal);

        pack();
        setMinimumSize(new Dimension(450, 320));
        setLocationRelativeTo(null);
    }

    private void calculer() {

        try {

            // Récupération des coefficients
            int a = Integer.parseInt(champA.getText().trim());
            int b = Integer.parseInt(champB.getText().trim());
            int c = Integer.parseInt(champC.getText().trim());

            // Appel de la logique métier
            String resultat = QuadraticSolver.resoudre(a, b, c);

            // Affichage
            zoneResultat.setText(resultat);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Veuillez saisir uniquement des nombres entiers.",
                    "Erreur de saisie",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
