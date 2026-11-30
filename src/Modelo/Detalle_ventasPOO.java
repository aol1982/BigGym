package Modelo;

public class Detalle_ventasPOO {

    private int DetalleVenta_id;
    private int Venta_id;
    private Integer Producto_id;
    private Integer Plan_id;
    private String TipoItem;
    private int Cantidad;
    private double PrecioUnitario;
    private double Subtotal;
    private String NombreItem;

    public int getDetalleVenta_id() {
        return DetalleVenta_id;
    }

    public void setDetalleVenta_id(int DetalleVenta_id) {
        this.DetalleVenta_id = DetalleVenta_id;
    }

    public int getVenta_id() {
        return Venta_id;
    }

    public void setVenta_id(int Venta_id) {
        this.Venta_id = Venta_id;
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

    public String getTipoItem() {
        return TipoItem;
    }

    public void setTipoItem(String TipoItem) {
        this.TipoItem = TipoItem;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int Cantidad) {
        this.Cantidad = Cantidad;
    }

    public double getPrecioUnitario() {
        return PrecioUnitario;
    }

    public void setPrecioUnitario(double PrecioUnitario) {
        this.PrecioUnitario = PrecioUnitario;
    }

    public double getSubtotal() {
        return Subtotal;
    }

    public void setSubtotal(double Subtotal) {
        this.Subtotal = Subtotal;
    }

    public String getNombreItem() {
        return NombreItem;
    }

    public void setNombreItem(String NombreItem) {
        this.NombreItem = NombreItem;
    }
}