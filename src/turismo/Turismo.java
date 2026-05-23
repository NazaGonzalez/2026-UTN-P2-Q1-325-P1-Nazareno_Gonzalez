package turismo;

import java.util.Scanner;

public class Turismo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Agencia agencia = new Agencia();
        int opcion;
    
        do{
           mostrarMenu();
           opcion = scanner.nextInt();
           switch(opcion){
                case 1:
                    System.out.println("Tipo de Vehiculo:");
                    System.out.println("1. Colectivo");
                    System.out.println("2. Van");
                    System.out.println("3. Lancha");
                    
                    int tipo = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.println("Patente:");
                    String patente = scanner.nextLine();
                        
                    System.out.println("Marca: ");
                    String marca = scanner.nextLine();
                    
                    System.out.println("Capacidad: ");
                    int capacidad = scanner.nextInt();
                    if(capacidad <= 0){
                        System.out.println("Capacidad invalida");
                        break;
                    }
                    
                    System.out.println("Año de favricacion");
                    int año = scanner.nextInt();
                    if(año < 1990 || año > 2026){
                        System.out.println("Año invalido");
                        break;
                    }
                    
                    switch(tipo){
                        case 1:
                            System.out.println("cantidad de pisos");
                            int pisos = scanner.nextInt();                            
                            ColectivoTuristico colectivo = new ColectivoTuristico(patente, marca, capacidad, año, pisos);
                            agencia.agregarVehiculo(colectivo);
                            break;

                        case 2:
                            System.out.println("Tirene aire?");
                            System.out.println("True/False");
                            boolean aire = scanner.nextBoolean();
                            
                            VanEjecutiva van = new VanEjecutiva(patente, marca, capacidad, año, aire);
                            agencia.agregarVehiculo(van);
                            break;
                            
                        case 3:
                            System.out.println("Seleccione tipo de motor:");
                            System.out.println("1. NAFTA");
                            System.out.println("2. DIESEL");
                            System.out.println("3. ELECTRICO");
                            
                            int motor = scanner.nextInt();
                            TipoMotor tipoMotor = null;
                            
                            switch(motor){
                                case 1:
                                    tipoMotor = TipoMotor.NAFTA;
                                    break;
                                case 2:
                                    tipoMotor = TipoMotor.DIESEL;
                                    break;
                                case 3:
                                    tipoMotor = TipoMotor.ELECTRICO;
                                    break;
                                default:
                                    System.out.println("Tipo de motor invalido");
                                    break;
                            }
                            
                            if(tipoMotor != null){
                                LanchaTuristica lancha = new LanchaTuristica(patente, marca, capacidad, año, tipoMotor);
                                agencia.agregarVehiculo(lancha);
                            }
                            break;
                        default:
                            System.out.println("Tipo invalido");          
                    }                                    
                    break;
                case 2:
                    agencia.mostrarVehiculos();
                    break;
                case 3:
                    agencia.realizarServicios();
                    break;
                case 4:
                    System.out.println("Indique patente:");
                    String patenteDeseada = scanner.nextLine();
                    agencia.bucarPatente(patenteDeseada);
                    break;
                case 5:
                    System.out.println("Indique capacidad minima deseada");
                    int cap = scanner.nextInt();
                    agencia.mostrarMayorCapacidad(cap);
                    break;
                case 6:
                    agencia.ordenarPorAnio();
                    break;
                case 7:
                    agencia.ordenarPorCapacidad();
                    break;
                case 8:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
           }
        }while(opcion != 8);
    }
    
    public static void mostrarMenu(){
        System.out.println("----- GESTOR TURISMO -----");
        System.out.println("1. Agregar vehículo");
        System.out.println("2. Mostrar todos los vehículos");
        System.out.println("3. Realizar servicios turísticos");
        System.out.println("4. Buscar vehículo por patente");
        System.out.println("5. Mostrar vehículos con capacidad mayor a un valor ingresado");
        System.out.println("6. Mostrar vehículos ordenados por año de fabricación descendente");
        System.out.println("7. Mostrar vehículos ordenados por capacidad de pasajeros descendente");
        System.out.println("8. Salir");
    }
}
