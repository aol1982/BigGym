
package Modelo;

import java.sql.Date;
import java.sql.Timestamp;

public class RutinasPOO {

private int Rutina_id;
private int Cliente_id;
private int Entrenador_id;
private String Nombre;
private String Objetivo;
private String DiasEntrenamiento;
private java.sql.Date FechaCreacion;
private java.sql.Date FechaFinalizacion;
private String Observaciones;
private String Estado;

    public int getRutina_id() {
        return Rutina_id;
    }

    public void setRutina_id(int Rutina_id) {
        this.Rutina_id = Rutina_id;
    }

    public int getCliente_id() {
        return Cliente_id;
    }

    public void setCliente_id(int Cliente_id) {
        this.Cliente_id = Cliente_id;
    }

    public int getEntrenador_id() {
        return Entrenador_id;
    }

    public void setEntrenador_id(int Entrenador_id) {
        this.Entrenador_id = Entrenador_id;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getObjetivo() {
        return Objetivo;
    }

    public void setObjetivo(String Objetivo) {
        this.Objetivo = Objetivo;
    }

    public String getDiasEntrenamiento() {
        return DiasEntrenamiento;
    }

    public void setDiasEntrenamiento(String DiasEntrenamiento) {
        this.DiasEntrenamiento = DiasEntrenamiento;
    }

    public Date getFechaCreacion() {
        return FechaCreacion;
    }

    public void setFechaCreacion(Date FechaCreacion) {
        this.FechaCreacion = FechaCreacion;
    }

    public Date getFechaFinalizacion() {
        return FechaFinalizacion;
    }

    public void setFechaFinalizacion(Date FechaFinalizacion) {
        this.FechaFinalizacion = FechaFinalizacion;
    }

    public String getObservaciones() {
        return Observaciones;
    }

    public void setObservaciones(String Observaciones) {
        this.Observaciones = Observaciones;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

    

    

}
