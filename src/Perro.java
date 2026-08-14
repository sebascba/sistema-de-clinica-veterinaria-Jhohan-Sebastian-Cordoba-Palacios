public class Perro extends Animal implements Vacunable, Asegurable {
    private String raza;
    private int contadorVacunas = 0;

    public Perro(String nombre, int edad, String nombrePropietario, String raza) {
        super(nombre, edad, nombrePropietario);
        this.raza = raza;
    }

    @Override
    public double calcularCostoConsulta() {
        return 45000.0 + (3000.0 * edad);
    }

    @Override
    public void registrarVacuna(String nombre) {
        contadorVacunas++;
    }

    @Override
    public int getVacunasAplicadas() {
        return contadorVacunas;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 80000.0 * edad;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "Poliza-perro" + nombre.toUpperCase();
    }
}