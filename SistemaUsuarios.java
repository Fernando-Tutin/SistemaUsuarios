/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemausuarios;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.io.*;

class Usuario {
    String nombre1;
    String nombre2;
    String apellido1;
    String apellido2;
    String cedula;
    String telefono;

    public Usuario(String nombre1, String nombre2, String apellido1, String apellido2, String cedula, String telefono) {
        //this es para diferenciar los atributos del objeto
        this.nombre1 = nombre1;
        this.nombre2 = nombre2;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.cedula = cedula;
        this.telefono = telefono;
    }

    public void mostrar() {
        System.out.println(nombre1 + " " + nombre2 + " " + apellido1 + " " + apellido2);
        System.out.println("Cedula: " + cedula);
        System.out.println("Telefono: " + telefono);
        System.out.println("------------------------");
    }
}

public class SistemaUsuarios {

    // GUARDAR DATOS
    public static void guardarDatos(ArrayList<Usuario> lista) {
        try {
            FileWriter writer = new FileWriter("usuarios.txt");

            for (Usuario u : lista) {
                writer.write(u.nombre1 + "," + u.nombre2 + "," +
                             u.apellido1 + "," + u.apellido2 + "," +
                             u.cedula + "," + u.telefono + "\n");
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Error al guardar datos.");
        }
    }

    // CARGAR DATOS
    public static void cargarDatos(ArrayList<Usuario> lista,
                                   HashSet<String> cedulas,
                                   HashSet<String> nombresCompletos) {

        try {
            BufferedReader reader = new BufferedReader(new FileReader("usuarios.txt"));
            String linea;

            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");

                Usuario u = new Usuario(
                    datos[0], datos[1], datos[2], datos[3],
                    datos[4], datos[5]
                );

                lista.add(u);
                cedulas.add(datos[4]);
                nombresCompletos.add(datos[0] + " " + datos[1] + " " + datos[2] + " " + datos[3]);
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("No hay datos previos.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Usuario> lista = new ArrayList<>();
        HashSet<String> cedulas = new HashSet<>();
        HashSet<String> nombresCompletos = new HashSet<>();

        //CARGAR DATOS AL INICIAR
        cargarDatos(lista, cedulas, nombresCompletos);

        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println("======== SISTEMA DE USUARIOS ========");
            System.out.println("==============================");

            System.out.println("MENU:");
            System.out.println("1. Agregar usuario");
            System.out.println("2. Buscar y modificar usuario");
            System.out.println("3. Eliminar usuario");
            System.out.println("4. Mostrar usuarios");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Primer nombre: ");
                    String nombre1 = sc.nextLine();

                    System.out.print("Segundo nombre: ");
                    String nombre2 = sc.nextLine();

                    System.out.print("Primer apellido: ");
                    String apellido1 = sc.nextLine();

                    System.out.print("Segundo apellido: ");
                    String apellido2 = sc.nextLine();

                    System.out.print("Cedula: ");
                    String cedula = sc.nextLine();

                    System.out.print("Telefono: ");
                    String telefono = sc.nextLine();

                    String nombreCompleto = nombre1 + " " + nombre2 + " " + apellido1 + " " + apellido2;

                    if (cedulas.contains(cedula) || nombresCompletos.contains(nombreCompleto)) {
                        System.out.println("ERROR: Datos duplicados.");
                    } else {
                        Usuario nuevo = new Usuario(nombre1, nombre2, apellido1, apellido2, cedula, telefono);
                        lista.add(nuevo);
                        cedulas.add(cedula);
                        nombresCompletos.add(nombreCompleto);

                        guardarDatos(lista); // guardar inmediato
                        System.out.println("Usuario agregado.");
                    }
                    break;

                case 2:
                    //Pregunta al usuario cómo quiere buscar
                    System.out.println("Buscar por:");
                    System.out.println("1. Cedula");
                    System.out.println("2. Nombre y Apellido");
                    //aqui guarda la opcion selecionada
                    int tipoBusqueda = sc.nextInt();
                    sc.nextLine();
                    //sirve para saber si se encontro al usuario
                    boolean encontrado = false;
                    //recorre todos los usuarios guardados
                    for (Usuario u : lista) {
                        
                        boolean coincide = false;

                        if (tipoBusqueda == 1) {
                            System.out.print("Ingrese cedula: ");
                            String buscarCedula = sc.nextLine();
                            coincide = u.cedula.equals(buscarCedula);

                        } else {
                            System.out.print("Ingrese primer nombre: ");
                            String nombreBuscado = sc.nextLine();

                            System.out.print("Ingrese primer apellido: ");
                            String apellidoBuscado = sc.nextLine();
                            //coincidencia
                            coincide = u.nombre1.equalsIgnoreCase(nombreBuscado) &&
                                       u.apellido1.equalsIgnoreCase(apellidoBuscado);
                        }

                        if (coincide) {
                            encontrado = true;
                            //muestra datos
                            System.out.println("Usuario encontrado:");
                            u.mostrar();
                            //Elimina datos antiguos de los sets
                            cedulas.remove(u.cedula);
                            nombresCompletos.remove(u.nombre1 + " " + u.nombre2 + " " + u.apellido1 + " " + u.apellido2);

                            System.out.println("¿Que desea modificar?");
                            System.out.println("1. Nombres");
                            System.out.println("2. Apellidos");
                            System.out.println("3. Cedula");
                            System.out.println("4. Telefono");

                            int opMod = sc.nextInt();
                            sc.nextLine();

                            switch (opMod) {
                                case 1:
                                    System.out.print("Nuevo primer nombre: ");
                                    u.nombre1 = sc.nextLine();
                                    System.out.print("Nuevo segundo nombre: ");
                                    u.nombre2 = sc.nextLine();
                                    break;

                                case 2:
                                    System.out.print("Nuevo primer apellido: ");
                                    u.apellido1 = sc.nextLine();
                                    System.out.print("Nuevo segundo apellido: ");
                                    u.apellido2 = sc.nextLine();
                                    break;

                                case 3:
                                    System.out.print("Nueva cedula: ");
                                    u.cedula = sc.nextLine();
                                    break;

                                case 4:
                                    System.out.print("Nuevo telefono: ");
                                    u.telefono = sc.nextLine();
                                    break;
                            }

                            cedulas.add(u.cedula);
                            nombresCompletos.add(u.nombre1 + " " + u.nombre2 + " " + u.apellido1 + " " + u.apellido2);

                            guardarDatos(lista); // guardar inmediato
                            System.out.println("Usuario actualizado.");
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Usuario no encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("Eliminar por:");
                    System.out.println("1. Cedula");
                    System.out.println("2. Nombre y Apellido");

                    int tipoEliminar = sc.nextInt();
                    sc.nextLine();

                    Usuario eliminar = null;

                    for (Usuario u : lista) {

                        boolean coincide = false;

                        if (tipoEliminar == 1) {
                            System.out.print("Ingrese cedula: ");
                            String ced = sc.nextLine();
                            coincide = u.cedula.equals(ced);

                        } else {
                            System.out.print("Ingrese primer nombre: ");
                            String nom = sc.nextLine();

                            System.out.print("Ingrese primer apellido: ");
                            String ape = sc.nextLine();

                            coincide = u.nombre1.equalsIgnoreCase(nom) &&
                                       u.apellido1.equalsIgnoreCase(ape);
                        }

                        if (coincide) {
                            eliminar = u;
                            break;
                        }
                    }

                    if (eliminar != null) {
                        lista.remove(eliminar);
                        cedulas.remove(eliminar.cedula);
                        nombresCompletos.remove(eliminar.nombre1 + " " + eliminar.nombre2 + " " + eliminar.apellido1 + " " + eliminar.apellido2);

                        guardarDatos(lista); // guardar inmediato
                        System.out.println("Usuario eliminado.");
                    } else {
                        System.out.println("Usuario no encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("\nLISTA DE USUARIOS:");
                    for (Usuario u : lista) {
                        u.mostrar();
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción invalida.");
            }

        } while (opcion != 0);

        sc.close();
    }
} 