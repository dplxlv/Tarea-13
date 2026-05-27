package app;

import modelo.Administrativo;
import modelo.Medico;
import servicio.EmpleadoServicio;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmpleadoServicio servicio = new EmpleadoServicio();

        int opcion = 0;

        do {

            System.out.println("\n===== CLINICA SALUD TOTAL =====");
            System.out.println("1. Registrar medico");
            System.out.println("2. Registrar administrativo");
            System.out.println("3. Mostrar empleados");
            System.out.println("4. Buscar por cedula");
            System.out.println("5. Eliminar registro");
            System.out.println("6. Salir");

            try {

                System.out.println("Seleccione una opcion:");
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {

                    case 1:

                        System.out.println("Cedula:");
                        String cedula = sc.nextLine();

                        if (servicio.cedulaExiste(cedula)) {
                            System.out.println("Cedula repetida.");
                            break;
                        }

                        System.out.println("Nombre:");
                        String nombre = sc.nextLine();

                        if (nombre.isEmpty()) {
                            System.out.println("Nombre vacio.");
                            break;
                        }

                        System.out.println("Edad:");
                        int edad =
                                Integer.parseInt(sc.nextLine());

                        if (edad <= 0 || edad > 150) {
                            System.out.println("Edad invalida.");
                            break;
                        }

                        System.out.println("Telefono:");
                        String telefono = sc.nextLine();

                        System.out.println("Correo:");
                        String correo = sc.nextLine();

                        if (!correo.contains("@")
                                || !correo.contains(".")) {

                            System.out.println(
                                    "Correo invalido."
                            );

                            break;
                        }

                        System.out.println("Especialidad:");
                        String especialidad = sc.nextLine();

                        System.out.println(
                                "Pacientes atendidos:"
                        );

                        int pacientes =
                                Integer.parseInt(sc.nextLine());

                        if (pacientes <= 0) {

                            System.out.println(
                                    "Numero invalido."
                            );

                            break;
                        }

                        System.out.println("Valor consulta:");

                        double valorConsulta =
                                Double.parseDouble(
                                        sc.nextLine()
                                );

                        if (valorConsulta <= 0) {

                            System.out.println(
                                    "Valor invalido."
                            );

                            break;
                        }

                        Medico medico = new Medico(
                                cedula,
                                nombre,
                                edad,
                                telefono,
                                correo,
                                especialidad,
                                pacientes,
                                valorConsulta
                        );

                        servicio.agregarEmpleado(medico);

                        System.out.println(
                                "Medico registrado."
                        );

                        break;

                    case 2:

                        System.out.println("Cedula:");
                        String c = sc.nextLine();

                        if (servicio.cedulaExiste(c)) {
                            System.out.println(
                                    "Cedula repetida."
                            );
                            break;
                        }

                        System.out.println("Nombre:");
                        String n = sc.nextLine();

                        System.out.println("Edad:");
                        int e =
                                Integer.parseInt(sc.nextLine());

                        if (e <= 0 || e > 150) {

                            System.out.println(
                                    "Edad invalida."
                            );

                            break;
                        }

                        System.out.println("Telefono:");
                        String t = sc.nextLine();

                        System.out.println("Correo:");
                        String co = sc.nextLine();

                        if (!co.contains("@")
                                || !co.contains(".")) {

                            System.out.println(
                                    "Correo invalido."
                            );

                            break;
                        }

                        System.out.println("Departamento:");
                        String d = sc.nextLine();

                        System.out.println(
                                "Horas trabajadas:"
                        );

                        int h =
                                Integer.parseInt(sc.nextLine());

                        if (h <= 0) {

                            System.out.println(
                                    "Horas invalidas."
                            );

                            break;
                        }

                        System.out.println("Valor hora:");

                        double vh =
                                Double.parseDouble(
                                        sc.nextLine()
                                );

                        if (vh <= 0) {

                            System.out.println(
                                    "Valor invalido."
                            );

                            break;
                        }

                        Administrativo admin =
                                new Administrativo(
                                        c,
                                        n,
                                        e,
                                        t,
                                        co,
                                        d,
                                        h,
                                        vh
                                );

                        servicio.agregarEmpleado(admin);

                        System.out.println(
                                "Administrativo registrado."
                        );

                        break;

                    case 3:

                        servicio.mostrarEmpleados();

                        break;

                    case 4:

                        System.out.println("Ingrese cedula:");

                        String buscar = sc.nextLine();

                        if (servicio.buscarPorCedula(
                                buscar
                        ) != null) {

                            servicio.buscarPorCedula(
                                    buscar
                            ).mostrarInformacion();

                        } else {

                            System.out.println(
                                    "Empleado no encontrado."
                            );
                        }

                        break;

                    case 5:

                        System.out.println(
                                "Cedula a eliminar:"
                        );

                        String eliminar = sc.nextLine();

                        servicio.eliminarEmpleado(eliminar);

                        break;

                    case 6:

                        System.out.println("Saliendo...");
                        break;

                    default:

                        System.out.println(
                                "Opcion invalida."
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Error: ingrese numeros validos."
                );

            } catch (Exception e) {

                System.out.println(
                        "Ocurrio un error."
                );
            }

        } while (opcion != 6);

        sc.close();
    }
}