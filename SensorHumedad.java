class SensorHumedad extends DispositivoAgricola implements Medible, Registrable {
    private double humedadActual;
    private double humedadMinima;
    private double humedadMaxima;
    private int profundidad;
    
    // Constructor
    public SensorHumedad(String id, String nombre, String fabricante, 
                         double consumo, String ubicacion, int profundidad) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.profundidad = profundidad;
        this.humedadMinima = 20.0;
        this.humedadMaxima = 80.0;
        this.humedadActual = simularLectura();
    }
    
    @Override
    public double obtenerMedicion() {
        if (!activo) {
            return -1;
        }
        humedadActual = simularLectura();
        return humedadActual;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Humedad del suelo (%)";
    }
    
    @Override
    public String generarReporte() {
        return "Sensor: " + nombre + " | Humedad: " + humedadActual + "% | " +
               "Profundidad: " + profundidad + "cm | Ubicación: " + ubicacion;
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento);
    }
    
    private double simularLectura() {
        return 20 + (Math.random() * 60); // Entre 20% y 80%
    }
    
    @Override
    public String obtenerInformacion() {
        return "ID: " + id + " | Tipo: Sensor de Humedad | Fabricante: " + fabricante + 
               " | Consumo: " + consumoElectrico + "W | Profundidad: " + profundidad + 
               "cm | Humedad Actual: " + humedadActual + "%";
    }
}