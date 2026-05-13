package entidad;

public class EmpleadoEfectivo extends Empleado {

    private double salarioFijo;
    private double bono;

    // Constructor
    public EmpleadoEfectivo(int id,
                            String nombre,
                            int edad,
                            String departamento,
                            double salarioFijo,
                            double bono) {

        super(id, nombre, edad, departamento);

        this.salarioFijo = salarioFijo;
        this.bono = bono;
    }

    // Getters
    public double getSalarioFijo() {
        return salarioFijo;
    }

    public double getBono() {
        return bono;
    }

    // Setters
    public void setSalarioFijo(double salarioFijo) {
        this.salarioFijo = salarioFijo;
    }

    public void setBono(double bono) {
        this.bono = bono;
    }

    // Sobreescritura
    @Override
    public double calcularSalario() {

        return salarioFijo + bono;
    }

    @Override
    public double calcularAguinaldo() {

        return calcularSalario() / 12;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("=== EMPLEADO EFECTIVO ===");

        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Departamento: " + getDepartamento());

        System.out.println("Salario fijo: $" + salarioFijo);
        System.out.println("Bono: $" + bono);

        System.out.println("Salario total: $" + calcularSalario());

        System.out.println("Aguinaldo: $" + calcularAguinaldo());
    }

    @Override
    public void trabajar() {

        System.out.println(getNombre()
                + " está trabajando en la empresa.");
    }
}