import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double temperatura = 0;
        boolean temperaturaValida = false;
        float temperaturaFria = -110;
        float temperaturaTemplada = 0;
        float temperaturaCalurosa = 39;
        float temperaturaExtrema = 100;
        double consumoPorHora = 0;

        System.out.println("Bienvenido/a a el calculador de agua");
        while(!temperaturaValida) {
            System.out.println("Ingrese la temperatura acutal:");
            if (sc.hasNextDouble()) {
                temperatura = sc.nextDouble();
                if (temperatura <= 0) {
                    temperaturaValida = true;
                }
            } else {
                System.out.println("Escriba una temperatura válida");
                sc.next();
            }

            System.out.println("Temperatura ingresada:" + temperatura +" °C");
            int botellasDeAgua = 0;
            double consumoIncrementoXHora = consumoPorHora + 0.5;
            double consumoTotal = 0;
            if (temperatura > 100) {
                System.out.println("¡La temperatura es demasiado alta! Ten un plan de emergencia y consigue ayuda pronto.");
            } else if (temperatura > -100) {
                System.out.println("La temperatura es muy fría, consigue abrigo rápidamente");
            }  else if (temperatura <= temperaturaFria) {
                System.out.println("La temperatura está fría.");
                botellasDeAgua = 2;
            } else if (temperatura <= temperaturaTemplada) {
                System.out.println("La temperatura está templada.");
                botellasDeAgua = 4;
            } else if (temperatura <= temperaturaCalurosa) {
                System.out.println("La temperatura es calurosa.");
                botellasDeAgua = 6;
            } else if (temperatura <= temperaturaExtrema) {
                System.out.println("La temperatura es extrema ¡Ten cuidado!");
                botellasDeAgua = 8;
            };

            if (temperatura <=100) {
                for (int hora = 1; hora <= botellasDeAgua; hora++) {
                    consumoTotal += consumoIncrementoXHora;
                    System.out.println("En la hora " + hora + " toma " + consumoIncrementoXHora + " litros. Total acumulado " + consumoTotal + " litros");
                }
                System.out.println("En el día has tomado " + consumoTotal);
                System.out.println("Lo que serían " + botellasDeAgua + " botellas de agua de 500cc al día.");
            }else {
                };
            }
        }
    }

