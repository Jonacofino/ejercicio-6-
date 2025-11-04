class SistemaAspersion extends DispositivoAgricola implements Accionable, Registrable {
    private int numeroAspersores;
    private double areaCobertura;
    private boolean asperjando;
    private int zonaActiva;
    
    // Constructor
    public SistemaAspersion(String id, String nombre, String fabricante,
                          double consumo, String ubicacion, int numAspersores, double area) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.numeroAspersores = numAspersores;
        this.areaCobertura = area;
        this.asperjando = false;
        this.zonaActiva = 0;
    }
    
    @Override
    public void ejecutarAccion(String parametros) {
        if (!activo) {
            System.out.println("Error: Sistema " + nombre + " está apagado.");
            return;
        }
        
        String[] partes = parametros.split(":");
        String comando = partes[0].toLowerCase();
        
        if (comando.equals("activar") && partes.length > 1) {
            zonaActiva = Integer.parseInt(partes[1]);
            asperjando = true;
            System.out.println("Sistema " + nombre + " asperjando zona " + zonaActiva);
            guardarLog("Aspersión iniciada en zona " + zonaActiva);
        } else if (comando.equals("desactivar")) {
            asperjando = false;
            System.out.println("Sistema " + nombre + " desactivado");
            guardarLog("Aspersión detenida");
            zonaActiva = 0;
        } else {
            System.out.println("Comando no reconocido. Use: activar:1 o desactivar");
        }
    }
    
    @Override
    public String getAccionDisponible() {
        return "Activar aspersión por zonas (activar:N / desactivar)";
    }
    
    @Override
    public String generarReporte() {
        String estado = asperjando ? "Asperjando zona " + zonaActiva : "Inactivo";
        return "Sistema: " + nombre + " | Estado: " + estado + " | Aspersores: " + 
               numeroAspersores + " | Área: " + areaCobertura + " m²";
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento);
    }
    
    @Override
    public String obtenerInformacion() {
        String estado = asperjando ? "Asperjando" : "Inactivo";
        return "ID: " + id + " | Tipo: Sistema de Aspersión | Fabricante: " + 
               fabricante + " | Consumo: " + consumoElectrico + "W | Aspersores: " + 
               numeroAspersores + " | Área: " + areaCobertura + " m² | Estado: " + estado;
    }
}