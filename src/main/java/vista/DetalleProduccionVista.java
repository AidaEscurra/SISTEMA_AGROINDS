package vista;

import java.awt.EventQueue;
import javax.swing.JComboBox;
import javax.swing.JDialog;

import componentes.JDialogGenerico;
import componentes.JLabelGenerico;
import componentes.JtextFieldGenerico;
import controlador.DetalleProduccionController;
import modelo.MateriaPrimaModelo;
import modelo.ProduccionModelo;

public class DetalleProduccionVista extends JDialogGenerico {

	private static final long serialVersionUID = 1L;

	private JComboBox<ProduccionModelo> cbProduccion;
	private JComboBox<MateriaPrimaModelo> cbMateriaPrima;
	private JtextFieldGenerico tfCantidadUtilizada;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DetalleProduccionVista dialog = new DetalleProduccionVista();
					dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
					dialog.setControlador();
					dialog.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void setControlador() {
		new DetalleProduccionController(this);
	}

	public DetalleProduccionVista() {
		setTitle("Gestión de Insumos / Detalle de Producción");

		// Label y Combo Producción
		JLabelGenerico lblProduccion = new JLabelGenerico((String) null);
		lblProduccion.setText("Producción (ID/Producto):");
		lblProduccion.setBounds(10, 30, 150, 25);
		getPanelFormulario().add(lblProduccion);

		cbProduccion = new JComboBox<>();
		cbProduccion.setBounds(162, 30, 343, 25);
		getPanelFormulario().add(cbProduccion);

		// Label y Combo Materia Prima
		JLabelGenerico lblMateriaPrima = new JLabelGenerico((String) null);
		lblMateriaPrima.setText("Materia Prima:");
		lblMateriaPrima.setBounds(10, 74, 150, 25);
		getPanelFormulario().add(lblMateriaPrima);

		cbMateriaPrima = new JComboBox<>();
		cbMateriaPrima.setBounds(162, 74, 343, 25);
		getPanelFormulario().add(cbMateriaPrima);

		// Label y TextField Cantidad Utilizada
		JLabelGenerico lblCantidad = new JLabelGenerico((String) null);
		lblCantidad.setText("Cantidad Utilizada:");
		lblCantidad.setBounds(10, 118, 150, 25);
		getPanelFormulario().add(lblCantidad);

		tfCantidadUtilizada = new JtextFieldGenerico();
		tfCantidadUtilizada.setBounds(162, 118, 343, 25);
		getPanelFormulario().add(tfCantidadUtilizada);
	}

	// --- GETTERS & SETTERS ---
	public JComboBox<ProduccionModelo> getCbProduccion() {
		return cbProduccion;
	}

	public void setCbProduccion(JComboBox<ProduccionModelo> cbProduccion) {
		this.cbProduccion = cbProduccion;
	}

	public JComboBox<MateriaPrimaModelo> getCbMateriaPrima() {
		return cbMateriaPrima;
	}

	public void setCbMateriaPrima(JComboBox<MateriaPrimaModelo> cbMateriaPrima) {
		this.cbMateriaPrima = cbMateriaPrima;
	}

	public JtextFieldGenerico getTfCantidadUtilizada() {
		return tfCantidadUtilizada;
	}

	public void setTfCantidadUtilizada(JtextFieldGenerico tfCantidadUtilizada) {
		this.tfCantidadUtilizada = tfCantidadUtilizada;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}