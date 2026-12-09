package com.tp.calculette.logic;
import java.math.BigInteger;
import java.util.Locale;

public class QuadraticSolver {

    // Méthode permettant de résoudre une équation du second degré.
    public static String resoudre(int a, int b, int c) {

        if (a == 0) {
            throw new IllegalArgumentException(
                    "Le coefficient a doit être différent de zéro."
            );
        }

        // Utilisation de long au lieu de int pour réduire le risque de dépassement de capacité
        // lors du calcul du discriminant
        // et au lieu de BigInteger si on n'est pas à l'aise avec l'utilisation de signum()
        long delta = (long) b * b - 4L * a * c;

        if (delta < 0) {
            return "Δ = " + delta
                    + "\nPas de solution réelle.";
        }

        double racineDelta = Math.sqrt(delta);

        if (delta == 0) {
            double x = -((double) b) / (2.0 * a);

            return "Δ = 0"
                    + "\nUne solution réelle :"
                    + "\nx = " + formater(x);
        }

        double x1 = (-((double) b) - racineDelta) / (2.0 * a);
        double x2 = (-((double) b) + racineDelta) / (2.0 * a);

        return "Δ = " + delta
                + "\nDeux solutions réelles distinctes :"
                + "\nx1 = " + formater(x1)
                + "\nx2 = " + formater(x2);
    }


     private static String formater(double valeur) {

        return String.format(
                Locale.FRANCE,
                "%.4f",
                valeur
        );
    }
}