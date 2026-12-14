package vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import componentes.JLabelGenerico;
import componentes.JtextFieldGenerico;

public class ReporteProduccionVista extends JDialog {

	private static final long serialVersionUID = 1L;
	private JtextFieldGenerico tfFechaDesde;
	private JtextFieldGenerico tfFechaHasta;
	private JButton btnImprimir;
	private JButton btnCancelar;

	public ReporteProduccionVista() {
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
	}

	public JtextFieldGenerico getTfFechaDesde() { return tfFechaDesde; }
	public JtextFieldGenerico getTfFechaHasta() { return tfFechaHasta; }
	public JButton getBtnImprimir() { return btnImprimir; }
	public JButton getBtnCancelar() { return btnCancelar; }
}
