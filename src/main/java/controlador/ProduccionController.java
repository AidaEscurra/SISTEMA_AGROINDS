package controlador;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

import javax.swing.JOptionPane;

import dao.FuncionarioDAO;
import dao.ProduccionDAO;
import dao.ProductoDAO;
import interfaces.InterfaceABM;
import modelo.FuncionarioModelo;
import modelo.ProduccionModelo;
import modelo.ProductoModelo;
import tablas.ModeloTablaProduccion;
import vista.ProduccionVista;

public class ProduccionController implements InterfaceABM {

	private ProduccionVista vista;
	private ProduccionModelo produccion;
	private ProduccionDAO dao;
	private FuncionarioDAO funcionarioDao;
	private ProductoDAO productoDao;

	private List<ProduccionModelo> producciones;
	private ModeloTablaProduccion tabla;

	public ProduccionController(ProduccionVista vista) {
		super();
		this.vista = vista;
		this.vista.setInterfaceABM(this);
		this.dao = new ProduccionDAO();
		this.funcionarioDao = new FuncionarioDAO();
		this.productoDao = new ProductoDAO();
		this.tabla = new ModeloTablaProduccion();

		this.vista.getTabla().setModel(tabla);
		cargarCombos();
		estadoInicial();
		cargarTabla("");
		setAcciones();
	}

	private void cargarCombos() {

		this.vista.getCbFuncionario().removeAllItems();
		List<FuncionarioModelo> funcionarios = funcionarioDao.buscarPorFiltro("");
		for (FuncionarioModelo f : funcionarios) {
			this.vista.getCbFuncionario().addItem(f);
		}

		this.vista.getCbProducto().removeAllItems();
		List<ProductoModelo> productos = productoDao.buscarPorFiltro("");
		for (ProductoModelo p : productos) {
			this.vista.getCbProducto().addItem(p);
		}

		// Dejar selección limpia al inicio
		this.vista.getCbFuncionario().setSelectedIndex(-1);
		this.vista.getCbProducto().setSelectedIndex(-1);

	}

