package util;


import java.io.InputStream;
import java.util.List;
import java.util.Map;
import javax.swing.JDialog;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.swing.JRViewer;

public class GeneradorReporte<E> {

    public JDialog ventanaReporte;

    public void generarReporte(List<E> listaDetalles, Map<String, Object> parametros, String nombrePlantilla) {
        try {
            // 1. DIAGNÓSTICO: Verificar que la lista no esté vacía
            System.out.println("=== DIAGNÓSTICO JASPERREPORTS ===");
            System.out.println("Nombre de la plantilla: " + nombrePlantilla);
            System.out.println("Cantidad de elementos en la lista: " + (listaDetalles != null ? listaDetalles.size() : "NULL"));

            // 2. Cargar la plantilla .jrxml desde recursos
            String rutaResource = "/jasper/" + nombrePlantilla + ".jrxml";
            InputStream stream = getClass().getResourceAsStream(rutaResource);

            if (stream == null) {
                System.err.println("ERROR CRÍTICO: No se encontró el archivo .jrxml en la ruta: " + rutaResource);
                return;
            }
            System.out.println("Archivo .jrxml localizado con éxito.");

            // 3. Compilar el reporte en tiempo de ejecución
            JasperReport jasperReport = JasperCompileManager.compileReport(stream);

            // 4. Crear el origen de datos con la lista de Hibernate/Java
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(listaDetalles);

            // 5. Llenar el reporte con parámetros y datos
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, dataSource);

            // 6. Crear la ventana contenedora Swing
            JRViewer viewer = new JRViewer(jasperPrint);
            ventanaReporte = new JDialog();
            ventanaReporte.setTitle("Vista Previa - " + nombrePlantilla);
            ventanaReporte.getContentPane().add(viewer);
            ventanaReporte.setSize(900, 600);
            ventanaReporte.setLocationRelativeTo(null);
            ventanaReporte.setModal(true); // Hace que la ventana resalte al frente
            
            System.out.println("Reporte generado correctamente. Abriendo ventana...");

        } catch (Exception e) {
            System.err.println("Excepción al generar el reporte:");
            e.printStackTrace();
        }
    }
}