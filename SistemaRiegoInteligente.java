class SistemaRiegoInteligente extends DispositivoAgricola 
                              implements Medible, Accionable, Registrable {
    private double humedadActual;
    private double humedadObjetivo;
    
    private boolean regando;
    private double litrosUsados;
    private String modoOperacion;
    
    public SistemaRiegoInteligente(String id, String nombre, String fabricante,
                                  double consumo, String ubicacion, double humedadObj) {
        super(id, nombre, fabricante, consumo, ubicacion);
        this.humedadObjetivo = humedadObj;
        this.humedadActual = simularLectura();
        this.regando = false;
        this.litrosUsados = 0;
        this.modoOperacion = "automatico";
    }
    
    @Override
    public double obtenerMedicion() {
        if (!activo) {
            return -1;
        }
        humedadActual = simularLectura();
        
        if (modoOperacion.equals("automatico") && humedadActual < humedadObjetivo && !regando) {
            ejecutarAccion("iniciar:auto");
        } else if (modoOperacion.equals("automatico") && humedadActual >= humedadObjetivo && regando) {
            ejecutarAccion("detener");
        }
        
        return humedadActual;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Humedad del suelo (%)";
    }
    
    @Override
    public void ejecutarAccion(String parametros) {
        if (!activo) {
            System.out.println("Error: Sistema " + nombre + " está apagado.");
            return;
        }
        
        String[] partes = parametros.split(":");
        String comando = partes[0].toLowerCase();
        
        if (comando.equals("iniciar")) {
            regando = true;
            String origen = partes.length > 1 ? partes[1] : "manual";
            System.out.println("Riego iniciado (" + origen + ") - Humedad: " + humedadActual + "%");
            guardarLog("Riego iniciado - modo " + origen);
        } else if (comando.equals("detener")) {
            regando = false;
            System.out.println("Riego detenido - Litros usados: " + litrosUsados);
            guardarLog("Riego detenido");
        } else if (comando.equals("modo")) {
            modoOperacion = partes.length > 1 ? partes[1] : "automatico";
            System.out.println("Modo cambiado a: " + modoOperacion);
            guardarLog("Modo cambiado a " + modoOperacion);
        }
    }
    
    @Override
    public String getAccionDisponible() {
        return "Controlar riego (iniciar/detener/modo:automatico|manual)";
    }
    
    @Override
    public String generarReporte() {
        String estado = regando ? "Regando" : "Inactivo";
        return "Sistema: " + nombre + " | Humedad: " + humedadActual + "% | Objetivo: " + 
               humedadObjetivo + "% | Estado: " + estado + " | Modo: " + modoOperacion + 
               " | Litros usados: " + litrosUsados;
    }
    
    @Override
    public void guardarLog(String evento) {
        System.out.println("[LOG-" + id + "] " + evento);
    }
    
    private double simularLectura() {
        if (regando) {
            litrosUsados += 10;
            return Math.min(humedadActual + 2, 100); 
        } else {
            return Math.max(humedadActual - 1, 0); 
        }
    }
    
    @Override
    public String obtenerInformacion() {
        String estado = regando ? "Regando" : "Inactivo";
        return "ID: " + id + " | Tipo: Sistema de Riego Inteligente | Fabricante: " + 
               fabricante + " | Consumo: " + consumoElectrico + "W | Humedad: " + 
               humedadActual + "% (Objetivo: " + humedadObjetivo + "%) | Estado: " + 
               estado + " | Modo: " + modoOperacion;
    }
}