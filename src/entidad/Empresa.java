package entidad;

import java.util.ArrayList;

public class Empresa {

    private final String nombreEmpresa;

    private final ArrayList<Empleado> Empleados;

    // Constructor
    public Empresa(String nombreEmpresa) {

        this.nombreEmpresa = nombreEmpresa;

        Empleados = new ArrayList<>();
    }

    // Agregar empleado
    public void agregarEmpleado(Empleado empleado) {

        Empleados.add(empleado);

        System.out.println("Empleado agregado correctamente.");
    }

    // Mostrar empleados
    public void mostrarEmpleados() {

        System.out.println();
        System.out.println("===== EMPLEADOS DE "
                + nombreEmpresa + " =====");

        for (Empleado Empleado : Empleados) {

            Empleado.mostrarInformacion();

            System.out.println();
        }
    }

    // Buscar empleado
    public Empleado buscarEmpleado(int id) {

        for (Empleado Empleado : Empleados) {

            if (Empleado.getId() == id) {

                return Empleado;
            }
        }

        return null;
    }

    // Modificar departamento
    public void modificarDepartamento(int id,
                                      String nuevoDepartamento) {

        Empleado empleado = buscarEmpleado(id);

        if (empleado != null) {

            empleado.setDepartamento(nuevoDepartamento);

            System.out.println("Departamento actualizado.");
        }

        else {

            System.out.println("Empleado no encontrado.");
        }
    }

    // Eliminar empleado
    public void eliminarEmpleado(int id) {

        Empleado empleado = buscarEmpleado(id);

        if (empleado != null) {

            Empleados.remove(empleado);

            System.out.println("Empleado eliminado.");
        }

        else {

            System.out.println("Empleado no encontrado.");
        }
    }

    // Mostrar liquidación
    public void mostrarLiquidacion() {

        System.out.println();
        System.out.println("===== LIQUIDACION =====");

        for (Empleado empleado : Empleados) {

            System.out.println("Empleado: "
                    + empleado.getNombre());

            System.out.println("Salario: $"
                    + empleado.calcularSalario());

            System.out.println("Aguinaldo: $"
                    + empleado.calcularAguinaldo());

            System.out.println();
        }
    }

    // Total salarios
    public double calcularTotalSueldos() {

        double total = 0;

        for (Empleado empleado : Empleados) {

            total += empleado.calcularSalario();
        }

        return total;
    }

    // Total aguinaldos
    public double calcularTotalAguinaldos() {

        double total = 0;

        for (Empleado empleado : Empleados) {

            total += empleado.calcularAguinaldo();
        }

        return total;
    }

    // Cantidad empleados
    public int cantidadEmpleados() {

        return Empleados.size();
    }
}