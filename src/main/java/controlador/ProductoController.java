package controlador;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.JOptionPane;

import dao.ProductoDAO;
import interfaces.InterfaceABM;
import modelo.ProductoModelo;
import tablas.ModeloTablaProducto;
import vista.ProductoVista;

public class ProductoController implements InterfaceABM {

	private ProductoVista vista;
	private ProductoModelo producto;
	private ProductoDAO dao;
	private List<ProductoModelo> productos;
	private ModeloTablaProducto tabla;

	public ProductoController(ProductoVista vista) {
		super();
		this.vista = vista;
		this.vista.setInterfaceABM(this);
		this.dao = new ProductoDAO();
		this.tabla = new ModeloTablaProducto();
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
		productos = (List<ProductoModelo>) dao.buscarPorFiltro(filtro);
		tabla.setLista(productos);
	}

	private void estadoInicial() {
		this.vista.getBtnNuevo().setEnabled(true);
		this.vista.getBtnEditar().setEnabled(false);
		this.vista.getBtnEliminar().setEnabled(false);
		this.vista.getBtnCancelar().setEnabled(true);
		this.vista.getBtnGuardar().setEnabled(false);

		habilarCampos(false);
		limpiarCampos();
		producto = null;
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

		producto = new ProductoModelo();
	}

	private void seleccionarRegistro() {
		int fila = this.vista.getTabla().getSelectedRow();
		if (fila < 0)
			return;

		producto = productos.get(fila);

		this.vista.getTfNombreProducto().setText(producto.getNombreProducto());
		this.vista.getTfTipoProducto().setText(producto.getTipoProducto());
		this.vista.getTfDescripcion().setText(producto.getDescripcion());
		this.vista.getChEstado().setSelected(producto.isEstado());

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
		if (this.vista.getTfNombreProducto().getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "El nombre del producto es obligatorio");
			return;
		}
		if (this.vista.getTfTipoProducto().getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "El tipo de producto es obligatorio");
			return;
		}

		producto.setNombreProducto(this.vista.getTfNombreProducto().getText().trim());
		producto.setTipoProducto(this.vista.getTfTipoProducto().getText().trim());
		producto.setDescripcion(this.vista.getTfDescripcion().getText().trim());
		producto.setEstado(this.vista.getChEstado().isSelected());

		try {
			dao.guardar(producto);
			cargarTabla("");
			estadoInicial();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error al guardar el producto: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void eliminar() {
		if (producto == null)
			return;

		int confirmacion = JOptionPane.showConfirmDialog(null,
				"¿Estás seguro de que deseas eliminar el producto " + producto.getNombreProducto() + "?", "Atención",
				JOptionPane.YES_NO_OPTION);

		if (confirmacion == JOptionPane.YES_OPTION) {
			try {
				dao.eliminar(producto);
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
		if (producto == null) {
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
		this.vista.getTfNombreProducto().setEnabled(estado);
		this.vista.getTfTipoProducto().setEnabled(estado);
		this.vista.getTfDescripcion().setEnabled(estado);
		this.vista.getChEstado().setEnabled(estado);
	}

	private void limpiarCampos() {
		this.vista.getTfNombreProducto().setText("");
		this.vista.getTfTipoProducto().setText("");
		this.vista.getTfDescripcion().setText("");
		this.vista.getChEstado().setSelected(true);
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public void imprimirReporte() {
		try {
			List<ProductoModelo> datosReporte = (this.productos != null && !this.productos.isEmpty())
					? this.productos
					: (List<ProductoModelo>) dao.buscarPorFiltro("");

			java.util.Map<String, Object> parametros = new java.util.HashMap<>();
			parametros.put("USUARIO_ACTUAL", "AidaEscurra");

			util.GeneradorReporte<ProductoModelo> generador = new util.GeneradorReporte<>();
			generador.generarReporte(datosReporte, parametros, "ReporteProductos");

			if (generador.ventanaReporte != null) {
				generador.ventanaReporte.setVisible(true);
			} else {
				JOptionPane.showMessageDialog(
						vista,
						"No se pudo abrir la ventana del reporte de productos. Verifica que exista ReporteProductos.jrxml.",
						"Aviso",
						JOptionPane.WARNING_MESSAGE
				);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(
					vista,
					"Error al generar el reporte de productos: " + ex.getMessage(),
					"Error",
					JOptionPane.ERROR_MESSAGE
			);
		}
	}
}