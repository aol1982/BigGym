package Modelo;

public class PlanesMembresiaPOO {

    private int Plan_id;
    private String Nombre;
    private double Precio;
    private int DuracionDias;

    public int getPlan_id() {
        return Plan_id;
    }

    public void setPlan_id(int Plan_id) {
        this.Plan_id = Plan_id;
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

    public int getDuracionDias() {
        return DuracionDias;
    }

    public void setDuracionDias(int DuracionDias) {
        this.DuracionDias = DuracionDias;
    }

}
