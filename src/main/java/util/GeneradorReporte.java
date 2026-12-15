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
        String rutaResource = "/jasper/" + nombrePlantilla + ".jrxml";

        try (InputStream stream = getClass().getResourceAsStream(rutaResource)) {
            System.out.println("=== DIAGNÓSTICO JASPERREPORTS ===");
            System.out.println("Nombre de la plantilla: " + nombrePlantilla);
            System.out.println("Cantidad de elementos en la lista: " + (listaDetalles != null ? listaDetalles.size() : 0));

            if (stream == null) {
                System.err.println("ERROR CRÍTICO: No se encontró el archivo .jrxml en la ruta: " + rutaResource);
                return;
            }
            System.out.println("Archivo .jrxml localizado con éxito.");

            JasperReport jasperReport = JasperCompileManager.compileReport(stream);
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(listaDetalles);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, dataSource);

            JRViewer viewer = new JRViewer(jasperPrint);
            ventanaReporte = new JDialog();
            ventanaReporte.setTitle("Vista Previa - " + nombrePlantilla);
            ventanaReporte.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            ventanaReporte.getContentPane().add(viewer);
            ventanaReporte.setSize(900, 600);
            ventanaReporte.setLocationRelativeTo(null);
            ventanaReporte.setModal(true);

            System.out.println("Reporte generado correctamente. Abriendo ventana...");
            ventanaReporte.setVisible(true);

        } catch (Exception e) {
            System.err.println("Excepción al generar el reporte:");
            e.printStackTrace();
        }
    }
}