class SensorTemperatura extends DispositivoAgricola implements Medible, Registrable {
    private double temperaturaActual;
    private double temperaturaMin;
    private double temperaturaMax;
    private String unidad;
    
    // Constructor
    public SensorTemperatura(String id, String nombre, String fabricante,
                            double consumo, String ubicacion) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.unidad = "Celsius";
        this.temperaturaMin = -10.0;
        this.temperaturaMax = 50.0;
        this.temperaturaActual = simularLectura();
    }
    
    @Override
    public double obtenerMedicion() {
        if (!activo) {
            return -999;
        }
        temperaturaActual = simularLectura();
        return temperaturaActual;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Temperatura ambiental (°C)";
    }
    
    @Override
    public String generarReporte() {
        return "Sensor: " + nombre + " | Temperatura: " + temperaturaActual + 
               "°C | Ubicación: " + ubicacion;
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento);
    }
    
    private double simularLectura() {
        return 15 + (Math.random() * 25); // Entre 15°C y 40°C
    }
    
    @Override
    public String obtenerInformacion() {
        return "ID: " + id + " | Tipo: Sensor de Temperatura | Fabricante: " + 
               fabricante + " | Consumo: " + consumoElectrico + "W | Temperatura Actual: " + 
               temperaturaActual + "°C";
    }
}