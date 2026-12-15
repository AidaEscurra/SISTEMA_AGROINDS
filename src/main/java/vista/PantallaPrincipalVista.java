package vista;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import componentes.JButtonAccesoDirecto;
import componentes.JMenuIntemPersonalizado;
import componentes.JPanelPersonalizado;
import controlador.DetalleProduccionController;
import controlador.TransaccionProduccionController;
import dao.DetalleProduccionDAO;
import dao.ProduccionDAO;
import modelo.DetalleProduccionModelo;
import modelo.ProduccionModelo;
import util.GeneradorReporte;

public class PantallaPrincipalVista extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanelPersonalizado panelPersonalizado = new JPanelPersonalizado("fondo_pantalla.jpg");

	// Menú Registros
	private JMenuIntemPersonalizado mPersonas;
	private JMenuIntemPersonalizado mFuncionarios;
	private JMenuIntemPersonalizado mMateriaPrima;
	private JMenuIntemPersonalizado mProductos;

	// Menú Movimientos
	private JMenuIntemPersonalizado mProduccion;
	private JMenuIntemPersonalizado mDetalleProduccion;

	// Menú Reportes
	private JMenuIntemPersonalizado mReporteProduccion;
	private JMenuIntemPersonalizado mReporteProduccionFechas;
	private JMenuIntemPersonalizado mReporteDetalleProduccion;

	// Menú Utilidades
	private JMenuIntemPersonalizado mAcercaDe;

	// Botones de Acceso Directo
	private JButtonAccesoDirecto btnProduccion;
	private JButtonAccesoDirecto btnMateriaPrima;
	private JButtonAccesoDirecto btnFuncionario;
	private JButtonAccesoDirecto btnProductos;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaPrincipalVista frame = new PantallaPrincipalVista();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public PantallaPrincipalVista() {
		setBounds(100, 100, 1366, 768);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("AGROINDS — Sistema de Gestión Agroindustrial");
		setLocationRelativeTo(null);

		// Barra de menú con estética verde agroindustrial
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(27, 94, 32));
		menuBar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(13, 59, 17)));
		setJMenuBar(menuBar);

		Font fuenteMenu = new Font("Segoe UI", Font.BOLD, 13);
		Color textoBlanco = Color.WHITE;

		// 1. REGISTROS
		JMenu mnRegistros = new JMenu("Registros");
		mnRegistros.setFont(fuenteMenu);
		mnRegistros.setForeground(textoBlanco);
		menuBar.add(mnRegistros);

		mPersonas = new JMenuIntemPersonalizado();
		mPersonas.setText("Personas");
		mnRegistros.add(mPersonas);

		mFuncionarios = new JMenuIntemPersonalizado();
		mFuncionarios.setText("Funcionarios");
		mnRegistros.add(mFuncionarios);

		mMateriaPrima = new JMenuIntemPersonalizado();
		mMateriaPrima.setText("Materia Prima");
		mnRegistros.add(mMateriaPrima);

		mProductos = new JMenuIntemPersonalizado();
		mProductos.setText("Productos");
		mnRegistros.add(mProductos);

		// 2. MOVIMIENTOS
		JMenu mnMovimientos = new JMenu("Movimientos");
		mnMovimientos.setFont(fuenteMenu);
		mnMovimientos.setForeground(textoBlanco);
		menuBar.add(mnMovimientos);

		mProduccion = new JMenuIntemPersonalizado();
		mProduccion.setText("Registrar Producción");
		mnMovimientos.add(mProduccion);

		mDetalleProduccion = new JMenuIntemPersonalizado();
		mDetalleProduccion.setText("Detalle de Producción");
		mnMovimientos.add(mDetalleProduccion);

		// 3. REPORTES
		JMenu mnReportes = new JMenu("Reportes");
		mnReportes.setFont(fuenteMenu);
		mnReportes.setForeground(textoBlanco);
		menuBar.add(mnReportes);

		mReporteProduccion = new JMenuIntemPersonalizado();
		mReporteProduccion.setText("Reporte de Producción");
		mnReportes.add(mReporteProduccion);

		mReporteProduccionFechas = new JMenuIntemPersonalizado();
		mReporteProduccionFechas.setText("Producción por Fechas");
		mnReportes.add(mReporteProduccionFechas);

		mReporteDetalleProduccion = new JMenuIntemPersonalizado();
		mReporteDetalleProduccion.setText("Detalle de Producción");
		mnReportes.add(mReporteDetalleProduccion);

		// 4. UTILIDADES
		JMenu mnUtilidades = new JMenu("Utilidades");
		mnUtilidades.setFont(fuenteMenu);
		mnUtilidades.setForeground(textoBlanco);
		menuBar.add(mnUtilidades);

		mAcercaDe = new JMenuIntemPersonalizado();
		mAcercaDe.setText("Acerca del Sistema");
		mnUtilidades.add(mAcercaDe);

		// PANEL DE FONDO
		setContentPane(panelPersonalizado);
		panelPersonalizado.setLayout(null);

		// Encabezado superior derecho AGROINDS
		JPanel bannerInfo = new JPanel();
		bannerInfo.setLayout(null);
		bannerInfo.setBackground(new Color(27, 94, 32, 210));
		bannerInfo.setBounds(230, 22, 1090, 52);
		panelPersonalizado.add(bannerInfo);

		JLabel lblSistema = new JLabel("AGROINDS — Panel de Control Agroindustrial");
		lblSistema.setForeground(Color.WHITE);
		lblSistema.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblSistema.setBounds(18, 6, 520, 22);
		bannerInfo.add(lblSistema);

		JLabel lblSubtitulo = new JLabel("Gestión de materias primas, productos, lotes de producción y reportes");
		lblSubtitulo.setForeground(new Color(200, 230, 201));
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		lblSubtitulo.setBounds(18, 27, 560, 18);
		bannerInfo.add(lblSubtitulo);

		JLabel lblUsuario = new JLabel("Usuario: AidaEscurra", SwingConstants.RIGHT);
		lblUsuario.setForeground(Color.WHITE);
		lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 12));
		lblUsuario.setBounds(780, 14, 290, 24);
		bannerInfo.add(lblUsuario);

		// ACCESOS DIRECTOS LATERALES
		btnProduccion = new JButtonAccesoDirecto();
		btnProduccion.setText("Producción");
		btnProduccion.setBounds(35, 25, 155, 145);
		panelPersonalizado.add(btnProduccion);

		btnMateriaPrima = new JButtonAccesoDirecto();
		btnMateriaPrima.setText("Materia Prima");
		btnMateriaPrima.setBounds(35, 185, 155, 145);
		panelPersonalizado.add(btnMateriaPrima);

		btnFuncionario = new JButtonAccesoDirecto();
		btnFuncionario.setText("Funcionarios");
		btnFuncionario.setBounds(35, 345, 155, 145);
		panelPersonalizado.add(btnFuncionario);

		btnProductos = new JButtonAccesoDirecto();
		btnProductos.setIcon(new ImageIcon("C:\\Users\\escur\\OneDrive\\Desktop\\TrabajoDeSistema\\com.agroinds.repository\\src\\main\\resources\\iconos\\productos1.png"));
		btnProductos.setText("Productos");
		btnProductos.setBounds(35, 508, 155, 159);
		panelPersonalizado.add(btnProductos);

		configurarEventos();
	}

	private void configurarEventos() {
		ActionListener abrirPersonas = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirModuloABM("PersonaVista", "PersonaController");
			}
		};

		ActionListener abrirFuncionarios = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirModuloABM("FuncionarioVista", "FuncionarioController");
			}
		};

		ActionListener abrirMateriaPrima = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirModuloABM("MateriaPrimaVista", "MateriaPrimaController");
			}
		};

		ActionListener abrirProductos = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirModuloABM("ProductoVista", "ProductoController");
			}
		};

		// Menú Registros (un solo listener por ítem)
		mPersonas.addActionListener(abrirPersonas);
		mFuncionarios.addActionListener(abrirFuncionarios);
		mMateriaPrima.addActionListener(abrirMateriaPrima);
		mProductos.addActionListener(abrirProductos);

		// Accesos directos laterales
		btnMateriaPrima.addActionListener(abrirMateriaPrima);
		btnFuncionario.addActionListener(abrirFuncionarios);
		btnProductos.addActionListener(abrirProductos);

		// Movimientos
		ActionListener abrirTransaccionProd = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				TransaccionProduccionVista v = new TransaccionProduccionVista();
				new TransaccionProduccionController(v);
				v.setLocationRelativeTo(PantallaPrincipalVista.this);
				v.setVisible(true);
			}
		};

		mProduccion.addActionListener(abrirTransaccionProd);
		btnProduccion.addActionListener(abrirTransaccionProd);

		mDetalleProduccion.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				DetalleProduccionVista v = new DetalleProduccionVista();
				new DetalleProduccionController(v);
				v.setLocationRelativeTo(PantallaPrincipalVista.this);
				v.setVisible(true);
			}
		});

		// Reportes
		mReporteProduccion.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				ProduccionDAO dao = new ProduccionDAO();
				List<ProduccionModelo> lista = dao.buscarPorFiltro("");
				Map<String, Object> params = new HashMap<>();
				params.put("USUARIO_ACTUAL", "AidaEscurra");

				GeneradorReporte<ProduccionModelo> gen = new GeneradorReporte<>();
				gen.generarReporte(lista, params, "ReporteProduccion");
			}
		});

		mReporteProduccionFechas.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				ReporteProduccionVista dialog = new ReporteProduccionVista();
				dialog.setLocationRelativeTo(PantallaPrincipalVista.this);
				dialog.setVisible(true);
			}
		});

		mReporteDetalleProduccion.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				DetalleProduccionDAO dao = new DetalleProduccionDAO();
				List<DetalleProduccionModelo> lista = dao.buscarPorFiltro("");
				Map<String, Object> params = new HashMap<>();
				params.put("USUARIO_ACTUAL", "AidaEscurra");

				GeneradorReporte<DetalleProduccionModelo> gen = new GeneradorReporte<>();
				gen.generarReporte(lista, params, "ReporteDetalleProduccion");
			}
		});

		// Utilidades
		mAcercaDe.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JTextArea areaInfo = new JTextArea(
						"AGROINDS — Sistema de Gestión Agroindustrial\n"
						+ "Java Swing + Hibernate + PostgreSQL + JasperReports\n\n"
						+ "¿De qué se encarga y para qué sirve?\n"
						+ "Se encarga de administrar el registro de personas, funcionarios, materias primas "
						+ "y productos, gestionar las transacciones de producción con actualización de stock "
						+ "y detalle de insumos utilizados, y generar reportes generales, por rango de fechas "
						+ "y comprobantes de producción.\n\n"
						+ "Si tiene alguna duda sobre el funcionamiento del sistema, le recomendamos "
						+ "consultar el Manual de Usuario."
				);
				areaInfo.setEditable(false);
				areaInfo.setOpaque(false);
				areaInfo.setLineWrap(true);
				areaInfo.setWrapStyleWord(true);
				areaInfo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
				areaInfo.setColumns(44);
				areaInfo.setRows(10);

				JOptionPane.showMessageDialog(
						PantallaPrincipalVista.this,
						areaInfo,
						"Acerca del Sistema",
						JOptionPane.INFORMATION_MESSAGE
				);
			}
		});
	}

	private void abrirModuloABM(String nombreVista, String nombreControlador) {
		try {
			Class<?> claseVista = Class.forName("vista." + nombreVista);
			Object instanciaVista = claseVista.getDeclaredConstructor().newInstance();

			try {
				Class<?> claseController = Class.forName("controlador." + nombreControlador);
				Constructor<?> ctorConVista = claseController.getConstructor(claseVista);
				ctorConVista.newInstance(instanciaVista);
			} catch (NoSuchMethodException ignored) {
				// Si el controlador no recibe la vista en el constructor, se asume que la vista ya se enlaza sola
			}

			if (instanciaVista instanceof Window) {
				Window ventana = (Window) instanciaVista;
				ventana.setLocationRelativeTo(this);
				if (!ventana.isVisible()) {
					ventana.setVisible(true);
				}
			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(
					this,
					"No se pudo abrir " + nombreVista + ": " + ex.getMessage(),
					"Aviso",
					JOptionPane.WARNING_MESSAGE
			);
		}
	}

	public JPanelPersonalizado getPanelPersonalizado() {
		return panelPersonalizado;
	}

	public JMenuIntemPersonalizado getmPersonas() {
		return mPersonas;
	}

	public JMenuIntemPersonalizado getmFuncionarios() {
		return mFuncionarios;
	}

	public JMenuIntemPersonalizado getmMateriaPrima() {
		return mMateriaPrima;
	}

	public JMenuIntemPersonalizado getmProductos() {
		return mProductos;
	}

	public JMenuIntemPersonalizado getmProduccion() {
		return mProduccion;
	}

	public JMenuIntemPersonalizado getmDetalleProduccion() {
		return mDetalleProduccion;
	}

	public JMenuIntemPersonalizado getmReporteProduccion() {
		return mReporteProduccion;
	}

	public JMenuIntemPersonalizado getmReporteProduccionFechas() {
		return mReporteProduccionFechas;
	}

	public JMenuIntemPersonalizado getmReporteDetalleProduccion() {
		return mReporteDetalleProduccion;
	}

	public JMenuIntemPersonalizado getmAcercaDe() {
		return mAcercaDe;
	}

	public JButtonAccesoDirecto getBtnProduccion() {
		return btnProduccion;
	}

	public JButtonAccesoDirecto getBtnMateriaPrima() {
		return btnMateriaPrima;
	}

	public JButtonAccesoDirecto getBtnFuncionario() {
		return btnFuncionario;
	}

	public JButtonAccesoDirecto getBtnProductos() {
		return btnProductos;
	}
}