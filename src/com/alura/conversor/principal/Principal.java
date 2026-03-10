package com.alura.conversor.principal;

import com.alura.conversor.servicio.ConsultaAPI;
import com.alura.conversor.util.Conversor;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner lectura = new Scanner(System.in);
        ConsultaAPI consultaAPI = new ConsultaAPI();
        Conversor conversor = new Conversor();

        int opcion = 0;

        String menu = """
                *******************************************
                Sea bienvenido/a al Conversor de Moneda :)
                
                1) Dólar => Peso argentino
                2) Peso argentino => Dólar
                3) Dólar => Real brasileño
                4) Real brasileño => Dólar
                5) Dólar => Peso colombiano
                6) Peso colombiano => Dólar
                7) Salir
                
                Elija una opción válida:
                *******************************************
                """;

        while (opcion != 7) {
            System.out.println(menu);
            opcion = lectura.nextInt();

            String monedaBase = "";
            String monedaDestino = "";

            switch (opcion) {
                case 1:
                    monedaBase = "USD";
                    monedaDestino = "ARS";
                    break;
                case 2:
                    monedaBase = "ARS";
                    monedaDestino = "USD";
                    break;
                case 3:
                    monedaBase = "USD";
                    monedaDestino = "BRL";
                    break;
                case 4:
                    monedaBase = "BRL";
                    monedaDestino = "USD";
                    break;
                case 5:
                    monedaBase = "USD";
                    monedaDestino = "COP";
                    break;
                case 6:
                    monedaBase = "COP";
                    monedaDestino = "USD";
                    break;
                case 7:
                    System.out.println("Gracias por usar el Conversor de Moneda ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Inténtelo nuevamente.");
                    break;
            }

            if (opcion >= 1 && opcion <= 6) {
                System.out.println("Ingrese el valor que deseas convertir:");
                double cantidad = lectura.nextDouble();

                double tasa = consultaAPI.buscarConversion(monedaBase, monedaDestino);
                double valorConvertido = conversor.convertir(cantidad, tasa);

                System.out.println("La tasa de cambio es: " + tasa);
                System.out.printf("El valor %.2f [%s] corresponde al valor final de =>>> %.2f [%s]%n",
                        cantidad, monedaBase, valorConvertido, monedaDestino);
                System.out.println();
            }
        }

        lectura.close();
    }
}