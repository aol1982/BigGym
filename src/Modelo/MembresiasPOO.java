package Modelo;

import java.sql.Date;

public class MembresiasPOO {

    private int Membresia_id;
    private int Cliente_id;
    private int Plan_id;
    private Date FechaInicio;
    private Date FechaVencimiento;
    private double PrecioPagado;
    private String Estado;
    private String NombreCliente;
    private String NombrePlan;

    public int getMembresia_id() {
        return Membresia_id;
    }

    public void setMembresia_id(int Membresia_id) {
        this.Membresia_id = Membresia_id;
    }

    public int getCliente_id() {
        return Cliente_id;
    }

    public void setCliente_id(int Cliente_id) {
        this.Cliente_id = Cliente_id;
    }

    public int getPlan_id() {
        return Plan_id;
    }

    public void setPlan_id(int Plan_id) {
        this.Plan_id = Plan_id;
    }

    public Date getFechaInicio() {
        return FechaInicio;
    }

    public void setFechaInicio(Date FechaInicio) {
        this.FechaInicio = FechaInicio;
    }

    public Date getFechaVencimiento() {
        return FechaVencimiento;
    }

    public void setFechaVencimiento(Date FechaVencimiento) {
        this.FechaVencimiento = FechaVencimiento;
    }

    public double getPrecioPagado() {
        return PrecioPagado;
    }

    public void setPrecioPagado(double PrecioPagado) {
        this.PrecioPagado = PrecioPagado;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

    public String getNombreCliente() {
        return NombreCliente;
    }

    public void setNombreCliente(String NombreCliente) {
        this.NombreCliente = NombreCliente;
    }

    public String getNombrePlan() {
        return NombrePlan;
    }

    public void setNombrePlan(String NombrePlan) {
        this.NombrePlan = NombrePlan;
    }

}
