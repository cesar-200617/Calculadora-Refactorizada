package javacalculadora;



import java.util.Scanner;

import java.util.function.DoubleBinaryOperator;



public class JavaCalculadora {



    public static void main(String[] args) {

        CalculadoraEngine engine = new CalculadoraEngine();

        engine.iniciar();

    }

}



class CalculadoraEngine {

    private final Scanner scanner = new Scanner(System.in);



    public void iniciar() {

        try {

            double num1 = solicitarNumero("Ingresa el primer número: ");

            double num2 = solicitarNumero("Ingresa el segundo número: ");



            imprimirResultados(num1, num2);

        } catch (Exception e) {

            System.err.println("Error fatal en el sistema: " + e.getMessage());

        } finally {

            scanner.close();

        }

    }



    private double solicitarNumero(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            try {

                return Double.parseDouble(scanner.next());

            } catch (NumberFormatException e) {

                System.out.println("Error: Debes ingresar un número válido.");

            }

        }

    }



    private void imprimirResultados(double n1, double n2) {

        System.out.println("===== REPORTE DE OPERACIONES =====");

        ejecutarYMostrar("Suma", n1, n2, Double::sum);

        ejecutarYMostrar("Resta", n1, n2, (a, b) -> a - b);

        ejecutarYMostrar("Multiplicación", n1, n2, (a, b) -> a * b);

        

        if (n2 != 0) {

            ejecutarYMostrar("División", n1, n2, (a, b) -> a / b);

        } else {

            System.out.println("División: Error (Indefinido)");

        }

    }



    private void ejecutarYMostrar(String op, double a, double b, DoubleBinaryOperator func) {

        System.out.printf("%-15s: %.2f%n", op, func.applyAsDouble(a, b));

    }

}