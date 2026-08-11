package vista;

import java.awt.EventQueue;
import javax.swing.JComboBox;
import javax.swing.JDialog;

import componentes.JDialogGenerico;
import componentes.JLabelGenerico;
import componentes.JtextFieldGenerico;
import controlador.ProduccionController;
import modelo.FuncionarioModelo;
import modelo.ProductoModelo;

public class ProduccionVista extends JDialogGenerico {

	private static final long serialVersionUID = 1L;

	private JComboBox<FuncionarioModelo> cbFuncionario;
	private JComboBox<ProductoModelo> cbProducto;
	private JtextFieldGenerico tfCantidad;
	private JtextFieldGenerico tfFecha;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProduccionVista dialog = new ProduccionVista();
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
		new ProduccionController(this);
	}

	public ProduccionVista() {
		setTitle("Gestión de Producción");

		// Label y Combo Funcionario
		JLabelGenerico lblFuncionario = new JLabelGenerico((String) null);
		lblFuncionario.setText("Funcionario:");
		lblFuncionario.setBounds(10, 30, 142, 25);
		getPanelFormulario().add(lblFuncionario);

		cbFuncionario = new JComboBox<>();
		cbFuncionario.setBounds(162, 30, 343, 25);
		getPanelFormulario().add(cbFuncionario);

		// Label y Combo Producto
		JLabelGenerico lblProducto = new JLabelGenerico((String) null);
		lblProducto.setText("Producto:");
		lblProducto.setBounds(10, 74, 142, 25);
		getPanelFormulario().add(lblProducto);

		cbProducto = new JComboBox<>();
		cbProducto.setBounds(162, 74, 343, 25);
		getPanelFormulario().add(cbProducto);

		// Label y TextField Cantidad
		JLabelGenerico lblCantidad = new JLabelGenerico((String) null);
		lblCantidad.setText("Cantidad Producida:");
		lblCantidad.setBounds(10, 118, 142, 25);
		getPanelFormulario().add(lblCantidad);

		tfCantidad = new JtextFieldGenerico();
		tfCantidad.setBounds(162, 118, 343, 25);
		getPanelFormulario().add(tfCantidad);

		// Label y TextField Fecha (YYYY-MM-DD)
		JLabelGenerico lblFecha = new JLabelGenerico((String) null);
		lblFecha.setText("Fecha: ");
		lblFecha.setBounds(10, 162, 142, 25);
		getPanelFormulario().add(lblFecha);

		tfFecha = new JtextFieldGenerico();
		tfFecha.setBounds(162, 162, 343, 25);
		getPanelFormulario().add(tfFecha);
	}
	// --- GETTERS & SETTERS ---

	public JComboBox<FuncionarioModelo> getCbFuncionario() {
		return cbFuncionario;
	}

	public void setCbFuncionario(JComboBox<FuncionarioModelo> cbFuncionario) {
		this.cbFuncionario = cbFuncionario;
	}

	public JComboBox<ProductoModelo> getCbProducto() {
		return cbProducto;
	}

	public void setCbProducto(JComboBox<ProductoModelo> cbProducto) {
		this.cbProducto = cbProducto;
	}

	public JtextFieldGenerico getTfCantidad() {
		return tfCantidad;
	}

	public void setTfCantidad(JtextFieldGenerico tfCantidad) {
		this.tfCantidad = tfCantidad;
	}

	public JtextFieldGenerico getTfFecha() {
		return tfFecha;
	}

	public void setTfFecha(JtextFieldGenerico tfFecha) {
		this.tfFecha = tfFecha;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}