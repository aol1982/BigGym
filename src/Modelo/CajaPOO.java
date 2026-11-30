package Modelo;

import java.sql.Timestamp;

public class CajaPOO {

    private int Caja_id;
    private int Usuario_id;
    private Timestamp FechaApertura;
    private Timestamp FechaCierre;
    private double MontoInicial;
    private double MontoFinal;
    private String Estado;
    private String Observaciones;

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

    public Timestamp getFechaApertura() {
        return FechaApertura;
    }

    public void setFechaApertura(Timestamp FechaApertura) {
        this.FechaApertura = FechaApertura;
    }

    public Timestamp getFechaCierre() {
        return FechaCierre;
    }

    public void setFechaCierre(Timestamp FechaCierre) {
        this.FechaCierre = FechaCierre;
    }

    public double getMontoInicial() {
        return MontoInicial;
    }

    public void setMontoInicial(double MontoInicial) {
        this.MontoInicial = MontoInicial;
    }

    public double getMontoFinal() {
        return MontoFinal;
    }

    public void setMontoFinal(double MontoFinal) {
        this.MontoFinal = MontoFinal;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

    public String getObservaciones() {
        return Observaciones;
    }

    public void setObservaciones(String Observaciones) {
        this.Observaciones = Observaciones;
    }
}