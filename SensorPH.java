class SensorPH extends DispositivoAgricola implements Medible, Registrable {
    private double phActual;
    private double phOptimo;
    
    // Constructor
    public SensorPH(String id, String nombre, String fabricante,
                   double consumo, String ubicacion, double phOptimo) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.phOptimo = phOptimo;
        this.phActual = simularLectura();
    }
    
    @Override
    public double obtenerMedicion() {
        if (!activo) {
            return -1;
        }
        phActual = simularLectura();
        return phActual;
    }
    
    @Override
    public String getTipoMedicion() {
        return "pH del suelo";
    }
    
    @Override
    public String generarReporte() {
        String estado = Math.abs(phActual - phOptimo) < 0.5 ? "Óptimo" : "Requiere ajuste";
        return "Sensor: " + nombre + " | pH: " + phActual + " | Estado: " + 
               estado + " | Ubicación: " + ubicacion;
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento);
    }
    
    private double simularLectura() {
        return 5.5 + (Math.random() * 3); // Entre 5.5 y 8.5
    }
    
    @Override
    public String obtenerInformacion() {
        return "ID: " + id + " | Tipo: Sensor de pH | Fabricante: " + fabricante + 
               " | Consumo: " + consumoElectrico + "W | pH Actual: " + phActual + 
               " | pH Óptimo: " + phOptimo;
    }
}