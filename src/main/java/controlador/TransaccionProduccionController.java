package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import dao.FuncionarioDAO;
import dao.MateriaPrimaDAO;
import dao.ProduccionDAO;
import dao.ProductoDAO;
import interfaces.InterfaceFuncionario;
import interfaces.InterfaceMateriaPrima;
import interfaces.InterfaceProducto;
import modelo.DetalleProduccionModelo;
import modelo.FuncionarioModelo;
import modelo.MateriaPrimaModelo;
import modelo.ProductoModelo;
import util.FechaUtil;
import modelo.ProduccionModelo;
import vista.BuscadorFuncionarioVista;
import vista.BuscadorMateriaPrimaVista;
import vista.BuscadorProductoVista;
import vista.TransaccionProduccionVista;

public class TransaccionProduccionController implements InterfaceFuncionario, InterfaceProducto, InterfaceMateriaPrima {

	private TransaccionProduccionVista vista;
	private ProduccionDAO produccionDAO;
	private FuncionarioDAO funcionarioDAO;
	private ProductoDAO productoDAO;
	private MateriaPrimaDAO materiaPrimaDAO;

	// Objetos seleccionados mediante los buscadores
	private FuncionarioModelo funcionarioSeleccionado;
	private ProductoModelo productoSeleccionado;
	private MateriaPrimaModelo materiaPrimaSeleccionada;

	// Lista temporal para manejar el detalle de materias primas agregadas
	private List<DetalleProduccionModelo> detallesProduccion;
	private DefaultTableModel modeloTabla;

	public TransaccionProduccionController(TransaccionProduccionVista vista) {
		this.vista = vista;
		this.produccionDAO = new ProduccionDAO();
		this.funcionarioDAO = new FuncionarioDAO();
		this.productoDAO = new ProductoDAO();
		this.materiaPrimaDAO = new MateriaPrimaDAO();
		this.detallesProduccion = new ArrayList<>();

		inicializarTabla();
		setUpEvents();
	}

