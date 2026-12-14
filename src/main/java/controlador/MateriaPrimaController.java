package controlador;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.JOptionPane;

import dao.MateriaPrimaDAO;
import interfaces.InterfaceABM;
import modelo.MateriaPrimaModelo;
import tablas.ModeloTablaMateriaPrima;
import vista.MateriaPrimaVista;

public class MateriaPrimaController implements InterfaceABM {

	private MateriaPrimaVista vista;
	private MateriaPrimaModelo materiaPrima;
	private MateriaPrimaDAO dao;
	private List<MateriaPrimaModelo> materiasPrimas;
	private ModeloTablaMateriaPrima tabla;

	public MateriaPrimaController(MateriaPrimaVista vista) {
		super();
		this.vista = vista;
		this.vista.setInterfaceABM(this);
		this.dao = new MateriaPrimaDAO();
		this.tabla = new ModeloTablaMateriaPrima();
		this.vista.getTabla().setModel(tabla);
		estadoInicial();
		cargarTabla("");
		setAcciones();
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
		// Asignar a la lista de materias primas
		materiasPrimas = (List<MateriaPrimaModelo>) dao.buscarPorFiltro(filtro);
		tabla.setLista(materiasPrimas);
	}

	private void estadoInicial() {
		// Botones
		this.vista.getBtnNuevo().setEnabled(true);
		this.vista.getBtnEditar().setEnabled(false);
		this.vista.getBtnEliminar().setEnabled(false);
		this.vista.getBtnCancelar().setEnabled(true);
		this.vista.getBtnGuardar().setEnabled(false);

		// Campos de texto (Habilitación)
		habilarCampos(false);

		// Limpieza de campos
		limpiarCampos();
		materiaPrima = null;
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

		materiaPrima = new MateriaPrimaModelo();
	}

	private void seleccionarRegistro() {
		int fila = this.vista.getTabla().getSelectedRow();
		if (fila < 0)
			return;

		// Obtener la entidad seleccionada desde la lista
		materiaPrima = materiasPrimas.get(fila);

		// Cargar datos en la vista
		this.vista.getTfNombre().setText(materiaPrima.getNombre());
		this.vista.getTfDescripcion().setText(materiaPrima.getDescripcion());
		this.vista.getTfStockActual().setText(String.valueOf(materiaPrima.getStockActual()));
		this.vista.getTfUnidadMedida().setText(materiaPrima.getUnidadMedida());

		// Botones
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
		// Validaciones de campos requeridos
		if (this.vista.getTfNombre().getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "El nombre de la materia prima es obligatorio");
			return;
		}
		if (this.vista.getTfStockActual().getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "El stock actual es obligatorio");
			return;
		}
		if (this.vista.getTfUnidadMedida().getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "La unidad de medida es obligatoria");
			return;
		}

		// Conversión numérica de stock
		double stock;
		try {
			stock = Double.parseDouble(this.vista.getTfStockActual().getText().trim());
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "El stock actual debe ser un número válido");
			return;
		}

		// Asignación de valores a la entidad
		materiaPrima.setNombre(this.vista.getTfNombre().getText().trim());
		materiaPrima.setDescripcion(this.vista.getTfDescripcion().getText().trim());
		materiaPrima.setStockActual(stock);
		materiaPrima.setUnidadMedida(this.vista.getTfUnidadMedida().getText().trim());

		try {
			dao.guardar(materiaPrima);
			cargarTabla("");
			estadoInicial();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error al guardar la materia prima: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void eliminar() {
		if (materiaPrima == null)
			return;

		int confirmacion = JOptionPane.showConfirmDialog(null,
				"¿Estás seguro de que deseas eliminar la materia prima " + materiaPrima.getNombre() + "?", "Atención",
				JOptionPane.YES_NO_OPTION);

		if (confirmacion == JOptionPane.YES_OPTION) {
			try {
				dao.eliminar(materiaPrima);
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
		if (materiaPrima == null) {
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
		this.vista.getTfNombre().setEnabled(estado);
		this.vista.getTfDescripcion().setEnabled(estado);
		this.vista.getTfStockActual().setEnabled(estado);
		this.vista.getTfUnidadMedida().setEnabled(estado);
	}

	private void limpiarCampos() {
		this.vista.getTfNombre().setText("");
		this.vista.getTfDescripcion().setText("");
		this.vista.getTfStockActual().setText("");
		this.vista.getTfUnidadMedida().setText("");
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public void imprimirReporte() {
		List<MateriaPrimaModelo> datosReporte = (this.materiasPrimas != null && !this.materiasPrimas.isEmpty())
				? this.materiasPrimas
				: (List<MateriaPrimaModelo>) dao.buscarPorFiltro("");

		java.util.Map<String, Object> parametros = new java.util.HashMap<>();
		parametros.put("USUARIO_ACTUAL", "AidaEscurra");

		util.GeneradorReporte<MateriaPrimaModelo> generador = new util.GeneradorReporte<>();
		generador.generarReporte(datosReporte, parametros, "ReporteMateriasPrimas");

		if (generador.ventanaReporte != null) {
			generador.ventanaReporte.setVisible(true);
		}
	}
}