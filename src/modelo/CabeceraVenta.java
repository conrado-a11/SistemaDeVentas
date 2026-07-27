package modelo;





public class CabeceraVenta {
    
    
    //variabbles
    private  int idCabeceraVenta;
    private int idCliente;
    private double valoPagar;
    private String fechaVenta;
    private int  estado;
    
    
    //contructor
    public CabeceraVenta(){
        
        this.idCabeceraVenta=0;
        this.idCliente =0;
        this.valoPagar =0.0;
        this.fechaVenta = "";
        this.estado =0;
        
        
    }
    //contructor inicializado 

    public CabeceraVenta(int idCabeceraVenta, int idCliente, double valoPagar, String fechaVenta, int estado) {
        this.idCabeceraVenta = idCabeceraVenta;
        this.idCliente = idCliente;
        this.valoPagar = valoPagar;
        this.fechaVenta = fechaVenta;
        this.estado = estado;
    }

    public int getIdCabeceraVenta() {
        return idCabeceraVenta;
    }

    public void setIdCabeceraVenta(int idCabeceraVenta) {
        this.idCabeceraVenta = idCabeceraVenta;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public double getValoPagar() {
        return valoPagar;
    }

    public void setValoPagar(double valoPagar) {
        this.valoPagar = valoPagar;
    }

    public String getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(String fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "CabeceraVenta{" + "idCabeceraVenta=" + idCabeceraVenta + ", idCliente=" + idCliente + ", valoPagar=" + valoPagar + ", fechaVenta=" + fechaVenta + ", estado=" + estado + '}';
    }

    
    
    
    
}
