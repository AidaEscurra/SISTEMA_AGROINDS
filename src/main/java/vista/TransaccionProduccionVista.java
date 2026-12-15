package vista;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import componentes.JButtonABM;
import componentes.JLabelGenerico;
import componentes.JtextFieldGenerico;
import controlador.TransaccionProduccionController;
import util.FechaUtil;

public class TransaccionProduccionVista extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTable table;
	private JtextFieldGenerico tfCodigo;
	private JFormattedTextField tfFecha;

	// Sección Funcionario / Producto a fabricar
	private JtextFieldGenerico tfCiFuncionario;
	private JtextFieldGenerico tfNombreFuncionario;
	private JButton btnBuscarFuncionario;
	private JtextFieldGenerico tfCodigoProducto;
	private JtextFieldGenerico tfProducto;
	private JButton btnBuscarProducto;
	private JtextFieldGenerico tfCantidadProducida;

	// Sección Materia Prima (Insumos)
	private JtextFieldGenerico tfCodigoMateriaPrima;
	private JtextFieldGenerico tfMateriaPrima;
	private JButton btnBuscarMateriaPrima;
	private JtextFieldGenerico tfCantidadUsada;
	private JButton btnAgregarInsumo;

	// Acciones finales
	private JButtonABM btnbmCancelar;
	private JButtonABM btnbmFinalizar;
	private JLabel lblTotalInsumos;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TransaccionProduccionVista dialog = new TransaccionProduccionVista();
					dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
					dialog.setController();
					dialog.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	private void setController() {
		new TransaccionProduccionController(this);
	}

	/**
	 * Create the dialog.
	 */
	public TransaccionProduccionVista() {
		setTitle("Registro de Producción Transaccional");
		setBounds(100, 100, 1080, 720);
		getContentPane().setLayout(null);

		JLabelGenerico lblCodigo = new JLabelGenerico((String) null);
		lblCodigo.setText("Código:");
		lblCodigo.setBounds(24, 21, 70, 22);
		getContentPane().add(lblCodigo);

		tfCodigo = new JtextFieldGenerico();
		tfCodigo.setEditable(false);
		tfCodigo.setBounds(80, 20, 112, 23);
		getContentPane().add(tfCodigo);

		JLabelGenerico lblFecha = new JLabelGenerico((String) null);
		lblFecha.setText("Fecha y Hora:");
		lblFecha.setBounds(779, 21, 97, 22);
		getContentPane().add(lblFecha);

		tfFecha = new JFormattedTextField(FechaUtil.getFormatoFechaHora());
		tfFecha.setBounds(886, 21, 112, 23);
		getContentPane().add(tfFecha);

		JLabelGenerico lblCiFuncionario = new JLabelGenerico((String) null);
		lblCiFuncionario.setText("C.I. Funcionario:");
		lblCiFuncionario.setBounds(24, 60, 134, 22);
		getContentPane().add(lblCiFuncionario);

		tfCiFuncionario = new JtextFieldGenerico();
		tfCiFuncionario.setBounds(24, 85, 150, 23);
		getContentPane().add(tfCiFuncionario);

		JLabelGenerico lblNombreFuncionario = new JLabelGenerico((String) null);
		lblNombreFuncionario.setText("Funcionario Responsable:");
		lblNombreFuncionario.setBounds(190, 60, 180, 22);
		getContentPane().add(lblNombreFuncionario);

		tfNombreFuncionario = new JtextFieldGenerico();
		tfNombreFuncionario.setEditable(false);
		tfNombreFuncionario.setBounds(190, 85, 230, 23);
		getContentPane().add(tfNombreFuncionario);

		btnBuscarFuncionario = new JButton("Buscar");
		btnBuscarFuncionario.setBounds(430, 85, 89, 23);
		getContentPane().add(btnBuscarFuncionario);

		JLabelGenerico lblCodProducto = new JLabelGenerico((String) null);
		lblCodProducto.setText("Cód. Producto:");
		lblCodProducto.setBounds(534, 60, 100, 22);
		getContentPane().add(lblCodProducto);

		tfCodigoProducto = new JtextFieldGenerico();
		tfCodigoProducto.setBounds(534, 85, 100, 23);
		getContentPane().add(tfCodigoProducto);

		JLabelGenerico lblProducto = new JLabelGenerico((String) null);
		lblProducto.setText("Producto a Fabricar:");
		lblProducto.setBounds(644, 60, 150, 22);
		getContentPane().add(lblProducto);

		tfProducto = new JtextFieldGenerico();
		tfProducto.setEditable(false);
		tfProducto.setBounds(644, 85, 210, 23);
		getContentPane().add(tfProducto);

		btnBuscarProducto = new JButton("Buscar");
		btnBuscarProducto.setBounds(860, 85, 75, 23);
		getContentPane().add(btnBuscarProducto);

		JLabelGenerico lblCantProd = new JLabelGenerico((String) null);
		lblCantProd.setText("Cant. Fabricar:");
		lblCantProd.setBounds(945, 60, 100, 22);
		getContentPane().add(lblCantProd);

		tfCantidadProducida = new JtextFieldGenerico();
		tfCantidadProducida.setBounds(945, 85, 95, 23);
		getContentPane().add(tfCantidadProducida);

		JSeparator separator = new JSeparator();
		separator.setBounds(10, 125, 1046, 2);
		getContentPane().add(separator);

		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 131, 1046, 2);
		getContentPane().add(separator_1);

		JLabelGenerico lblCodMP = new JLabelGenerico((String) null);
		lblCodMP.setText("Código Mat. Prima");
		lblCodMP.setBounds(10, 142, 134, 22);
		getContentPane().add(lblCodMP);

		tfCodigoMateriaPrima = new JtextFieldGenerico();
		tfCodigoMateriaPrima.setBounds(10, 165, 180, 23);
		getContentPane().add(tfCodigoMateriaPrima);

		JLabelGenerico lblDescMP = new JLabelGenerico((String) null);
		lblDescMP.setText("Descripción de Materia Prima");
		lblDescMP.setBounds(200, 142, 217, 22);
		getContentPane().add(lblDescMP);

		tfMateriaPrima = new JtextFieldGenerico();
		tfMateriaPrima.setEditable(false);
		tfMateriaPrima.setBounds(200, 165, 380, 23);
		getContentPane().add(tfMateriaPrima);

		btnBuscarMateriaPrima = new JButton("Buscar");
		btnBuscarMateriaPrima.setBounds(590, 165, 80, 23);
		getContentPane().add(btnBuscarMateriaPrima);

		JLabelGenerico lblCantUsada = new JLabelGenerico((String) null);
		lblCantUsada.setText("Cant. Usada:");
		lblCantUsada.setBounds(680, 142, 90, 22);
		getContentPane().add(lblCantUsada);

		tfCantidadUsada = new JtextFieldGenerico();
		tfCantidadUsada.setBounds(680, 165, 90, 23);
		getContentPane().add(tfCantidadUsada);

		btnAgregarInsumo = new JButton("Agregar Insumo");
		btnAgregarInsumo.setBounds(780, 165, 130, 23);
		getContentPane().add(btnAgregarInsumo);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 204, 1046, 362);
		getContentPane().add(scrollPane);

		table = new JTable();
		scrollPane.setViewportView(table);

		btnbmCancelar = new JButtonABM();
		btnbmCancelar.setText("Cancelar");
		btnbmCancelar.setBounds(10, 576, 97, 76);
		getContentPane().add(btnbmCancelar);

		btnbmFinalizar = new JButtonABM();
		btnbmFinalizar.setText("Guardar");
		btnbmFinalizar.setBounds(151, 576, 97, 76);
		getContentPane().add(btnbmFinalizar);

		lblTotalInsumos = new JLabel("Cantidad de Insumos: 0");
		lblTotalInsumos.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTotalInsumos.setFont(new Font("Arial", Font.BOLD, 28));
		lblTotalInsumos.setBounds(648, 576, 408, 76);
		getContentPane().add(lblTotalInsumos);
		
		
	}

	public JTable getTable() {
		return table;
	}

	public JtextFieldGenerico getTfCodigo() {
		return tfCodigo;
	}

	public JFormattedTextField getTfFecha() {
		return tfFecha;
	}

	public JtextFieldGenerico getTfCiFuncionario() {
		return tfCiFuncionario;
	}

	public JtextFieldGenerico getTfNombreFuncionario() {
		return tfNombreFuncionario;
	}

	public JButton getBtnBuscarFuncionario() {
		return btnBuscarFuncionario;
	}

	public JtextFieldGenerico getTfCodigoProducto() {
		return tfCodigoProducto;
	}

	public JtextFieldGenerico getTfProducto() {
		return tfProducto;
	}

	public JButton getBtnBuscarProducto() {
		return btnBuscarProducto;
	}

	public JtextFieldGenerico getTfCantidadProducida() {
		return tfCantidadProducida;
	}

	public JtextFieldGenerico getTfCodigoMateriaPrima() {
		return tfCodigoMateriaPrima;
	}

	public JtextFieldGenerico getTfMateriaPrima() {
		return tfMateriaPrima;
	}

	public JButton getBtnBuscarMateriaPrima() {
		return btnBuscarMateriaPrima;
	}

	public JtextFieldGenerico getTfCantidadUsada() {
		return tfCantidadUsada;
	}

	public JButton getBtnAgregarInsumo() {
		return btnAgregarInsumo;
	}

	public JButtonABM getBtnbmCancelar() {
		return btnbmCancelar;
	}

	public JButtonABM getBtnbmFinalizar() {
		return btnbmFinalizar;
	}

	public JLabel getLblTotalInsumos() {
		return lblTotalInsumos;
	}
}
