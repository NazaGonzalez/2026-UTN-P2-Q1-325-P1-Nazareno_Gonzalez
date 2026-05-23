package turismo;

public class VanEjecutiva extends Vehiculo{
    private boolean aireAcondicionado;

    public VanEjecutiva(String patente, String marca, int capacidadPasajeros, int anioFabricacion, boolean aireAcondicionado) {
        super(patente, marca, capacidadPasajeros, anioFabricacion);
        this.aireAcondicionado = aireAcondicionado;
    }

    @Override
    public void servicioTuristicos() {
        System.out.println("La van se encuentra en ruta.");
    }

    @Override
    public String toString() {
        return super.toString() + " | VanEjecutiva " + "aireAcondicionado: " + aireAcondicionado;
    }
    
    
}
