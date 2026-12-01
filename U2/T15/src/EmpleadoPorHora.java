public class EmpleadoPorHora extends Empleado{

    private double horasTrabajadas;

    public EmpleadoPorHora(double horasTrabajadas, String dni, String nome, double salarioBase) {
        super(dni, nome, salarioBase);
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(double horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase()*horasTrabajadas;
    }
}
