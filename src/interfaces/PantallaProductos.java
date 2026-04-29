package interfaces;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JSlider;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;

import data.DataProductos;
import entidades.Productos;

import javax.swing.event.ChangeEvent;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class PantallaProductos {

	private JFrame frmGestionProductos;
	private JSlider sldPrecioVenta;
	private JSlider sldStock;

	DataProductos dp = new DataProductos();

	private JTable tblProductos;

	int fila = -1;

	private JTextField txtCodigoBarras;
	private JTextField txtNombre;

	DefaultTableModel model = new DefaultTableModel();

	ArrayList<Productos> ListaProductos = new ArrayList<Productos>();

	protected Productos pro;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaProductos window = new PantallaProductos();
					window.frmGestionProductos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public PantallaProductos() {
		initialize();
	}

	private void initialize() {

		frmGestionProductos = new JFrame();
		frmGestionProductos.setIconImage(
				Toolkit.getDefaultToolkit().getImage(
						PantallaProductos.class.getResource("/Imagenes/Icono.png")));

		frmGestionProductos.setTitle("GESTION PRODUCTOS");
		frmGestionProductos.setBounds(100, 100, 660, 456);
		frmGestionProductos.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frmGestionProductos.getContentPane().setLayout(null);

		JLabel lblGESTIONPRODUCTOS = new JLabel("GESTION PRODUCTOS");
		lblGESTIONPRODUCTOS.setFont(new Font("Copperplate Gothic Bold", Font.PLAIN, 15));
		lblGESTIONPRODUCTOS.setBounds(137, 12, 211, 12);
		frmGestionProductos.getContentPane().add(lblGESTIONPRODUCTOS);

		JLabel lblCodigoBarras = new JLabel("Codigo Barras");
		lblCodigoBarras.setFont(new Font("Britannic Bold", Font.PLAIN, 11));
		lblCodigoBarras.setBounds(8, 40, 90, 12);
		frmGestionProductos.getContentPane().add(lblCodigoBarras);

		txtCodigoBarras = new JTextField();
		txtCodigoBarras.setBounds(94, 39, 96, 18);
		frmGestionProductos.getContentPane().add(txtCodigoBarras);

		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setFont(new Font("Britannic Bold", Font.PLAIN, 11));
		lblNombre.setBounds(10, 73, 53, 12);
		frmGestionProductos.getContentPane().add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(94, 73, 96, 18);
		frmGestionProductos.getContentPane().add(txtNombre);

		JLabel lblPrecioVenta = new JLabel("0");
		lblPrecioVenta.setBounds(314, 108, 68, 12);
		frmGestionProductos.getContentPane().add(lblPrecioVenta);

		sldPrecioVenta = new JSlider();
		sldPrecioVenta.setMaximum(500);

		sldPrecioVenta.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblPrecioVenta.setText("" + sldPrecioVenta.getValue());
			}
		});

		sldPrecioVenta.setBounds(104, 108, 200, 25);
		frmGestionProductos.getContentPane().add(sldPrecioVenta);

		JLabel lblprecioventa = new JLabel("Precio Venta");
		lblprecioventa.setFont(new Font("Britannic Bold", Font.PLAIN, 11));
		lblprecioventa.setBounds(8, 110, 84, 12);
		frmGestionProductos.getContentPane().add(lblprecioventa);

		JLabel lblStock = new JLabel("0");
		lblStock.setBounds(304, 154, 68, 12);
		frmGestionProductos.getContentPane().add(lblStock);

		sldStock = new JSlider();
		sldStock.setMaximum(500);

		sldStock.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblStock.setText("" + sldStock.getValue());
			}
		});

		sldStock.setBounds(94, 152, 200, 25);
		frmGestionProductos.getContentPane().add(sldStock);

		JLabel lblstock = new JLabel("Stock");
		lblstock.setFont(new Font("Britannic Bold", Font.PLAIN, 11));
		lblstock.setBounds(15, 154, 68, 12);
		frmGestionProductos.getContentPane().add(lblstock);

		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setIcon(redimensionar(32, 32, "/Imagenes/Agregar1.png"));
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Productos p = new Productos(
							txtCodigoBarras.getText(),
							txtNombre.getText(),
							sldPrecioVenta.getValue(),
							sldStock.getValue());
					if (p.insertarProducto()) {
						JOptionPane.showMessageDialog(null,
								"SE INSERTÓ CORRECTAMENTE");
						cargarProductos();
						limpiar();
					} else {
						JOptionPane.showMessageDialog(null,
								"ERROR AL INSERTAR");
					}

				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null,
							"ERROR AL INSERTAR");
				}
			}
		});

		btnAgregar.setBounds(369, 40, 100, 65);
		frmGestionProductos.getContentPane().add(btnAgregar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setIcon(redimensionar(32, 32, "/Imagenes/eliminar.png"));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (fila != -1) {
						int opcion = JOptionPane.showConfirmDialog(
								null,
								"¿Deseas eliminar este producto?",
								"ELIMINAR",
								JOptionPane.YES_NO_OPTION);
						if (opcion == JOptionPane.YES_OPTION) {
							if (pro.eliminarProducto()) {
								JOptionPane.showMessageDialog(null,
										"SE ELIMINÓ CORRECTAMENTE");
								cargarProductos();
								limpiar();
								fila = -1;
							} else {
								JOptionPane.showMessageDialog(null,
										"ERROR AL ELIMINAR");
							}
						}
					} else {
						JOptionPane.showMessageDialog(null,
								"SELECCIONA UN PRODUCTO");
					}
				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null,
							"ERROR AL ELIMINAR");
				}
			}
		});

		btnEliminar.setBounds(506, 38, 100, 65);
		frmGestionProductos.getContentPane().add(btnEliminar);

		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.setIcon(redimensionar(32, 32, "/Imagenes/actualizar.png"));
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (fila != -1) {
						pro.setCodigoBarras(txtCodigoBarras.getText());
						pro.setNombre(txtNombre.getText());
						pro.setPrecioVenta(sldPrecioVenta.getValue());
						pro.setStock(sldStock.getValue());
						
						if (pro.actualizarProducto()) {
							JOptionPane.showMessageDialog(null,
									"SE ACTUALIZÓ CORRECTAMENTE");
							cargarProductos();
							limpiar();
							fila = -1;
						} else {
							JOptionPane.showMessageDialog(null,
									"ERROR AL ACTUALIZAR");
						}
					} else {
						JOptionPane.showMessageDialog(null,
								"SELECCIONA UN PRODUCTO");
					}
				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null,
							"ERROR AL ACTUALIZAR");
				}
			}
		});

		btnActualizar.setBounds(506, 138, 110, 65);
		frmGestionProductos.getContentPane().add(btnActualizar);

		JScrollPane spProductos = new JScrollPane();
		spProductos.setBounds(21, 221, 603, 188);
		frmGestionProductos.getContentPane().add(spProductos);

		tblProductos = new JTable();
		tblProductos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				fila = tblProductos.getSelectedRow();
				pro = ListaProductos.get(fila);
				txtCodigoBarras.setText(pro.getCodigoBarras());
				txtNombre.setText(pro.getNombre());
				sldPrecioVenta.setValue((int) pro.getPrecioVenta());
				sldStock.setValue(pro.getStock());
			}
		});

		model.addColumn("ID");
		model.addColumn("CODIGO BARRAS");
		model.addColumn("NOMBRE");
		model.addColumn("PRECIO");
		model.addColumn("STOCK");

		tblProductos.setModel(model);
		spProductos.setViewportView(tblProductos);
		cargarProductos();
	}

	private Icon redimensionar(int i, int j, String string) {
		ImageIcon icono = new ImageIcon(
				PantallaProductos.class.getResource(string));
		Image imagenOriginal = icono.getImage();
		Image imagenEscalada = imagenOriginal.getScaledInstance(i,j,Image.SCALE_SMOOTH);
		ImageIcon iconRedimensionado = new ImageIcon(imagenEscalada);
		return iconRedimensionado;
	}
	
	public void limpiar() {

		txtCodigoBarras.setText("");
		txtNombre.setText("");

		sldPrecioVenta.setValue(1);
		sldStock.setValue(1);
	}
	public void cargarProductos() {
		while (model.getRowCount() > 0) {
			model.removeRow(0);
		}
		ListaProductos = dp.cargarProductos();
		for (Productos p : ListaProductos) {
			model.addRow(new Object[] {
					p.getIdProducto(),
					p.getCodigoBarras(),
					p.getNombre(),
					p.getPrecioVenta(),
					p.getStock()
			});
		}
		tblProductos.setModel(model);
	}
}