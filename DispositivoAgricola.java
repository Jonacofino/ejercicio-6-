abstract class DispositivoAgricola {
    protected String id;
    protected String nombre;
    protected String fabricante;
    protected double consumoElectrico;
    protected String ubicacion;
    protected boolean activo;
    protected String fechaInstalacion;
    
    // Constructor
    public DispositivoAgricola(String id, String nombre, String fabricante, 
                               double consumoElectrico, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
        this.ubicacion = ubicacion;
        this.activo = true;
        this.fechaInstalacion = "2024-11-03";
    }
    
    public String getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getFabricante() {
        return fabricante;
    }
    
    public double getConsumoElectrico() {
        return consumoElectrico;
    }
    
    public String getUbicacion() {
        return ubicacion;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void encender() {
        this.activo = true;
        System.out.println(nombre + " encendido.");
    }
    
    public void apagar() {
        this.activo = false;
        System.out.println(nombre + " apagado.");
    }
    
    public abstract String obtenerInformacion();
}