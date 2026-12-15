package vista;

import java.awt.Color;
import java.awt.Font;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import componentes.JLabelGenerico;
import componentes.JtextFieldGenerico;
import dao.ProduccionDAO;
import modelo.ProduccionModelo;
import util.GeneradorReporte;

public class ReporteProduccionVista extends JDialog {

	private static final long serialVersionUID = 1L;
	private JtextFieldGenerico tfFechaDesde;
	private JtextFieldGenerico tfFechaHasta;
	private JButton btnImprimir;
	private JButton btnCancelar;

	public ReporteProduccionVista() {
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		getContentPane().setBackground(new Color(230, 230, 250));
		setTitle("Informe de Producción por Fechas");
		setBounds(100, 100, 420, 230);
		setModal(true);
		setLocationRelativeTo(null);
		getContentPane().setLayout(null);

		JPanel panel = new JPanel();
		panel.setBounds(10, 11, 384, 35);
		getContentPane().add(panel);
		panel.setLayout(null);

		JLabelGenerico lblTitulo = new JLabelGenerico("Seleccione el Rango de Fechas");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(10, 5, 364, 25);
		panel.add(lblTitulo);

		JLabelGenerico lblDesde = new JLabelGenerico("Fecha Desde:");
		lblDesde.setBounds(30, 65, 100, 20);
		getContentPane().add(lblDesde);

		tfFechaDesde = new JtextFieldGenerico();
		tfFechaDesde.setBounds(140, 65, 200, 20);
		getContentPane().add(tfFechaDesde);

		JLabelGenerico lblHasta = new JLabelGenerico("Fecha Hasta:");
		lblHasta.setBounds(30, 100, 100, 20);
		getContentPane().add(lblHasta);

		tfFechaHasta = new JtextFieldGenerico();
		tfFechaHasta.setBounds(140, 100, 200, 20);
		getContentPane().add(tfFechaHasta);

		btnImprimir = new JButton("Imprimir");
		btnImprimir.setBounds(80, 145, 110, 30);
		getContentPane().add(btnImprimir);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(210, 145, 110, 30);
		getContentPane().add(btnCancelar);

		configurarEventos();
	}

	private void configurarEventos() {
		btnImprimir.addActionListener(e -> imprimirPorFechas());
		btnCancelar.addActionListener(e -> dispose());
	}

	private void imprimirPorFechas() {
		String desdeTexto = tfFechaDesde.getText().trim();
		String hastaTexto = tfFechaHasta.getText().trim();

		if (desdeTexto.isEmpty() || hastaTexto.isEmpty()) {
			JOptionPane.showMessageDialog(
					this,
					"Ingrese Fecha Desde y Fecha Hasta (dd/MM/yyyy).",
					"Aviso",
					JOptionPane.WARNING_MESSAGE
			);
			return;
		}

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate fechaDesde;
		LocalDate fechaHasta;

		try {
			fechaDesde = LocalDate.parse(desdeTexto, formatter);
			fechaHasta = LocalDate.parse(hastaTexto, formatter);
		} catch (DateTimeParseException ex) {
			JOptionPane.showMessageDialog(
					this,
					"Formato de fecha inválido. Use dd/MM/yyyy (ejemplo: 08/05/2026).",
					"Error",
					JOptionPane.ERROR_MESSAGE
			);
			return;
		}

		if (fechaHasta.isBefore(fechaDesde)) {
			JOptionPane.showMessageDialog(
					this,
					"La Fecha Hasta no puede ser menor que la Fecha Desde.",
					"Aviso",
					JOptionPane.WARNING_MESSAGE
			);
			return;
		}

		btnImprimir.setEnabled(false);
		try {
			ProduccionDAO dao = new ProduccionDAO();
			List<ProduccionModelo> todos = dao.buscarPorFiltro("");
			List<ProduccionModelo> filtrados = todos.stream()
					.filter(p -> p.getFechaProduccion() != null
							&& !p.getFechaProduccion().isBefore(fechaDesde)
							&& !p.getFechaProduccion().isAfter(fechaHasta))
					.collect(Collectors.toList());

			if (filtrados.isEmpty()) {
				JOptionPane.showMessageDialog(
						this,
						"No se encontraron registros de producción en ese rango de fechas.",
						"Información",
						JOptionPane.INFORMATION_MESSAGE
				);
				return;
			}

			Map<String, Object> parametros = new HashMap<>();
			parametros.put("USUARIO_ACTUAL", "AidaEscurra");

			dispose();

			GeneradorReporte<ProduccionModelo> generador = new GeneradorReporte<>();
			generador.generarReporte(filtrados, parametros, "ReporteProduccion");

			if (generador.ventanaReporte == null) {
				JOptionPane.showMessageDialog(
						null,
						"No se pudo abrir la ventana del reporte. Verifica ReporteProduccion.jrxml.",
						"Aviso",
						JOptionPane.WARNING_MESSAGE
				);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(
					null,
					"Error al generar el reporte: " + ex.getMessage(),
					"Error",
					JOptionPane.ERROR_MESSAGE
			);
		} finally {
			btnImprimir.setEnabled(true);
		}
	}

	public JtextFieldGenerico getTfFechaDesde() { return tfFechaDesde; }
	public JtextFieldGenerico getTfFechaHasta() { return tfFechaHasta; }
	public JButton getBtnImprimir() { return btnImprimir; }
	public JButton getBtnCancelar() { return btnCancelar; }
}