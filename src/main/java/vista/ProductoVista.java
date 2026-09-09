package vista;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.JCheckBox;
import javax.swing.JDialog;

import componentes.JDialogGenerico;
import componentes.JLabelGenerico;
import componentes.JtextFieldGenerico;
import controlador.ProductoController;

public class ProductoVista extends JDialogGenerico {

	private static final long serialVersionUID = 1L;

	private JtextFieldGenerico tfNombreProducto;
	private JtextFieldGenerico tfTipoProducto;
	private JtextFieldGenerico tfDescripcion;
	private JCheckBox chEstado;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProductoVista dialog = new ProductoVista();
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
		new ProductoController(this);
	}

	public ProductoVista() {
		getPanelFormulario().setBounds(10, 101, 496, 572);
		setTitle("Gestión de Productos");

		// Label y TextField Nombre Producto
		JLabelGenerico lblNombre = new JLabelGenerico((String) null);
		lblNombre.setText("Nombre:");
		lblNombre.setBounds(10, 30, 142, 25);
		getPanelFormulario().add(lblNombre);

		tfNombreProducto = new JtextFieldGenerico();
		tfNombreProducto.setBounds(143, 30, 343, 25);
		getPanelFormulario().add(tfNombreProducto);

		// Label y TextField Tipo Producto
		JLabelGenerico lblTipo = new JLabelGenerico((String) null);
		lblTipo.setText("Tipo:");
		lblTipo.setBounds(10, 74, 142, 25);
		getPanelFormulario().add(lblTipo);

		tfTipoProducto = new JtextFieldGenerico();
		tfTipoProducto.setBounds(143, 74, 343, 25);
		getPanelFormulario().add(tfTipoProducto);

		// Label y TextField Descripción
		JLabelGenerico lblDescripcion = new JLabelGenerico((String) null);
		lblDescripcion.setText("Descripción:");
		lblDescripcion.setBounds(10, 118, 142, 25);
		getPanelFormulario().add(lblDescripcion);

		tfDescripcion = new JtextFieldGenerico();
		tfDescripcion.setBounds(143, 118, 343, 25);
		getPanelFormulario().add(tfDescripcion);

		JLabelGenerico lblEstado = new JLabelGenerico((String) null);
		lblEstado.setText("Estado:");
		lblEstado.setBounds(10, 162, 142, 25);
		getPanelFormulario().add(lblEstado);

		chEstado = new JCheckBox("Activo");
		chEstado.setFont(new Font("Tahoma", Font.BOLD, 12));
		chEstado.setBounds(162, 165, 92, 20);
		getPanelFormulario().add(chEstado);
	}
	// --- GETTERS & SETTERS ---

	public JtextFieldGenerico getTfNombreProducto() {
		return tfNombreProducto;
	}

	public void setTfNombreProducto(JtextFieldGenerico tfNombreProducto) {
		this.tfNombreProducto = tfNombreProducto;
	}

	public JtextFieldGenerico getTfTipoProducto() {
		return tfTipoProducto;
	}

	public void setTfTipoProducto(JtextFieldGenerico tfTipoProducto) {
		this.tfTipoProducto = tfTipoProducto;
	}

	public JtextFieldGenerico getTfDescripcion() {
		return tfDescripcion;
	}

	public void setTfDescripcion(JtextFieldGenerico tfDescripcion) {
		this.tfDescripcion = tfDescripcion;
	}

	public JCheckBox getChEstado() {
		return chEstado;
	}

	public void setChEstado(JCheckBox chEstado) {
		this.chEstado = chEstado;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}