
package com.tp.calculette.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuadraticSolverTest {

    @Test
    void testDeuxSolutionsReelles() {

        String resultat = QuadraticSolver.resoudre(1, -3, 2);

        assertTrue(resultat.contains("Δ = 1"));
        assertTrue(resultat.contains("x1 = 1,0000"));
        assertTrue(resultat.contains("x2 = 2,0000"));
    }

    @Test
    void testUneSolutionReelle() {

        String resultat = QuadraticSolver.resoudre(1, -2, 1);

        assertTrue(resultat.contains("Δ = 0"));
        assertTrue(resultat.contains("x = 1,0000"));
    }

    @Test
    void testAucuneSolutionReelle() {

        String resultat = QuadraticSolver.resoudre(1, 0, 1);

        assertTrue(resultat.contains("Il n'y a pas de solution réelle"));
    }

    @Test
    void testCoefficientAZero() {

        assertThrows(
                IllegalArgumentException.class,
                () -> QuadraticSolver.resoudre(0, 2, 1)
        );
    }

    @Test
    void testGrandsCoefficients() {

        String resultat = QuadraticSolver.resoudre(
                1,
                Integer.MAX_VALUE,
                Integer.MAX_VALUE
        );

        assertTrue(resultat.contains("Deux solutions réelles"));
    }
}
