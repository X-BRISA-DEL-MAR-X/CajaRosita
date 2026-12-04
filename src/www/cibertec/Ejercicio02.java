package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollBar;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;

public class Ejercicio02 implements ActionListener {

	private JFrame frmTienda;
	private JLabel lbPrecio;
	private JLabel lbCantidad;
	private JTextField txtprecio;
	private JTextField txtcantidad;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea txtarea;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio02 window = new Ejercicio02();
					window.frmTienda.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTienda = new JFrame();
		frmTienda.setTitle("COMPRA");
		frmTienda.setBounds(100, 100, 603, 500);
		frmTienda.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTienda.getContentPane().setLayout(null);
		
		lbPrecio = new JLabel("Precio");
		lbPrecio.setBounds(59, 40, 86, 14);
		frmTienda.getContentPane().add(lbPrecio);
		
		lbCantidad = new JLabel("Cantidad");
		lbCantidad.setBounds(59, 77, 86, 14);
		frmTienda.getContentPane().add(lbCantidad);
		
		txtprecio = new JTextField();
		txtprecio.setBounds(183, 37, 86, 20);
		frmTienda.getContentPane().add(txtprecio);
		txtprecio.setColumns(10);
		
		txtcantidad = new JTextField();
		txtcantidad.setBounds(183, 74, 86, 20);
		frmTienda.getContentPane().add(txtcantidad);
		txtcantidad.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(457, 34, 89, 23);
		frmTienda.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(457, 68, 89, 23);
		frmTienda.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(59, 117, 487, 314);
		frmTienda.getContentPane().add(scrollPane);
		
		txtarea = new JTextArea();
		scrollPane.setViewportView(txtarea);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
	}
	protected void do_btnProcesar_actionPerformed(ActionEvent e) {
		
		//Declaración de variables 
		
		double precio, importecompra,importedescuento, importepagar;
		int cantidad;
		
		//Entrada de datos 
		
		precio= Double.parseDouble(txtprecio.getText());
		cantidad= Integer.parseInt(txtcantidad.getText());
		
		//Proceso de cálculo 
		
		importecompra = precio * cantidad;
		
		if(cantidad > 12) {
			importedescuento = importecompra * 0.10;
		} else {
			importedescuento=0;
		}
	  		importepagar= importecompra - importedescuento;
		
		  // Salida de resultados
	  		
		txtarea.setText("SALIDA DE RESULTADO\n\n");
		txtarea.append("Importe de Compras: "	+"S/ " + importecompra + "\n");
		txtarea.append("Importe de Descuento: "+"S/ " + importedescuento + "\n");	
		txtarea.append("Importe de Pagar: "	+"S/ " + importepagar + "\n");	
			}
	
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {
		txtprecio.setText("");
		txtcantidad.setText("");
		txtarea.setText("");
		txtprecio.requestFocus();
			}
}
