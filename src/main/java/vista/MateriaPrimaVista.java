package vista;

import java.awt.EventQueue;
import javax.swing.JDialog;

import componentes.JDialogGenerico;
import componentes.JLabelGenerico;
import componentes.JtextFieldGenerico;
import controlador.MateriaPrimaController;

public class MateriaPrimaVista extends JDialogGenerico {

	private static final long serialVersionUID = 1L;

	private JtextFieldGenerico tfNombre;
	private JtextFieldGenerico tfDescripcion;
	private JtextFieldGenerico tfStockActual;
	private JtextFieldGenerico tfUnidadMedida;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MateriaPrimaVista dialog = new MateriaPrimaVista();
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
		new MateriaPrimaController(this);
	}

	public MateriaPrimaVista() {
		setTitle("Gestión de Materia Prima");

		// Label y TextField Nombre
		JLabelGenerico lblNombre = new JLabelGenerico((String) null);
		lblNombre.setText("Nombre:");
		lblNombre.setBounds(10, 30, 142, 25);
		getPanelFormulario().add(lblNombre);

		tfNombre = new JtextFieldGenerico();
		tfNombre.setBounds(162, 30, 343, 25);
		getPanelFormulario().add(tfNombre);

		// Label y TextField Descripción
		JLabelGenerico lblDescripcion = new JLabelGenerico((String) null);
		lblDescripcion.setText("Descripción:");
		lblDescripcion.setBounds(10, 74, 142, 25);
		getPanelFormulario().add(lblDescripcion);

		tfDescripcion = new JtextFieldGenerico();
		tfDescripcion.setBounds(162, 74, 343, 25);
		getPanelFormulario().add(tfDescripcion);

		// Label y TextField Stock Actual
		JLabelGenerico lblStockActual = new JLabelGenerico((String) null);
		lblStockActual.setText("Stock Actual:");
		lblStockActual.setBounds(10, 118, 142, 25);
		getPanelFormulario().add(lblStockActual);

		tfStockActual = new JtextFieldGenerico();
		tfStockActual.setBounds(162, 118, 343, 25);
		getPanelFormulario().add(tfStockActual);

		// Label y TextField Unidad de Medida
		JLabelGenerico lblUnidadMedida = new JLabelGenerico((String) null);
		lblUnidadMedida.setText("Unidad Medida:");
		lblUnidadMedida.setBounds(10, 162, 142, 25);
		getPanelFormulario().add(lblUnidadMedida);

		tfUnidadMedida = new JtextFieldGenerico();
		tfUnidadMedida.setBounds(162, 162, 343, 25);
		getPanelFormulario().add(tfUnidadMedida);
	}

	// --- GETTERS & SETTERS ---
	public JtextFieldGenerico getTfNombre() {
		return tfNombre;
	}

	public void setTfNombre(JtextFieldGenerico tfNombre) {
		this.tfNombre = tfNombre;
	}

	public JtextFieldGenerico getTfDescripcion() {
		return tfDescripcion;
	}

	public void setTfDescripcion(JtextFieldGenerico tfDescripcion) {
		this.tfDescripcion = tfDescripcion;
	}

	public JtextFieldGenerico getTfStockActual() {
		return tfStockActual;
	}

	public void setTfStockActual(JtextFieldGenerico tfStockActual) {
		this.tfStockActual = tfStockActual;
	}

	public JtextFieldGenerico getTfUnidadMedida() {
		return tfUnidadMedida;
	}

	public void setTfUnidadMedida(JtextFieldGenerico tfUnidadMedida) {
		this.tfUnidadMedida = tfUnidadMedida;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
