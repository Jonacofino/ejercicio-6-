import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class CatalogoDispositivos {
    private ArrayList<DispositivoAgricola> dispositivos;
    
    // Constructor
    public CatalogoDispositivos() {
        dispositivos = new ArrayList<>();
    }
    
    public void inicializarCatalogo() {
        System.out.println("========================================");
        System.out.println("   INICIALIZANDO CATÁLOGO");
        System.out.println("========================================\n");
        
        dispositivos.add(new SensorHumedad("SH-001", "Sensor Humedad Parcela A", 
                        "AgriTech", 3.5, "Parcela A - Zona Norte", 30));
        
        dispositivos.add(new SensorTemperatura("ST-001", "Sensor Temp Invernadero", 
                        "ClimaTech", 2.8, "Invernadero 1"));
        
        dispositivos.add(new SensorPH("SPH-001", "Sensor pH Cultivo Maíz", 
                        "SoilMaster", 4.2, "Parcela B - Centro", 6.5));
        
        dispositivos.add(new Anemometro("AN-001", "Anemómetro Torre Central", 
                        "WeatherPro", 5.0, "Torre Meteorológica"));
        
        dispositivos.add(new BombaDeAgua("BA-001", "Bomba Principal Pozo 1", 
                        "HydroPump", 150.0, "Pozo Principal", 120.0));
        
        dispositivos.add(new SistemaAspersion("SA-001", "Aspersión Parcela C", 
                        "IrrigaTech", 85.0, "Parcela C", 12, 500.0));
        
        dispositivos.add(new SistemaRiegoInteligente("SRI-001", "Riego Inteligente Zona 1", 
                        "SmartFarm", 95.0, "Zona de Hortalizas", 65.0));
        
        dispositivos.add(new DronFumigacion("DF-001", "Dron Fumigador AgriDrone", 
                        "DroneTech", 450.0, "Base Drones", 20.0));
        
        dispositivos.add(new DronSembrador("DS-001", "Dron Sembrador SeedMaster", 
                        "AgroFly", 380.0, "Base Drones", 50.0));
        
        dispositivos.add(new DronFertilizacion("DFE-001", "Dron Fertilizador NutriDrone", 
                        "FertilAir", 420.0, "Base Drones", 25.0));
        
        System.out.println("✓ Catálogo inicializado con " + dispositivos.size() + " dispositivos\n");
    }
    
    public void listarTodos() {
        System.out.println("Lista Completa de dispositivos: ");
        
        if (dispositivos.isEmpty()) {
            System.out.println("No hay dispositivos en el catálogo.");
            return;
        }
        
        for (int i = 0; i < dispositivos.size(); i++) {
            System.out.println((i + 1) + ". " + dispositivos.get(i).obtenerInformacion());
            System.out.println();
        }
    }
    
    public void buscarPorId(String id) {
        System.out.println("Busqueda por ID:  " + id);
        
        for (DispositivoAgricola dispositivo : dispositivos) {
            if (dispositivo.getId().equalsIgnoreCase(id)) {
                System.out.println("Dispositivo encontrado:\n");
                System.out.println(dispositivo.obtenerInformacion());
                System.out.println();
                
                mostrarCapacidades(dispositivo);
                return;
            }
        }
        
        System.out.println("✗ No se encontró ningún dispositivo con ID: " + id);
    }
    
    public void buscarPorNombre(String nombre) {
        System.out.println("Busqueda por nombre: " + nombre);
        
        boolean encontrado = false;
        
        for (DispositivoAgricola dispositivo : dispositivos) {
            if (dispositivo.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                System.out.println("Dispositivo encontrado:\n");
                System.out.println(dispositivo.obtenerInformacion());
                System.out.println();
                
                mostrarCapacidades(dispositivo);
                encontrado = true;
                System.out.println("---");
            }
        }
        
        if (!encontrado) {
            System.out.println("✗ No se encontró ningún dispositivo con ese nombre.");
        }
    }
    
    public void ordenarPorConsumo() {
        System.out.println("Dispositivos ordenados por consumo: ");
        
        if (dispositivos.isEmpty()) {
            System.out.println("No hay dispositivos en el catálogo.");
            return;
        }
        
        ArrayList<DispositivoAgricola> dispositivosOrdenados = 
            new ArrayList<>(dispositivos);
        
        Collections.sort(dispositivosOrdenados, new Comparator<DispositivoAgricola>() {
            @Override
            public int compare(DispositivoAgricola d1, DispositivoAgricola d2) {
                return Double.compare(d1.getConsumoElectrico(), d2.getConsumoElectrico());
            }
        });
        
        for (int i = 0; i < dispositivosOrdenados.size(); i++) {
            DispositivoAgricola d = dispositivosOrdenados.get(i);
            System.out.println((i + 1) + ". [" + d.getConsumoElectrico() + "W] " + 
                             d.getNombre() + " (" + d.getId() + ")");
        }
        
        double totalConsumo = 0;
        for (DispositivoAgricola d : dispositivosOrdenados) {
            totalConsumo += d.getConsumoElectrico();
        }
        
        System.out.println("\nConsumo total: " + totalConsumo + "W");
        System.out.println("Promedio: " + (totalConsumo / dispositivosOrdenados.size()) + "W");
    }
    
    private void mostrarCapacidades(DispositivoAgricola dispositivo) {
        System.out.println("Capacidades:");
        
        if (dispositivo instanceof Medible) {
            Medible medible = (Medible) dispositivo;
            System.out.println("Medible: " + medible.getTipoMedicion());
        }
        
        if (dispositivo instanceof Accionable) {
            Accionable accionable = (Accionable) dispositivo;
            System.out.println("Accionable: " + accionable.getAccionDisponible());
        }
        
        if (dispositivo instanceof Registrable) {
            System.out.println("Registable: Genera reportes y logs");
        }
        
        System.out.println();
    }
    
    public DispositivoAgricola obtenerDispositivo(int indice) {
        if (indice >= 0 && indice < dispositivos.size()) {
            return dispositivos.get(indice);
        }
        return null;
    }
}