	private void setAcciones() {
		this.vista.getTabla().addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					seleccionarRegistro();
				}
			}
		});
	}

	@SuppressWarnings("unchecked")
	private void cargarTabla(String filtro) {
		producciones = (List<ProduccionModelo>) dao.buscarPorFiltro(filtro);
		tabla.setLista(producciones);
	}

	private void estadoInicial() {
		this.vista.getBtnNuevo().setEnabled(true);
		this.vista.getBtnEditar().setEnabled(false);
		this.vista.getBtnEliminar().setEnabled(false);
		this.vista.getBtnCancelar().setEnabled(true);
		this.vista.getBtnGuardar().setEnabled(false);

		habilarCampos(false);
		limpiarCampos();
		produccion = null;
	}

	@Override
	public void nuevo() {
		this.vista.getBtnNuevo().setEnabled(false);
		this.vista.getBtnEditar().setEnabled(false);
		this.vista.getBtnEliminar().setEnabled(false);
		this.vista.getBtnCancelar().setEnabled(true);
		this.vista.getBtnGuardar().setEnabled(true);

		habilarCampos(true);
		limpiarCampos();

		this.vista.getTfFecha().setText(LocalDate.now().toString());
		produccion = new ProduccionModelo();
	}

	private void seleccionarRegistro() {
		int fila = this.vista.getTabla().getSelectedRow();
		if (fila < 0)
			return;

		produccion = producciones.get(fila);

		if (produccion.getFuncionario() != null) {
			this.vista.getCbFuncionario().setSelectedItem(produccion.getFuncionario());
		}
		if (produccion.getProducto() != null) {
			this.vista.getCbProducto().setSelectedItem(produccion.getProducto());
		}
		this.vista.getTfCantidad().setText(String.valueOf(produccion.getCantidadProducida()));
		this.vista.getTfFecha().setText(produccion.getFechaProduccion().toString());

		this.vista.getBtnNuevo().setEnabled(false);
		this.vista.getBtnEditar().setEnabled(true);
		this.vista.getBtnEliminar().setEnabled(true);
		this.vista.getBtnGuardar().setEnabled(false);
	}

	@Override
	public void editar() {
		habilarCampos(true);

		this.vista.getBtnNuevo().setEnabled(false);
		this.vista.getBtnEditar().setEnabled(false);
		this.vista.getBtnGuardar().setEnabled(true);
		this.vista.getBtnEliminar().setEnabled(false);
	}

	@Override
	public void guardar() {
		if (this.vista.getCbFuncionario().getSelectedItem() == null) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar un funcionario");
			return;
		}
		if (this.vista.getCbProducto().getSelectedItem() == null) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar un producto");
			return;
		}
		if (this.vista.getTfCantidad().getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "La cantidad producida es obligatoria");
			return;
		}

		double cantidad;
		LocalDate fecha;
		try {
			cantidad = Double.parseDouble(this.vista.getTfCantidad().getText().trim());
			fecha = LocalDate.parse(this.vista.getTfFecha().getText().trim());
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Verifique los formatos numéricos y de fecha (AAAA-MM-DD)");
			return;
		}

		produccion.setFuncionario((FuncionarioModelo) this.vista.getCbFuncionario().getSelectedItem());
		produccion.setProducto((ProductoModelo) this.vista.getCbProducto().getSelectedItem());
		produccion.setCantidadProducida(cantidad);
		produccion.setFechaProduccion(fecha);

		try {
			dao.guardar(produccion);
			cargarTabla("");
			estadoInicial();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error al guardar la producción: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void eliminar() {
		if (produccion == null)
			return;

		int confirmacion = JOptionPane.showConfirmDialog(null,
				"¿Estás seguro de que deseas eliminar el registro de producción ID " + produccion.getIdProduccion()
						+ "?",
				"Atención", JOptionPane.YES_NO_OPTION);

		if (confirmacion == JOptionPane.YES_OPTION) {
			try {
				dao.eliminar(produccion);
				estadoInicial();
				cargarTabla("");
			} catch (Exception e) {
				JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
				e.printStackTrace();
			}
		}
	}

	@Override
	public void cancelar() {
		if (produccion == null) {
			this.vista.dispose();
		} else {
			estadoInicial();
		}
	}

	@Override
	public void buscar() {
		cargarTabla(vista.getTfBuscador().getText());
	}

	private void habilarCampos(boolean estado) {
		this.vista.getCbFuncionario().setEnabled(estado);
		this.vista.getCbProducto().setEnabled(estado);
		this.vista.getTfCantidad().setEnabled(estado);
		this.vista.getTfFecha().setEnabled(estado);
	}

	private void limpiarCampos() {
		this.vista.getTfCantidad().setText("");
		this.vista.getTfFecha().setText("");
		if (this.vista.getCbFuncionario().getItemCount() > 0) {
			this.vista.getCbFuncionario().setSelectedIndex(0);
		}
		if (this.vista.getCbProducto().getItemCount() > 0) {
			this.vista.getCbProducto().setSelectedIndex(0);
		}
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public void imprimirReporte() {
		List<ProduccionModelo> datosReporte = (this.producciones != null && !this.producciones.isEmpty())
				? this.producciones
				: (List<ProduccionModelo>) dao.buscarPorFiltro("");

		java.util.Map<String, Object> parametros = new java.util.HashMap<>();
		parametros.put("USUARIO_ACTUAL", "AidaEscurra");

		util.GeneradorReporte<ProduccionModelo> generador = new util.GeneradorReporte<>();
		generador.generarReporte(datosReporte, parametros, "ReporteProduccion");

		if (generador.ventanaReporte != null) {
			generador.ventanaReporte.setVisible(true);
		}
	}
}