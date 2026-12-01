import java.io.File;
import net.sf.jasperreports.engine.JasperCompileManager;

/**
 * Compila todos los diseños .jrxml de src/reportes a archivos .jasper.
 * Se ejecuta con compilar.ps1 (no forma parte de la aplicación).
 */
public class CompilarReportes {

    public static void main(String[] args) throws Exception {
        File carpeta = new File(args.length > 0 ? args[0] : "src/reportes");
        File[] disenos = carpeta.listFiles((d, n) -> n.endsWith(".jrxml"));

        if (disenos == null || disenos.length == 0) {
            System.err.println("No se encontraron .jrxml en " + carpeta.getAbsolutePath());
            System.exit(1);
        }


        for (File jrxml : disenos) {
            String destino = jrxml.getPath().replace(".jrxml", ".jasper");
            JasperCompileManager.compileReportToFile(jrxml.getPath(), destino);
            System.out.println("Compilado: " + jrxml.getName() + " -> " + new File(destino).getName());
        }
    }
}
