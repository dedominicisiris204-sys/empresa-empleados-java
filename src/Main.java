package main;

import entidad.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Empresa empresa =
                new Empresa("Tech Solutions");

        int opcion;

        do {

            System.out.println();
            System.out.println("===== MENU EMPRESA =====");

            System.out.println("1 - Agregar empleado efectivo");
            System.out.println("2 - Agregar empleado por hora");
            System.out.println("3 - Mostrar empleados");
            System.out.println("4 - Modificar departamento");
            System.out.println("5 - Eliminar empleado");
            System.out.println("6 - Mostrar liquidacion");
            System.out.println("7 - Ver total salarios");
            System.out.println("8 - Ver total aguinaldos");
            System.out.println("9 - Salir");

            System.out.print("Ingrese una opcion: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:

                    System.out.println();
                    System.out.println("=== EMPLEADO EFECTIVO ===");

                    System.out.print("ID: ");
                    int idEf = teclado.nextInt();

                    teclado.nextLine();

                    System.out.print("Nombre: ");
                    String nombreEf = teclado.nextLine();

                    System.out.print("Edad: ");
                    int edadEf = teclado.nextInt();

                    teclado.nextLine();

                    System.out.print("Departamento: ");
                    String depEf = teclado.nextLine();

                    System.out.print("Salario fijo: ");
                    double salario = teclado.nextDouble();

                    System.out.print("Bono: ");
                    double bono = teclado.nextDouble();

                    EmpleadoEfectivo efectivo =
                            new EmpleadoEfectivo(
                                    idEf,
                                    nombreEf,
                                    edadEf,
                                    depEf,
                                    salario,
                                    bono
                            );

                    empresa.agregarEmpleado(efectivo);

                    break;

                case 2:

                    System.out.println();
                    System.out.println("=== EMPLEADO POR HORA ===");

                    System.out.print("ID: ");
                    int idHora = teclado.nextInt();

                    teclado.nextLine();

                    System.out.print("Nombre: ");
                    String nombreHora = teclado.nextLine();

                    System.out.print("Edad: ");
                    int edadHora = teclado.nextInt();

                    teclado.nextLine();

                    System.out.print("Departamento: ");
                    String depHora = teclado.nextLine();

                    System.out.print("Horas trabajadas: ");
                    int horas = teclado.nextInt();

                    System.out.print("Valor por hora: ");
                    double valorHora = teclado.nextDouble();

                    EmpleadoPorHora porHora =
                            new EmpleadoPorHora(
                                    idHora,
                                    nombreHora,
                                    edadHora,
                                    depHora,
                                    horas,
                                    valorHora
                            );

                    empresa.agregarEmpleado(porHora);

                    break;

                case 3:

                    empresa.mostrarEmpleados();

                    break;

                case 4:

                    System.out.print("Ingrese ID empleado: ");

                    int idModificar =
                            teclado.nextInt();

                    teclado.nextLine();

                    System.out.print("Nuevo departamento: ");

                    String nuevoDep =
                            teclado.nextLine();

                    empresa.modificarDepartamento(
                            idModificar,
                            nuevoDep
                    );

                    break;

                case 5:

                    System.out.print("Ingrese ID empleado a eliminar: ");

                    int idEliminar =
                            teclado.nextInt();

                    empresa.eliminarEmpleado(idEliminar);

                    break;

                case 6:

                    empresa.mostrarLiquidacion();

                    break;

                case 7:

                    System.out.println();
                    System.out.println("TOTAL SALARIOS: $"
                            + empresa.calcularTotalSueldos());

                    break;

                case 8:

                    System.out.println();
                    System.out.println("TOTAL AGUINALDOS: $"
                            + empresa.calcularTotalAguinaldos());

                    break;

                case 9:

                    System.out.println("Programa finalizado.");

                    break;

                default:

                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 9);

        teclado.close();
    }
}