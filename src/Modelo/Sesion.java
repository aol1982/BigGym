
package Modelo;

public class Sesion {
    
   private static int usuario_id;
    private static int rol_id;
    private static String usuario;
    private static Integer cliente_id;
    private static int caja_id;

    public static int getUsuario_id() {
        return usuario_id;
    }

    public static void setUsuario_id(int usuario_id) {
        Sesion.usuario_id = usuario_id;
    }

    public static int getRol_id() {
        return rol_id;
    }

    public static void setRol_id(int rol_id) {
        Sesion.rol_id = rol_id;
    }

    public static String getUsuario() {
        return usuario;
    }

    public static void setUsuario(String usuario) {
        Sesion.usuario = usuario;
    }

    public static Integer getCliente_id() {
        return cliente_id;
    }

    public static void setCliente_id(Integer cliente_id) {
        Sesion.cliente_id = cliente_id;
    }

    public static int getCaja_id() {
        return caja_id;
    }

    public static void setCaja_id(int caja_id) {
        Sesion.caja_id = caja_id;
    }

    
    
    
}
