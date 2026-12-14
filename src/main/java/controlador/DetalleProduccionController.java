package controlador;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.JOptionPane;

import dao.DetalleProduccionDAO;
import dao.MateriaPrimaDAO;
import dao.ProduccionDAO;
import interfaces.InterfaceABM;
import modelo.DetalleProduccionModelo;
import modelo.MateriaPrimaModelo;
import modelo.ProduccionModelo;
import tablas.ModeloTablaDetalleProduccion;
import vista.DetalleProduccionVista;

public class DetalleProduccionController implements InterfaceABM {

	private DetalleProduccionVista vista;
	private DetalleProduccionModelo detalle;
	private DetalleProduccionDAO dao;
	private ProduccionDAO produccionDao;
	private MateriaPrimaDAO materiaPrimaDao;

	private List<DetalleProduccionModelo> detalles;
	private ModeloTablaDetalleProduccion tabla;

	public DetalleProduccionController(DetalleProduccionVista vista) {
		super();
		this.vista = vista;
		this.vista.setInterfaceABM(this);
		this.dao = new DetalleProduccionDAO();
		this.produccionDao = new ProduccionDAO();
		this.materiaPrimaDao = new MateriaPrimaDAO();
		this.tabla = new ModeloTablaDetalleProduccion();

		this.vista.getTabla().setModel(tabla);
		cargarCombos();
		estadoInicial();
		cargarTabla("");
		setAcciones();
	}

	private void cargarCombos() {
		this.vista.getCbProduccion().removeAllItems();
		List<ProduccionModelo> producciones = produccionDao.buscarPorFiltro("");
		for (ProduccionModelo p : producciones) {
			this.vista.getCbProduccion().addItem(p);
		}

		this.vista.getCbMateriaPrima().removeAllItems();
		List<MateriaPrimaModelo> materias = materiaPrimaDao.buscarPorFiltro("");
		for (MateriaPrimaModelo m : materias) {
			this.vista.getCbMateriaPrima().addItem(m);
		}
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
		detalles = (List<DetalleProduccionModelo>) dao.buscarPorFiltro(filtro);
		tabla.setLista(detalles);
	}

	private void estadoInicial() {
		this.vista.getBtnNuevo().setEnabled(true);
		this.vista.getBtnEditar().setEnabled(false);
		this.vista.getBtnEliminar().setEnabled(false);
		this.vista.getBtnCancelar().setEnabled(true);
		this.vista.getBtnGuardar().setEnabled(false);

		habilarCampos(false);
		limpiarCampos();
		detalle = null;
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

		detalle = new DetalleProduccionModelo();
	}

	private void seleccionarRegistro() {
		int fila = this.vista.getTabla().getSelectedRow();
		if (fila < 0)
			return;

		detalle = detalles.get(fila);

		if (detalle.getProduccion() != null) {
			this.vista.getCbProduccion().setSelectedItem(detalle.getProduccion());
		}
		if (detalle.getMateriaPrima() != null) {
			this.vista.getCbMateriaPrima().setSelectedItem(detalle.getMateriaPrima());
		}
		this.vista.getTfCantidadUtilizada().setText(String.valueOf(detalle.getCantidadUtilizada()));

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
		if (this.vista.getCbProduccion().getSelectedItem() == null) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar una producción");
			return;
		}
		if (this.vista.getCbMateriaPrima().getSelectedItem() == null) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar una materia prima");
			return;
		}
		if (this.vista.getTfCantidadUtilizada().getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "La cantidad utilizada es obligatoria");
			return;
		}

		double cantidad;
		try {
			cantidad = Double.parseDouble(this.vista.getTfCantidadUtilizada().getText().trim());
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "La cantidad debe ser un número válido");
			return;
		}

		detalle.setProduccion((ProduccionModelo) this.vista.getCbProduccion().getSelectedItem());
		detalle.setMateriaPrima((MateriaPrimaModelo) this.vista.getCbMateriaPrima().getSelectedItem());
		detalle.setCantidadUtilizada(cantidad);

		try {
			dao.guardar(detalle);
			cargarTabla("");
			estadoInicial();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error al guardar el detalle: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void eliminar() {
		if (detalle == null)
			return;

		int confirmacion = JOptionPane.showConfirmDialog(null,
				"¿Estás seguro de que deseas eliminar este insumo del detalle?", "Atención", JOptionPane.YES_NO_OPTION);

		if (confirmacion == JOptionPane.YES_OPTION) {
			try {
				dao.eliminar(detalle);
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
		if (detalle == null) {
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
		this.vista.getCbProduccion().setEnabled(estado);
		this.vista.getCbMateriaPrima().setEnabled(estado);
		this.vista.getTfCantidadUtilizada().setEnabled(estado);
	}

	private void limpiarCampos() {
		this.vista.getTfCantidadUtilizada().setText("");
		if (this.vista.getCbProduccion().getItemCount() > 0) {
			this.vista.getCbProduccion().setSelectedIndex(-1);
		}
		if (this.vista.getCbMateriaPrima().getItemCount() > 0) {
			this.vista.getCbMateriaPrima().setSelectedIndex(-1);
		}
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public void imprimirReporte() {
		List<DetalleProduccionModelo> datosReporte = (this.detalles != null && !this.detalles.isEmpty())
				? this.detalles
				: (List<DetalleProduccionModelo>) dao.buscarPorFiltro("");

		java.util.Map<String, Object> parametros = new java.util.HashMap<>();
		parametros.put("USUARIO_ACTUAL", "AidaEscurra");

		util.GeneradorReporte<DetalleProduccionModelo> generador = new util.GeneradorReporte<>();
		generador.generarReporte(datosReporte, parametros, "ReporteDetalleProduccion");

		if (generador.ventanaReporte != null) {
			generador.ventanaReporte.setVisible(true);
		}
	}
}