package turismo;

public class ColectivoTuristico extends Vehiculo {
    private int cantidadPisos;

    public ColectivoTuristico(String patente, String marca, int capacidadPasajeros, int anioFabricacion, int cantidadPisos) {
        super(patente, marca, capacidadPasajeros, anioFabricacion);
        
        if (cantidadPisos == 1 || cantidadPisos == 2){
            this.cantidadPisos = cantidadPisos;  
        }
        else{
            this.cantidadPisos = 1;
        }
                
    }   

    @Override
    public String toString() {
        return super.toString() + " | ColectivoTuristico " + "cantidadPisos: " + cantidadPisos;
    }
    

    @Override
    public void servicioTuristicos() {
        System.out.println("El colectivo inicio su recorrido.");
    }

    
}
