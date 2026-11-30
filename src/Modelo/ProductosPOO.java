package Modelo;

public class ProductosPOO {

    private int Producto_id;
    private String Codigo;
    private String Nombre;
    private int Categoria_id;
    private Integer Proveedor_id;
    private double PrecioCompra;
    private double PrecioVenta;
    private String Descripcion;
    private String Estado;
    private int Existencias;
    private String ProveedorNombre;
    private String CategoriaNombre;

    public int getProducto_id() {
        return Producto_id;
    }

    public void setProducto_id(int Producto_id) {
        this.Producto_id = Producto_id;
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

    public int getCategoria_id() {
        return Categoria_id;
    }

    public void setCategoria_id(int Categoria_id) {
        this.Categoria_id = Categoria_id;
    }

    public Integer getProveedor_id() {
        return Proveedor_id;
    }

    public void setProveedor_id(Integer Proveedor_id) {
        this.Proveedor_id = Proveedor_id;
    }

    public double getPrecioCompra() {
        return PrecioCompra;
    }

    public void setPrecioCompra(double PrecioCompra) {
        this.PrecioCompra = PrecioCompra;
    }

    public double getPrecioVenta() {
        return PrecioVenta;
    }

    public void setPrecioVenta(double PrecioVenta) {
        this.PrecioVenta = PrecioVenta;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

    public int getExistencias() {
        return Existencias;
    }

    public void setExistencias(int Existencias) {
        this.Existencias = Existencias;
    }

    public String getProveedorNombre() {
        return ProveedorNombre;
    }

    public void setProveedorNombre(String ProveedorNombre) {
        this.ProveedorNombre = ProveedorNombre;
    }

    public String getCategoriaNombre() {
        return CategoriaNombre;
    }

    public void setCategoriaNombre(String CategoriaNombre) {
        this.CategoriaNombre = CategoriaNombre;
    }
}