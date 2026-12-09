package com.tp.calculette.logic;
import java.math.BigInteger;
import java.util.Locale;

public class QuadraticSolver {

    public static String resoudre(int a, int b, int c) {
        if (a==0){
            throw new IllegalArgumentException(
                "Le coefficient a doit être différent de zero");
        }

        BigInteger A = BigInteger.valueOf(a);
        BigInteger B = BigInteger.valueOf(b);
        BigInteger C = BigInteger.valueOf(c);

        BigInteger delta = B.multiply(B)
            .subtract(
                BigInteger.valueOf(4).multiply(A).multiply(C)

            );

        if (delta.signum() < 0) {
            return "Δ = " + delta
                    + "\nPas de solution réelle.";
        }

        double racineDelta = Math.sqrt(delta.doubleValue());

        if (delta.signum() == 0) {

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