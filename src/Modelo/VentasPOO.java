
package Modelo;

import java.sql.Date;
import java.sql.Timestamp;

public class VentasPOO {

    private int Venta_id;
    private Integer Cliente_id;
    private int Usuario_id;
    private int Caja_id;
    private java.sql.Timestamp Fecha;
    private double Subtotal;
    private double Impuesto;
    private double Descuento;
    private double Total;
    private String TipoPago;
    private String Estado;

    public int getVenta_id() {
        return Venta_id;
    }

    public void setVenta_id(int Venta_id) {
        this.Venta_id = Venta_id;
    }

    public Integer getCliente_id() {
        return Cliente_id;
    }

    public void setCliente_id(Integer Cliente_id) {
        this.Cliente_id = Cliente_id;
    }

    public int getUsuario_id() {
        return Usuario_id;
    }

    public void setUsuario_id(int Usuario_id) {
        this.Usuario_id = Usuario_id;
    }

    public int getCaja_id() {
        return Caja_id;
    }

    public void setCaja_id(int Caja_id) {
        this.Caja_id = Caja_id;
    }

    public Timestamp getFecha() {
        return Fecha;
    }

    public void setFecha(Timestamp Fecha) {
        this.Fecha = Fecha;
    }

    public double getSubtotal() {
        return Subtotal;
    }

    public void setSubtotal(double Subtotal) {
        this.Subtotal = Subtotal;
    }

    public double getImpuesto() {
        return Impuesto;
    }

    public void setImpuesto(double Impuesto) {
        this.Impuesto = Impuesto;
    }

    public double getDescuento() {
        return Descuento;
    }

    public void setDescuento(double Descuento) {
        this.Descuento = Descuento;
    }

    public double getTotal() {
        return Total;
    }

    public void setTotal(double Total) {
        this.Total = Total;
    }

    public String getTipoPago() {
        return TipoPago;
    }

    public void setTipoPago(String TipoPago) {
        this.TipoPago = TipoPago;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

}
