public class Gato extends Animal implements Vacunable, Asegurable {
    private boolean esEsterilizado;
    private int contadorVacunas = 0;

    public Gato(String nombre, int edad, String nombrePropietario, boolean esEsterilizado) {
        super(nombre, edad, nombrePropietario);
        this.esEsterilizado = esEsterilizado;
    }

    @Override
    public double calcularCostoConsulta() {
        return 38000.0;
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
        if (esEsterilizado) {
            return 120000.0;
        } else {
            return 200000.0;
        }
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "Poliza-gato" + nombre.toUpperCase();
    }
}
