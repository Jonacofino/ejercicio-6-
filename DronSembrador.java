class DronSembrador extends DispositivoAgricola 
                    implements Medible, Accionable, Registrable {
    
    private double alturaVuelo;
    private double temperaturaAmbiente;
    private String coordenadasGPS;
    
    
    private boolean volando;
    private boolean sembrando;
    private double capacidadSemillas;
    private double nivelSemillas;
    private double areaSembrada;
    private String tipoSemilla;
    
    public DronSembrador(String id, String nombre, String fabricante,
                        double consumo, String ubicacion, double capacidad) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.capacidadSemillas = capacidad;
        this.nivelSemillas = capacidad;
        this.volando = false;
        this.sembrando = false;
        this.areaSembrada = 0;
        this.alturaVuelo = 0;
        this.tipoSemilla = "Maíz";
        this.coordenadasGPS = "14.6407° N, 90.5133° O";
    }
    
    @Override
    public double obtenerMedicion() {
        if (!activo || !volando) {
            return 0;
        }
        temperaturaAmbiente = 20 + (Math.random() * 15); 
        return temperaturaAmbiente;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Temperatura ambiente durante siembra (°C)";
    }
    
    @Override
    public void ejecutarAccion(String parametros) {
        if (!activo) {
            System.out.println("Error: Dron " + nombre + " está apagado.");
            return;
        }
        
        String[] partes = parametros.split(":");
        String comando = partes[0].toLowerCase();
        
        if (comando.equals("despegar")) {
            if (!volando) {
                volando = true;
                alturaVuelo = partes.length > 1 ? Double.parseDouble(partes[1]) : 3.0;
                System.out.println("Dron despegando a " + alturaVuelo + "m");
                guardarLog("Despegue a " + alturaVuelo + "m");
            }
        } else if (comando.equals("sembrar")) {
            if (volando && nivelSemillas > 0) {
                sembrando = true;
                double area = partes.length > 1 ? Double.parseDouble(partes[1]) : 0.5;
                sembrarArea(area);
            } else {
                System.out.println("Error: Dron debe volar y tener semillas");
            }
        } else if (comando.equals("aterrizar")) {
            if (volando) {
                sembrando = false;
                volando = false;
                alturaVuelo = 0;
                System.out.println("Aterrizaje. Área sembrada: " + areaSembrada + " ha");
                guardarLog("Aterrizaje completado");
            }
        } else if (comando.equals("cargar")) {
            String tipo = partes.length > 1 ? partes[1] : "Maíz";
            tipoSemilla = tipo;
            nivelSemillas = capacidadSemillas;
            System.out.println("Cargadas " + capacidadSemillas + "kg de " + tipo);
            guardarLog("Semillas cargadas: " + tipo);
        }
    }
    
    @Override
    public String getAccionDisponible() {
        return "Operaciones de siembra (despegar:altura / sembrar:area / aterrizar / cargar:tipo)";
    }
    
    @Override
    public String generarReporte() {
        String estado = volando ? (sembrando ? "Sembrando" : "En vuelo") : "En tierra";
        return "Dron: " + nombre + " | Estado: " + estado + " | Altura: " + alturaVuelo + 
               "m | Semillas: " + nivelSemillas + "/" + capacidadSemillas + "kg | Tipo: " + 
               tipoSemilla + " | Área sembrada: " + areaSembrada + " ha | Temp: " + 
               temperaturaAmbiente + "°C";
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento + " - GPS: " + coordenadasGPS);
    }
    
    private void sembrarArea(double hectareas) {
        double kgNecesarios = hectareas * 25;
        if (nivelSemillas >= kgNecesarios) {
            nivelSemillas -= kgNecesarios;
            areaSembrada += hectareas;
            System.out.println("Sembradas " + hectareas + " hectáreas de " + tipoSemilla + 
                             ". Quedan: " + nivelSemillas + "kg");
            guardarLog("Siembra de " + hectareas + " ha completada");
            sembrando = false;
        } else {
            System.out.println("Semillas insuficientes. Requiere recarga.");
        }
    }
    
    @Override
    public String obtenerInformacion() {
        String estado = volando ? "Volando" : "En tierra";
        return "ID: " + id + " | Tipo: Dron Sembrador | Fabricante: " + fabricante + 
               " | Consumo: " + consumoElectrico + "W | Capacidad: " + capacidadSemillas + 
               "kg | Nivel: " + nivelSemillas + "kg | Semilla: " + tipoSemilla + 
               " | Estado: " + estado + " | Área sembrada: " + areaSembrada + " ha";
    }
}