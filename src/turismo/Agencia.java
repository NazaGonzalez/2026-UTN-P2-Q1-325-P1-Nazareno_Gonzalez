package turismo;

import java.util.ArrayList;

public class Agencia {
    private ArrayList<Vehiculo> vehiculos;
    
     public Agencia() {
        vehiculos = new ArrayList<>();
    }
     
    public void agregarVehiculo(Vehiculo vehiculo){
        if(vehiculos.contains(vehiculo)){
            System.out.println("El vehiculo ya existe.");
        }
        else{
            vehiculos.add(vehiculo);
            System.out.println("vehiculo agregado.");
        }
    }
    
    public void mostrarVehiculos(){
        for(Vehiculo v : vehiculos){
            System.out.println(v);
        }       
    }
    
    public void realizarServicios(){
        for(Vehiculo v : vehiculos){
            v.servicioTuristicos();
        }
    }
    
    public void bucarPatente(String patente){
        boolean encontrado = false;
        for(Vehiculo v : vehiculos){
            if(v.getPatente().equalsIgnoreCase(patente)){
                System.out.println(v);
                encontrado = true;
            }
        }
        if (!encontrado){
            System.out.println("Vehiculo no encontrado.");
        }
        
    }
    
    public void mostrarMayorCapacidad(int capacidad){
        for(Vehiculo v : vehiculos){
            if(v.getCapacidadPasajeros() > capacidad){
                System.out.println(v);
            }
        }
        
    }
    
    public void ordenarPorAnio(){
        for(int i=0; i<vehiculos.size()-1; i++){
            for(int j=0; j<vehiculos.size()-1-i; j++){
                if(vehiculos.get(j).getAnioFabricacion() < vehiculos.get(j+1).getAnioFabricacion()){
                    Vehiculo aux = vehiculos.get(j);
                    vehiculos.set(j, vehiculos.get(j+1));
                    vehiculos.set(j+1, aux);                    
                }                
            }
        }
        mostrarVehiculos();
    }
    
    public void ordenarPorCapacidad(){
        for(int i=0; i<vehiculos.size()-1; i++){
            for(int j=0; j<vehiculos.size()-1-i; j++){
                if(vehiculos.get(j).getCapacidadPasajeros() < vehiculos.get(j+1).getCapacidadPasajeros()){
                    Vehiculo aux = vehiculos.get(j);
                    vehiculos.set(j, vehiculos.get(j+1));
                    vehiculos.set(j+1, aux);                    
                }                
            }
        }
        mostrarVehiculos();
    }
    
    
    
}
