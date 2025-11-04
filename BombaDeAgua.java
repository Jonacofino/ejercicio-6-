class BombaDeAgua extends DispositivoAgricola implements Accionable, Registrable {
    private double capacidadLitrosPorMinuto;
    private double presion;
    private boolean bombeando;
    private double litrosBombeados;
    
    // Constructor
    public BombaDeAgua(String id, String nombre, String fabricante,
                      double consumo, String ubicacion, double capacidad) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.capacidadLitrosPorMinuto = capacidad;
        this.presion = 40.0;
        this.bombeando = false;
        this.litrosBombeados = 0;
    }
    
    @Override
    public void ejecutarAccion(String parametros) {
        if (!activo) {
            System.out.println("Error: Bomba " + nombre + " está apagada.");
            return;
        }
        
        if (parametros.equalsIgnoreCase("iniciar")) {
            bombeando = true;
            System.out.println("Bomba " + nombre + " iniciando bombeo a " + 
                             capacidadLitrosPorMinuto + " L/min");
            guardarLog("Bombeo iniciado");
        } else if (parametros.equalsIgnoreCase("detener")) {
            bombeando = false;
            System.out.println("Bomba " + nombre + " detenida. Total bombeado: " + 
                             litrosBombeados + " litros");
            guardarLog("Bombeo detenido");
        } else {
            System.out.println("Comando no reconocido: " + parametros);
        }
    }
    
    @Override
    public String getAccionDisponible() {
        return "Bombear agua (iniciar/detener)";
    }
    
    @Override
    public String generarReporte() {
        String estado = bombeando ? "Bombeando" : "Detenida";
        return "Bomba: " + nombre + " | Estado: " + estado + " | Capacidad: " + 
               capacidadLitrosPorMinuto + " L/min | Total bombeado: " + 
               litrosBombeados + " L | Presión: " + presion + " PSI";
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento);
    }
    
    public void simularBombeo(int minutos) {
        if (bombeando) {
            litrosBombeados += capacidadLitrosPorMinuto * minutos;
        }
    }
    
    @Override
    public String obtenerInformacion() {
        String estado = bombeando ? "Bombeando" : "Detenida";
        return "ID: " + id + " | Tipo: Bomba de Agua | Fabricante: " + fabricante + 
               " | Consumo: " + consumoElectrico + "W | Capacidad: " + 
               capacidadLitrosPorMinuto + " L/min | Estado: " + estado;
    }
}