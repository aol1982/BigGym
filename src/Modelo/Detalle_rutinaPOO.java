
package Modelo;

public class Detalle_rutinaPOO {

    private int DetalleRutina_id;
    private int Rutina_id;
    private int Ejercicio_id;
    private String DiaSemana;
    private int Series;
    private int Repeticiones;
    private Double Peso;
    private Integer TiempoDescanso;
    private String Observaciones;

    private String RutinaNombre;
    private String EjercicioNombre;
    private String GrupoMuscular;

    public int getDetalleRutina_id() {
        return DetalleRutina_id;
    }

    public void setDetalleRutina_id(int DetalleRutina_id) {
        this.DetalleRutina_id = DetalleRutina_id;
    }

    public int getRutina_id() {
        return Rutina_id;
    }

    public void setRutina_id(int Rutina_id) {
        this.Rutina_id = Rutina_id;
    }

    public int getEjercicio_id() {
        return Ejercicio_id;
    }

    public void setEjercicio_id(int Ejercicio_id) {
        this.Ejercicio_id = Ejercicio_id;
    }

    public String getDiaSemana() {
        return DiaSemana;
    }

    public void setDiaSemana(String DiaSemana) {
        this.DiaSemana = DiaSemana;
    }

    public int getSeries() {
        return Series;
    }

    public void setSeries(int Series) {
        this.Series = Series;
    }

    public int getRepeticiones() {
        return Repeticiones;
    }

    public void setRepeticiones(int Repeticiones) {
        this.Repeticiones = Repeticiones;
    }

    public Double getPeso() {
        return Peso;
    }

    public void setPeso(Double Peso) {
        this.Peso = Peso;
    }

    public Integer getTiempoDescanso() {
        return TiempoDescanso;
    }

    public void setTiempoDescanso(Integer TiempoDescanso) {
        this.TiempoDescanso = TiempoDescanso;
    }

    public String getObservaciones() {
        return Observaciones;
    }

    public void setObservaciones(String Observaciones) {
        this.Observaciones = Observaciones;
    }

    public String getRutinaNombre() {
        return RutinaNombre;
    }

    public void setRutinaNombre(String RutinaNombre) {
        this.RutinaNombre = RutinaNombre;
    }

    public String getEjercicioNombre() {
        return EjercicioNombre;
    }

    public void setEjercicioNombre(String EjercicioNombre) {
        this.EjercicioNombre = EjercicioNombre;
    }

    public String getGrupoMuscular() {
        return GrupoMuscular;
    }

    public void setGrupoMuscular(String GrupoMuscular) {
        this.GrupoMuscular = GrupoMuscular;
    }
    
    

}
