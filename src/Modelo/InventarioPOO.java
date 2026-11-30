package Modelo;

import java.sql.Timestamp;

public class InventarioPOO {

    private int Inventario_id;
    private int Producto_id;
    private int Existencias;
    private int StockMinimo;
    private Integer StockMaximo;
    private Timestamp FechaActualizacion;
    private String ProveedorNombre;
    
    private String CategoriaNombre;
       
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
    
    
    

    public int getInventario_id() {
        return Inventario_id;
    }

    public void setInventario_id(int Inventario_id) {
        this.Inventario_id = Inventario_id;
    }

    public int getProducto_id() {
        return Producto_id;
    }

    public void setProducto_id(int Producto_id) {
        this.Producto_id = Producto_id;
    }

    public int getExistencias() {
        return Existencias;
    }

    public void setExistencias(int Existencias) {
        this.Existencias = Existencias;
    }

    public int getStockMinimo() {
        return StockMinimo;
    }

    public void setStockMinimo(int StockMinimo) {
        this.StockMinimo = StockMinimo;
    }

    public Integer getStockMaximo() {
        return StockMaximo;
    }

    public void setStockMaximo(Integer StockMaximo) {
        this.StockMaximo = StockMaximo;
    }

    public Timestamp getFechaActualizacion() {
        return FechaActualizacion;
    }

    public void setFechaActualizacion(Timestamp FechaActualizacion) {
        this.FechaActualizacion = FechaActualizacion;
    }

}