	private void inicializarTabla() {
		modeloTabla = new DefaultTableModel(new Object[][] {},
				new String[] { "Código MP", "Materia Prima", "Cantidad Usada", "Unidad Medida" }) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false; // Deshabilitar edición directa de celdas
			}
		};

		vista.getTfCodigo().setEditable(false);

		// Asigna la fecha y hora actual con el formato esperado "dd/MM/yyyy HH:mm"
		vista.getTfFecha().setText(FechaUtil.fechaHoraAString(LocalDateTime.now()));

		detallesProduccion = new ArrayList<DetalleProduccionModelo>();
		vista.getTable().setModel(modeloTabla);

	}

	private void setUpEvents() {
		// Eventos de Apertura de Buscadores
		vista.getBtnBuscarFuncionario().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirBuscadorFuncionario();
			}
		});

		vista.getBtnBuscarProducto().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirBuscadorProducto();
			}
		});

		vista.getBtnBuscarMateriaPrima().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirBuscadorMateriaPrima();
			}
		});

		// Evento Agregar Insumo a la Grilla
		vista.getBtnAgregarInsumo().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				agregarInsumo();
			}
		});

		// Evento Guardar Transacción
		vista.getBtnbmFinalizar().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				guardarTransaccion();
			}
		});

		// Evento Cancelar / Limpiar
		vista.getBtnbmCancelar().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				limpiarFormulario();
			}
		});
	}

	private void abrirBuscadorFuncionario() {
		BuscadorFuncionarioVista buscador = new BuscadorFuncionarioVista();
		buscador.setUpController();
		buscador.getController().setInterfaz(this);
		buscador.setVisible(true);
	}

	private void abrirBuscadorProducto() {
		BuscadorProductoVista buscador = new BuscadorProductoVista();
		buscador.setUpController();
		buscador.getController().setInterfaz(this);
		buscador.setVisible(true);
	}

	private void abrirBuscadorMateriaPrima() {
		BuscadorMateriaPrimaVista buscador = new BuscadorMateriaPrimaVista();
		buscador.setUpController();
		buscador.getController().setInterfaz(this);
		buscador.setVisible(true);
	}

	@Override
	public void seleccionarFuncionario(FuncionarioModelo funcionario) {
		if (funcionario != null) {
			this.funcionarioSeleccionado = funcionario;
			vista.getTfCiFuncionario().setText(funcionario.getPersona().getCi());
			vista.getTfNombreFuncionario()
					.setText(funcionario.getPersona().getNombre() + " " + funcionario.getPersona().getApellido());
		}
	}

	@Override
	public void seleccionarProducto(ProductoModelo producto) {
		if (producto != null) {
			this.productoSeleccionado = producto;
			vista.getTfCodigoProducto().setText(String.valueOf(producto.getIdProducto()));
			vista.getTfProducto().setText(producto.getNombreProducto());
		}
	}

	@Override
	public void seleccionarMateriaPrima(MateriaPrimaModelo materiaPrima) {
		if (materiaPrima != null) {
			this.materiaPrimaSeleccionada = materiaPrima;
			vista.getTfCodigoMateriaPrima().setText(String.valueOf(materiaPrima.getIdMateriaPrima()));
			vista.getTfMateriaPrima().setText(materiaPrima.getNombre());
		}
	}

	private void agregarInsumo() {
		if (materiaPrimaSeleccionada == null) {
			JOptionPane.showMessageDialog(vista, "Debe seleccionar una materia prima mediante el buscador.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String textoCantidad = vista.getTfCantidadUsada().getText().trim();
		if (textoCantidad.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Ingrese la cantidad de materia prima utilizada.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			Double cantidad = Double.parseDouble(textoCantidad);
			if (cantidad <= 0) {
				JOptionPane.showMessageDialog(vista, "La cantidad debe ser mayor a cero.", "Atención",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			// Crear el objeto detalle
			DetalleProduccionModelo detalle = new DetalleProduccionModelo();
			detalle.setMateriaPrima(materiaPrimaSeleccionada);
			detalle.setCantidadUtilizada(cantidad);

			detallesProduccion.add(detalle);

			// Agregar la fila visual
			modeloTabla.addRow(new Object[] { materiaPrimaSeleccionada.getIdMateriaPrima(),
					materiaPrimaSeleccionada.getNombre(), cantidad, materiaPrimaSeleccionada.getUnidadMedida() });

			actualizarTotalInsumos();

			// Limpiar campos del insumo
			materiaPrimaSeleccionada = null;
			vista.getTfCodigoMateriaPrima().setText("");
			vista.getTfMateriaPrima().setText("");
			vista.getTfCantidadUsada().setText("");

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(vista, "Ingrese un número válido para la cantidad.", "Error de formato",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void actualizarTotalInsumos() {
		vista.getLblTotalInsumos().setText("Items Insumos: " + detallesProduccion.size());
	}

	private void guardarTransaccion1() {
		if (funcionarioSeleccionado == null) {
			JOptionPane.showMessageDialog(vista, "Debe seleccionar un funcionario responsable.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (productoSeleccionado == null) {
			JOptionPane.showMessageDialog(vista, "Debe seleccionar el producto a fabricar.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String textoCantProd = vista.getTfCantidadProducida().getText().trim();
		if (textoCantProd.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Ingrese la cantidad a fabricar del producto.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (detallesProduccion.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Debe agregar al menos una materia prima al detalle.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			Double cantidadProducida = Double.parseDouble(textoCantProd);

			// Armar Cabecera de Producción
			ProduccionModelo produccion = new ProduccionModelo();
			produccion.setFechaProduccion(LocalDate.now());
			produccion.setFuncionario(funcionarioSeleccionado);
			produccion.setProducto(productoSeleccionado);
			produccion.setCantidadProducida(cantidadProducida);

			// Vincular detalles bidireccionalmente
			for (DetalleProduccionModelo det : detallesProduccion) {
				produccion.agregarDetalle(det);
			}

			// Ejecutar Transacción Atómica en Base de Datos (Materia Prima Stock - /
			// Producción +)
			produccionDAO.guardarTransaccional(produccion);

			JOptionPane.showMessageDialog(vista,
					"¡Producción registrada exitosamente!\nStock de materia prima actualizado.", "Éxito",
					JOptionPane.INFORMATION_MESSAGE);
			limpiarFormulario();

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(vista, "La cantidad a fabricar debe ser un valor numérico.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (Exception e) {
			// Captura rollback y mensajes de validación (ej. Stock insuficiente)
			JOptionPane.showMessageDialog(vista, e.getMessage(), "Error en la Transacción", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void limpiarFormulario() {
		funcionarioSeleccionado = null;
		productoSeleccionado = null;
		materiaPrimaSeleccionada = null;
		detallesProduccion.clear();

		vista.getTfCodigo().setText("");
		vista.getTfCiFuncionario().setText("");
		vista.getTfNombreFuncionario().setText("");
		vista.getTfCodigoProducto().setText("");
		vista.getTfProducto().setText("");
		vista.getTfCantidadProducida().setText("");
		vista.getTfCodigoMateriaPrima().setText("");
		vista.getTfMateriaPrima().setText("");
		vista.getTfCantidadUsada().setText("");

		modeloTabla.setRowCount(0);
		actualizarTotalInsumos();

	}

	
	private void guardarTransaccion() {
		if (funcionarioSeleccionado == null) {
			JOptionPane.showMessageDialog(vista, "Debe seleccionar un funcionario responsable.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (productoSeleccionado == null) {
			JOptionPane.showMessageDialog(vista, "Debe seleccionar el producto a fabricar.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String textoCantProd = vista.getTfCantidadProducida().getText().trim();
		if (textoCantProd.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Ingrese la cantidad a fabricar del producto.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (detallesProduccion.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Debe agregar al menos una materia prima al detalle.", "Atención",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			Double cantidadProducida = Double.parseDouble(textoCantProd);
			if (cantidadProducida <= 0) {
				JOptionPane.showMessageDialog(vista, "La cantidad a fabricar debe ser mayor a cero.", "Atención",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			// Opciones explícitas al guardar
			Object[] opciones = { "Solo Guardar", "Guardar e Imprimir", "Cancelar" };
			int seleccion = JOptionPane.showOptionDialog(
					vista,
					"¿Cómo desea proceder con este registro de producción?",
					"Confirmar Registro",
					JOptionPane.YES_NO_CANCEL_OPTION,
					JOptionPane.QUESTION_MESSAGE,
					null,
					opciones,
					opciones[0]
			);

			if (seleccion == 2 || seleccion == JOptionPane.CLOSED_OPTION) {
				return;
			}

			boolean imprimirComprobante = (seleccion == 1);

			// Guardar datos antes de limpiar el formulario
			List<DetalleProduccionModelo> detallesComprobante = new ArrayList<>(detallesProduccion);
			String fechaTexto = vista.getTfFecha().getText();
			String funcionarioTexto = vista.getTfNombreFuncionario().getText();
			String productoTexto = vista.getTfProducto().getText();
			String cantidadTexto = vista.getTfCantidadProducida().getText().trim();

			ProduccionModelo produccion = new ProduccionModelo();
			produccion.setFechaProduccion(LocalDate.now());
			produccion.setFuncionario(funcionarioSeleccionado);
			produccion.setProducto(productoSeleccionado);
			produccion.setCantidadProducida(cantidadProducida);

			for (DetalleProduccionModelo det : detallesComprobante) {
				produccion.agregarDetalle(det);
			}

			// Transacción atómica en base de datos
			produccionDAO.guardarTransaccional(produccion);

			if (imprimirComprobante) {
				java.util.Map<String, Object> parametros = new java.util.HashMap<>();
				parametros.put("CODIGO_PRODUCCION", produccion.getIdProduccion());
				parametros.put("FECHA", fechaTexto);
				parametros.put("FUNCIONARIO", funcionarioTexto);
				parametros.put("PRODUCTO", productoTexto);
				parametros.put("CANTIDAD_FABRICAR", cantidadTexto);

				util.GeneradorReporte<DetalleProduccionModelo> generador = new util.GeneradorReporte<>();
				generador.generarReporte(detallesComprobante, parametros, "ComprobanteProduccion");

				if (generador.ventanaReporte != null) {
					generador.ventanaReporte.setVisible(true);
				}
			} else {
				JOptionPane.showMessageDialog(
						vista,
						"¡Producción registrada exitosamente!\nStock de materia prima actualizado.",
						"Éxito",
						JOptionPane.INFORMATION_MESSAGE
				);
			}

			limpiarFormulario();

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(vista, "La cantidad a fabricar debe ser un valor numérico.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(vista, e.getMessage(), "Error en la Transacción", JOptionPane.ERROR_MESSAGE);
		}
	}
}