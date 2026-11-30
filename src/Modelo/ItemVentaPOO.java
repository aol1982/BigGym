package Modelo;

public class ItemVentaPOO {

    private String TipoItem;
    private Integer Producto_id;
    private Integer Plan_id;
    private String Codigo;
    private String Nombre;
    private double Precio;
    private Integer Existencias;
    private int DuracionDias;

    public String getTipoItem() {
        return TipoItem;
    }

    public void setTipoItem(String TipoItem) {
        this.TipoItem = TipoItem;
    }

    public Integer getProducto_id() {
        return Producto_id;
    }

    public void setProducto_id(Integer Producto_id) {
        this.Producto_id = Producto_id;
    }

    public Integer getPlan_id() {
        return Plan_id;
    }

    public void setPlan_id(Integer Plan_id) {
        this.Plan_id = Plan_id;
    }

    public String getCodigo() {
        return Codigo;
    }

    public void setCodigo(String Codigo) {
        this.Codigo = Codigo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double Precio) {
        this.Precio = Precio;
    }

    public Integer getExistencias() {
        return Existencias;
    }

    public void setExistencias(Integer Existencias) {
        this.Existencias = Existencias;
    }

    public int getDuracionDias() {
        return DuracionDias;
    }

    public void setDuracionDias(int DuracionDias) {
        this.DuracionDias = DuracionDias;
    }
}