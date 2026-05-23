package turismo;

public class LanchaTuristica extends Vehiculo{
    private TipoMotor tipoMotor;

    public LanchaTuristica(String patente, String marca, int capacidadPasajeros, int anioFabricacion, TipoMotor tipoMotor) {
        super(patente, marca, capacidadPasajeros, anioFabricacion);
        this.tipoMotor = tipoMotor;
    }

    @Override
    public String toString() {
        return super.toString() + " | LanchaTuristica " + "tipoMotor: " + tipoMotor;
    }

    @Override
    public void servicioTuristicos() {
        System.out.println("La lance inicia el paseo.");
    }
}
