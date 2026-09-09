package controlador;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

import dao.ProductoDAO;
import interfaces.InterfaceProducto;
import modelo.ProductoModelo;
import tablas.ModeloTablaProducto;
import vista.BuscadorProductoVista;

public class BuscadorProductoController {

	private ModeloTablaProducto modeloTablaProducto;
	private List<ProductoModelo> productos;
	private ProductoDAO dao;
	private BuscadorProductoVista ventana;
	private InterfaceProducto interfaz;

	public void setInterfaz(InterfaceProducto interfazProducto) {
		this.interfaz = interfazProducto;
	}

	public BuscadorProductoController(BuscadorProductoVista buscadorProductoVentana) {
		super();
		this.ventana = buscadorProductoVentana;
		dao = new ProductoDAO();
		inicializarTabla();
		setUpEvents();
		ventana.getLblavisos().setText("Permite la búsqueda por código y descripción de producto");
	}

	private void inicializarTabla() {
		modeloTablaProducto = new ModeloTablaProducto();
		ventana.getTable().setModel(modeloTablaProducto);
		this.ventana.getTable().getColumnModel().getColumn(0).setPreferredWidth(10);
		this.ventana.getTable().getColumnModel().getColumn(1).setPreferredWidth(250);
		this.ventana.getTable().getColumnModel().getColumn(2).setPreferredWidth(10);
		DefaultTableCellRenderer tcr = new DefaultTableCellRenderer();
		tcr.setHorizontalAlignment(SwingConstants.CENTER);
		this.ventana.getTable().getColumnModel().getColumn(0).setCellRenderer(tcr);
		this.ventana.getTable().getColumnModel().getColumn(2).setCellRenderer(tcr);
	}

	private void setUpEvents() {
		ventana.getTable().addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2)
					seleccionarRegistro();
			}
		});
		ventana.getTfBuscador().addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					filtrarRegistros();
				}
			}
		});
	}

	private void filtrarRegistros() {
		productos = dao.buscarPorFiltro(ventana.getTfBuscador().getText());
		modeloTablaProducto.setLista(productos);
	}

	private void seleccionarRegistro() {
		if (ventana.getTable().getSelectedRow() < 0)
			return;
		interfaz.seleccionarProducto(productos.get(ventana.getTable().getSelectedRow()));
		ventana.dispose();
	}
}