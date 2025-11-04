class DronFertilizacion extends DispositivoAgricola 
                        implements Medible, Accionable, Registrable {
    
    private double alturaVuelo;
    private double humedadAmbiente;
    private String coordenadasGPS;
    
    
    private boolean volando;
    private boolean fertilizando;
    private double capacidadFertilizante;
    private double nivelFertilizante;
    private double areaFertilizada;
    private String tipoFertilizante;
    private double concentracion;
    
    public DronFertilizacion(String id, String nombre, String fabricante,
                            double consumo, String ubicacion, double capacidad) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.capacidadFertilizante = capacidad;
        this.nivelFertilizante = capacidad;
        this.volando = false;
        this.fertilizando = false;
        this.areaFertilizada = 0;
        this.alturaVuelo = 0;
        this.tipoFertilizante = "NPK 15-15-15";
        this.concentracion = 15.0;
        this.coordenadasGPS = "14.6407° N, 90.5133° O";
    }
    
    @Override
    public double obtenerMedicion() {
        if (!activo || !volando) {
            return 0;
        }
        humedadAmbiente = 40 + (Math.random() * 40); 
        return humedadAmbiente;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Humedad ambiental durante fertilización (%)";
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
                alturaVuelo = partes.length > 1 ? Double.parseDouble(partes[1]) : 4.0;
                System.out.println("Dron despegando a " + alturaVuelo + "m");
                guardarLog("Despegue a " + alturaVuelo + "m");
            }
        } else if (comando.equals("fertilizar")) {
            if (volando && nivelFertilizante > 0) {
                fertilizando = true;
                double area = partes.length > 1 ? Double.parseDouble(partes[1]) : 0.5;
                fertilizarArea(area);
            } else {
                System.out.println("Error: Dron debe volar y tener fertilizante");
            }
        } else if (comando.equals("aterrizar")) {
            if (volando) {
                fertilizando = false;
                volando = false;
                alturaVuelo = 0;
                System.out.println("Aterrizaje. Área fertilizada: " + areaFertilizada + " ha");
                guardarLog("Aterrizaje completado");
            }
        } else if (comando.equals("cargar")) {
            String tipo = partes.length > 1 ? partes[1] : "NPK 15-15-15";
            tipoFertilizante = tipo;
            nivelFertilizante = capacidadFertilizante;
            System.out.println("Cargados " + capacidadFertilizante + "L de " + tipo);
            guardarLog("Fertilizante cargado: " + tipo);
        } else if (comando.equals("ajustar")) {
            if (partes.length > 1) {
                concentracion = Double.parseDouble(partes[1]);
                System.out.println("Concentración ajustada a " + concentracion + "%");
                guardarLog("Concentración ajustada a " + concentracion + "%");
            }
        }
    }
    
    @Override
    public String getAccionDisponible() {
        return "Operaciones de fertilización (despegar:altura / fertilizar:area / aterrizar / cargar:tipo / ajustar:concentracion)";
    }
    
    @Override
    public String generarReporte() {
        String estado = volando ? (fertilizando ? "Fertilizando" : "En vuelo") : "En tierra";
        return "Dron: " + nombre + " | Estado: " + estado + " | Altura: " + alturaVuelo + 
               "m | Fertilizante: " + nivelFertilizante + "/" + capacidadFertilizante + 
               "L | Tipo: " + tipoFertilizante + " | Concentración: " + concentracion + 
               "% | Área fertilizada: " + areaFertilizada + " ha | Humedad amb: " + 
               humedadAmbiente + "%";
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento + " - GPS: " + coordenadasGPS);
    }
    
    private void fertilizarArea(double hectareas) {
        double litrosNecesarios = hectareas * 3; 
        if (nivelFertilizante >= litrosNecesarios) {
            nivelFertilizante -= litrosNecesarios;
            areaFertilizada += hectareas;
            System.out.println("Fertilizadas " + hectareas + " hectáreas con " + 
                             tipoFertilizante + ". Quedan: " + nivelFertilizante + "L");
            guardarLog("Fertilización de " + hectareas + " ha completada");
            fertilizando = false;
        } else {
            System.out.println("Fertilizante insuficiente. Requiere recarga.");
        }
    }
    
    @Override
    public String obtenerInformacion() {
        String estado = volando ? "Volando" : "En tierra";
        return "ID: " + id + " | Tipo: Dron de Fertilización | Fabricante: " + fabricante + 
               " | Consumo: " + consumoElectrico + "W | Capacidad: " + capacidadFertilizante + 
               "L | Nivel: " + nivelFertilizante + "L | Fertilizante: " + tipoFertilizante + 
               " (" + concentracion + "%) | Estado: " + estado + " | Área fertilizada: " + 
               areaFertilizada + " ha";
    }
}