/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana16;

/**
 *
 * @author World
 */
import java.io.*;
public class Tareasemana16 {

    public static void main(String[] args) {
      try {
         PrintWriter escritor = new PrintWriter(new FileWriter("misnotas.txt"));
         escritor.println("Línea 1: Nunca te rindas ante las dificultades.");
         escritor.println("Línea 2: Todo tiene una solución.");
         escritor.println("Línea 3: El esfuerzo siempre tiene su resultado.");
         escritor.close();
         System.out.println("Archivo escrito correctamente.");
     } catch (IOException e) {
         System.out.println("Error al escribir archivo: " + e.getMessage());
     }
     try {
         BufferedReader lector = new BufferedReader(new FileReader("misnotas.txt"));
         String linea;
         while ((linea = lector.readLine()) != null) {
             System.out.println("Nota: " + linea);
         }
         lector.close();
     } catch (IOException e) {
         System.out.println("Error leyendo archivo: " + e.getMessage());
     }
    }
}
    

