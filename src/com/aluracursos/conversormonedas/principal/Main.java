package com.aluracursos.conversormonedas.principal;

import com.aluracursos.conversormonedas.calculos.CalculadoraDeMoneda;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        //SI PASO CUALQUIER COSA Q NO SEA USD sale "error"
        //SI PASO BIEN EL ENLACE ME DICE result:"success"
        List<String> nombMonedas = new ArrayList<>(List.of("ARS", "ARS", "BRL", "BRL", "COP", "COP"));

        while(true)
        {
            Scanner teclado = new Scanner(System.in);
            System.out.println
                    ("""
                    *********************************************************************
                    Sea bienvenido/a al conversor de Moneda =)

                    1) Dolar =>>> Peso Argentino
                    2) Peso Argentino =>>> Dolar
                    3) Dolar =>>> Real Brasileño
                    4) Real Brasileño =>>> Dolar
                    5) Dolar =>>> Peso Colombiano
                    6) Peso Colombiano =>>> Dolar
                    7) Salir

                    Elija una opción valida
                    ********************************************************************
                    """);

            int opcion = teclado.nextInt();

            CalculadoraDeMoneda convierte = new CalculadoraDeMoneda();

            if (teclado.nextLine().equals("7"))
            {
                System.out.println("mensaje al salir del bucle");
                break;
            }
            else if (opcion % 2 == 0)
            {
                System.out.println("Escriba el monto a convertir");
                double cantidad = teclado.nextDouble();

                double cantidadEnUsd = convierte.conversorAUSD(cantidad, nombMonedas.get(opcion - 1));
                System.out.println("el valor " + cantidad + " " + nombMonedas.get(opcion - 1) +
                        " corresponde a " + cantidadEnUsd + " USD");
            }
            else
            {
                System.out.println("Escriba el monto a convertir");
                double cantidad = teclado.nextDouble();

                double cantidadEn = convierte.conversorDeUSDa(cantidad, nombMonedas.get(opcion - 1));
                System.out.println("el valor " + cantidad + " " + "USD" +
                        " corresponde a " + cantidadEn + " " + nombMonedas.get(opcion - 1));
            }
        }
    }
}