package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("1. Insertar nuevo ciclista");
            System.out.println("2. Actualizar edad y equipo de un ciclista");
            System.out.println("3. Eliminar un ciclista");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Nacionalidad: ");
                    String nacionalidad = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    System.out.print("ID Equipo: ");
                    int idEquipo = sc.nextInt();

                    insertarCiclista.ejecutar(nombre, nacionalidad, edad, idEquipo);
                    break;

                case 2:
                    System.out.print("ID del ciclista a modificar: ");
                    int idMod = sc.nextInt();
                    System.out.print("Nueva Edad: ");
                    int nuevaEdad = sc.nextInt();
                    System.out.print("ID del Nuevo Equipo: ");
                    int nuevoIdEq = sc.nextInt();

                    actualizarCiclista.ejecutar(idMod, nuevaEdad, nuevoIdEq);
                    break;

                case 3:
                    System.out.print("ID del ciclista a eliminar: ");
                    int idEliminar = sc.nextInt();

                    eliminarCiclista.ejecutar(idEliminar);
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
