package interfaces;

import java.awt.EventQueue;
import java.awt.Image;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import entidades.Productos;
import data.DataProductos;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;
import java.awt.Toolkit;

public class PantallaVentas {

	private JFrame frmSistemaCecypos;
	private JTextField txtCodigoBarras;
	private JTable tblVentas;
	private JLabel lblTotalMonto;

	DefaultTableModel model = new DefaultTableModel();
	DataProductos dp = new DataProductos();
	ArrayList<Productos> listaProductosDB = new ArrayList<Productos>();
	double totalVenta = 0;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaVentas window = new PantallaVentas();
					window.frmSistemaCecypos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public PantallaVentas() {
		initialize();
		actualizarInventarioLocal();
	}

	private void actualizarInventarioLocal() {
		listaProductosDB = dp.cargarProductos();
	}

	private void initialize() {
		frmSistemaCecypos = new JFrame();
		frmSistemaCecypos.setIconImage(Toolkit.getDefaultToolkit().getImage(PantallaVentas.class.getResource("/Imagenes/Icono.png")));
		frmSistemaCecypos.setTitle("SISTEMA CECYPOS 2026 - VENTAS");
		frmSistemaCecypos.setBounds(100, 100, 780, 600);
		frmSistemaCecypos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSistemaCecypos.getContentPane().setLayout(null);

		JButton btnProductos = new JButton("Productos");
		btnProductos.setIcon(redimensionar(20, 20, "/Imagenes/productoss.png"));
		btnProductos.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnProductos.setHorizontalTextPosition(SwingConstants.CENTER);
		btnProductos.setBounds(20, 10, 107, 60);
		
		btnProductos.addActionListener(e -> PantallaProductos.main(null));
		frmSistemaCecypos.getContentPane().add(btnProductos);

		JButton btnSalir = new JButton("Salir");
		btnSalir.setIcon(redimensionar(16, 16, "/Imagenes/salida.png"));
		btnSalir.setBounds(650, 10, 90, 60);
		btnSalir.addActionListener(e -> {
			if (JOptionPane.showConfirmDialog(null, "¿Desea salir?", "Salir", 0) == 0) System.exit(0);
		});
		frmSistemaCecypos.getContentPane().add(btnSalir);

		JLabel lblCodigoBarras = new JLabel("Código Barras:");
		lblCodigoBarras.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblCodigoBarras.setBounds(20, 108, 100, 15);
		frmSistemaCecypos.getContentPane().add(lblCodigoBarras);

		txtCodigoBarras = new JTextField();
		txtCodigoBarras.setBounds(120, 100, 250, 30);
		txtCodigoBarras.addActionListener(e -> agregarProducto(txtCodigoBarras.getText()));
		frmSistemaCecypos.getContentPane().add(txtCodigoBarras);

		JButton btnAgregarProducto = new JButton("Agregar Producto");
		btnAgregarProducto.setIcon(redimensionar(16, 16, "/Imagenes/Agregar1.png"));
		btnAgregarProducto.setBounds(380, 100, 159, 30);
		btnAgregarProducto.addActionListener(e -> agregarProducto(txtCodigoBarras.getText()));
		frmSistemaCecypos.getContentPane().add(btnAgregarProducto);

		JButton btnBuscarProducto = new JButton(" Buscar Producto");
		btnBuscarProducto.setIcon(redimensionar(16, 16, "/Imagenes/buscar.png"));
		btnBuscarProducto.setBounds(549, 100, 161, 30);
		btnBuscarProducto.addActionListener(e -> accionBuscar(txtCodigoBarras.getText()));
		frmSistemaCecypos.getContentPane().add(btnBuscarProducto);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 150, 720, 300);
		frmSistemaCecypos.getContentPane().add(scrollPane);

		tblVentas = new JTable();
		model.setColumnIdentifiers(new Object[]{"ID", "CÓDIGO", "NOMBRE", "PRECIO", "CANT.", "SUBTOTAL"});
		tblVentas.setModel(model);
		scrollPane.setViewportView(tblVentas);

		JLabel lblTotalText = new JLabel("TOTAL A PAGAR:");
		lblTotalText.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTotalText.setBounds(380, 480, 180, 30);
		frmSistemaCecypos.getContentPane().add(lblTotalText);

		lblTotalMonto = new JLabel("$ 0.00");
		lblTotalMonto.setForeground(Color.RED);
		lblTotalMonto.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblTotalMonto.setBounds(560, 480, 180, 30);
		frmSistemaCecypos.getContentPane().add(lblTotalMonto);
		
		JButton btnLimpiar = new JButton("Nueva Venta");
		btnLimpiar.setBounds(20, 480, 161, 60);
		btnLimpiar.setIcon(redimensionar(32, 32, "/Imagenes/NuevaVenta.png"));
		btnLimpiar.addActionListener(e -> {
			while(model.getRowCount() > 0) model.removeRow(0);
			calcularTotal();
			JOptionPane.showMessageDialog(null, "VENTA REALIZADA CON EXITO");
		});
		frmSistemaCecypos.getContentPane().add(btnLimpiar);
	}
	public void accionBuscar(String codigo) {
		actualizarInventarioLocal();
		Productos p = buscarEnLista(codigo);
		if (p != null) {
			JOptionPane.showMessageDialog(null, 
				"PRODUCTO ENCONTRADO\n" +
				"Nombre: " + p.getNombre() + "\n" +
				"Precio: $" + p.getPrecioVenta() + "\n" +
				"Stock disponible: " + p.getStock());
		} else {
			JOptionPane.showMessageDialog(null, "El producto " + codigo + " no existe.");
		}
	}
	public Productos buscarEnLista(String codigo) {
		for (Productos p : listaProductosDB) {
			if (p.getCodigoBarras().equals(codigo)) return p;
		}
		return null;
	}

	public void agregarProducto(String codigo) {
		if (codigo.trim().isEmpty()) return;
		actualizarInventarioLocal();
		Productos p = buscarEnLista(codigo);
		if (p != null) {
			boolean existe = false;
			for (int i = 0; i < model.getRowCount(); i++) {
				if (model.getValueAt(i, 1).toString().equals(codigo)) {
					int cant = (int) model.getValueAt(i, 4) + 1;
					double sub = cant * p.getPrecioVenta();
					model.setValueAt(cant, i, 4);
					model.setValueAt(sub, i, 5);
					existe = true;
					break;
				}
			}
			if (!existe) {
				model.addRow(new Object[]{
					p.getIdProducto(), p.getCodigoBarras(), p.getNombre(), 
					p.getPrecioVenta(), 1, p.getPrecioVenta()
				});
			}
			txtCodigoBarras.setText("");
			calcularTotal();
		} else {
			JOptionPane.showMessageDialog(null, "Producto no encontrado.");
		}
	}

	public void calcularTotal() {
		totalVenta = 0;
		for (int i = 0; i < model.getRowCount(); i++) {
			totalVenta += (double) model.getValueAt(i, 5);
		}
		lblTotalMonto.setText("$ " + String.format("%.2f", totalVenta));
	}
	
	public Icon redimensionar(int w, int h, String path) {
		try {
			ImageIcon icono = new ImageIcon(getClass().getResource(path));
			Image img = icono.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
			return new ImageIcon(img);
		} catch (Exception e) {
			return null;
		}
	}
	
	
}