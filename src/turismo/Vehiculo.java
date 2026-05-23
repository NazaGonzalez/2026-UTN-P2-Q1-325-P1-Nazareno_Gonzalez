package turismo;

public abstract class Vehiculo {
    protected String patente;
    protected String marca;
    protected int capacidadPasajeros;
    protected int anioFabricacion;
    
    public Vehiculo(String patente, String marca, int capacidadPasajeros, int anioFabricacion) {
        this.patente = patente;
        this.marca = marca;
        this.capacidadPasajeros = capacidadPasajeros;
        this.anioFabricacion = anioFabricacion;
        
    }

    @Override
    public String toString() {
        return "patente: " + patente + ", marca: " + marca + ", capacidadPasajeros: " + capacidadPasajeros + ", anioFabricacion: " + anioFabricacion;
    }
    
    public abstract void servicioTuristicos();
    
    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }
    
    @Override
    public boolean equals(Object vehiculo) {
        if(vehiculo instanceof Vehiculo){
            Vehiculo otra = (Vehiculo) vehiculo;
            return this.patente.equalsIgnoreCase(otra.patente);
        }
        return false;
    }
}

    