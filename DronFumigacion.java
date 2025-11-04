class DronFumigacion extends DispositivoAgricola 
                     implements Medible, Accionable, Registrable {
    
    private double alturaVuelo;
    private double velocidadViento;
    private String coordenadasGPS;
    
    
    private boolean volando;
    private boolean fumigando;
    private double capacidadTanque;
    private double nivelTanque;
    private double areaFumigada;
    
    // Constructor
    public DronFumigacion(String id, String nombre, String fabricante,
                         double consumo, String ubicacion, double capacidad) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.capacidadTanque = capacidad;
        this.nivelTanque = capacidad;
        this.volando = false;
        this.fumigando = false;
        this.areaFumigada = 0;
        this.alturaVuelo = 0;
        this.coordenadasGPS = "14.6407° N, 90.5133° O";
    }
    
    @Override
    public double obtenerMedicion() {
        if (!activo || !volando) {
            return 0;
        }
        velocidadViento = Math.random() * 20; 
        return velocidadViento;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Velocidad del viento durante vuelo (km/h)";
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
                alturaVuelo = partes.length > 1 ? Double.parseDouble(partes[1]) : 5.0;
                System.out.println("Dron despegando a " + alturaVuelo + "m de altura");
                guardarLog("Despegue a " + alturaVuelo + "m");
            }
        } else if (comando.equals("fumigar")) {
            if (volando && nivelTanque > 0) {
                fumigando = true;
                double area = partes.length > 1 ? Double.parseDouble(partes[1]) : 1.0;
                fumigarArea(area);
            } else {
                System.out.println("Error: Dron debe estar volando y con líquido");
            }
        } else if (comando.equals("aterrizar")) {
            if (volando) {
                fumigando = false;
                volando = false;
                alturaVuelo = 0;
                System.out.println("Dron aterrizando. Área fumigada hoy: " + areaFumigada + " ha");
                guardarLog("Aterrizaje completado");
            }
        } else if (comando.equals("recargar")) {
            nivelTanque = capacidadTanque;
            System.out.println("Tanque recargado a " + capacidadTanque + "L");
            guardarLog("Tanque recargado");
        }
    }
    
    @Override
    public String getAccionDisponible() {
        return "Operaciones de fumigación (despegar:altura / fumigar:area / aterrizar / recargar)";
    }
    
    @Override
    public String generarReporte() {
        String estado = volando ? (fumigando ? "Fumigando" : "En vuelo") : "En tierra";
        return "Dron: " + nombre + " | Estado: " + estado + " | Altura: " + alturaVuelo + 
               "m | Tanque: " + nivelTanque + "/" + capacidadTanque + "L | Área fumigada: " + 
               areaFumigada + " ha | Viento: " + velocidadViento + " km/h";
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento + " - GPS: " + coordenadasGPS);
    }
    
    private void fumigarArea(double hectareas) {
        double litrosNecesarios = hectareas * 2; 
        if (nivelTanque >= litrosNecesarios) {
            nivelTanque -= litrosNecesarios;
            areaFumigada += hectareas;
            System.out.println("Fumigadas " + hectareas + " hectáreas. Tanque: " + nivelTanque + "L");
            guardarLog("Fumigación de " + hectareas + " ha completada");
            fumigando = false;
        } else {
            System.out.println("Tanque insuficiente. Requiere recarga.");
        }
    }
    
    @Override
    public String obtenerInformacion() {
        String estado = volando ? "Volando" : "En tierra";
        return "ID: " + id + " | Tipo: Dron de Fumigación | Fabricante: " + fabricante + 
               " | Consumo: " + consumoElectrico + "W | Capacidad: " + capacidadTanque + 
               "L | Nivel: " + nivelTanque + "L | Estado: " + estado + 
               " | Área fumigada: " + areaFumigada + " ha";
    }
}