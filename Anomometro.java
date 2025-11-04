class Anemometro extends DispositivoAgricola implements Medible, Registrable {
    private double velocidadViento;
    private String direccionViento;
    private double velocidadMaxima;
    
    // Constructor
    public Anemometro(String id, String nombre, String fabricante,
                     double consumo, String ubicacion) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.velocidadMaxima = 0;
        this.velocidadViento = simularLectura();
        this.direccionViento = obtenerDireccion();
    }
    
    @Override
    public double obtenerMedicion() {
        if (!activo) {
            return -1;
        }
        velocidadViento = simularLectura();
        direccionViento = obtenerDireccion();
        if (velocidadViento > velocidadMaxima) {
            velocidadMaxima = velocidadViento;
        }
        return velocidadViento;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Velocidad del viento (km/h)";
    }
    
    @Override
    public String generarReporte() {
        return "Anemómetro: " + nombre + " | Velocidad: " + velocidadViento + 
               " km/h | Dirección: " + direccionViento + " | Máxima: " + 
               velocidadMaxima + " km/h | Ubicación: " + ubicacion;
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento);
    }
    
    private double simularLectura() {
        return Math.random() * 50; // Entre 0 y 50 km/h
    }
    
    private String obtenerDireccion() {
        String[] direcciones = {"N", "NE", "E", "SE", "S", "SO", "O", "NO"};
        int indice = (int)(Math.random() * direcciones.length);
        return direcciones[indice];
    }
    
    @Override
    public String obtenerInformacion() {
        return "ID: " + id + " | Tipo: Anemómetro | Fabricante: " + fabricante + 
               " | Consumo: " + consumoElectrico + "W | Velocidad: " + velocidadViento + 
               " km/h | Dirección: " + direccionViento;
    }
}