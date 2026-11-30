package Modelo;

import java.sql.Timestamp;

public class MovimientosCajaPOO {

    private int Movimiento_id;
    private int Caja_id;
    private int Usuario_id;
    private String Tipo;
    private String Descripcion;
    private double Monto;
    private Timestamp FechaHora;
    private Integer Venta_id;
    private Integer PagoMembresia_id;
    private String Usuario;

    public int getMovimiento_id() {
        return Movimiento_id;
    }

    public void setMovimiento_id(int Movimiento_id) {
        this.Movimiento_id = Movimiento_id;
    }

    public int getCaja_id() {
        return Caja_id;
    }

    public void setCaja_id(int Caja_id) {
        this.Caja_id = Caja_id;
    }

    public int getUsuario_id() {
        return Usuario_id;
    }

    public void setUsuario_id(int Usuario_id) {
        this.Usuario_id = Usuario_id;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public double getMonto() {
        return Monto;
    }

    public void setMonto(double Monto) {
        this.Monto = Monto;
    }

    public Timestamp getFechaHora() {
        return FechaHora;
    }

    public void setFechaHora(Timestamp FechaHora) {
        this.FechaHora = FechaHora;
    }

    public Integer getVenta_id() {
        return Venta_id;
    }

    public void setVenta_id(Integer Venta_id) {
        this.Venta_id = Venta_id;
    }

    public Integer getPagoMembresia_id() {
        return PagoMembresia_id;
    }

    public void setPagoMembresia_id(Integer PagoMembresia_id) {
        this.PagoMembresia_id = PagoMembresia_id;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String Usuario) {
        this.Usuario = Usuario;
    }
}