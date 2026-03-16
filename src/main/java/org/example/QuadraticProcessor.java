package org.example;

public class QuadraticProcessor {
    private final QuadraticEquation equation;

    public QuadraticProcessor(QuadraticEquation equation) {
        this.equation = equation;
    }

    public double getLargestRoot() throws NoRootsException {
        Double[] roots = equation.solution();

        if (roots.length == 0) {
            throw new NoRootsException("Уравнение не имеет корней");
        }

        return roots[0]; // Так как в первом проекте корни отсортированы по убыванию
    }

    public static class NoRootsException extends Exception {
        public NoRootsException(String message) {
            super(message);
        }
    }
}