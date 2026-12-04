package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollBar;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ejercicio03 implements ActionListener {

	private JFrame frmTramo;
	private JLabel lblPrecio;
	private JLabel lblCantidad;
	private JTextField txtprecio;
	private JTextField txtcantidad;
	private JButton btnprocesar;
	private JButton btnborrar;
	private JScrollPane scrollPane;
	private JTextArea txtarea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio03 window = new Ejercicio03();
					window.frmTramo.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio03() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTramo = new JFrame();
		frmTramo.setTitle("TRAMO");
		frmTramo.setBounds(100, 100, 584, 533);
		frmTramo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTramo.getContentPane().setLayout(null);
		
		lblPrecio = new JLabel("Precio");
		lblPrecio.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblPrecio.setBounds(72, 50, 112, 14);
		frmTramo.getContentPane().add(lblPrecio);
		
		lblCantidad = new JLabel("Cantidad");
		lblCantidad.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblCantidad.setBounds(72, 95, 112, 14);
		frmTramo.getContentPane().add(lblCantidad);
		
		txtprecio = new JTextField();
		txtprecio.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtprecio.setBounds(224, 47, 142, 20);
		frmTramo.getContentPane().add(txtprecio);
		txtprecio.setColumns(10);
		
		txtcantidad = new JTextField();
		txtcantidad.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtcantidad.setBounds(224, 89, 142, 20);
		frmTramo.getContentPane().add(txtcantidad);
		txtcantidad.setColumns(10);
		
		btnprocesar = new JButton("Procesar");
		btnprocesar.addActionListener(this);
		btnprocesar.setBounds(410, 49, 89, 23);
		frmTramo.getContentPane().add(btnprocesar);
		
		btnborrar = new JButton("Borrar");
		btnborrar.addActionListener(this);
		btnborrar.setBounds(410, 89, 89, 23);
		frmTramo.getContentPane().add(btnborrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(72, 151, 428, 296);
		frmTramo.getContentPane().add(scrollPane);
		
		txtarea = new JTextArea();
		scrollPane.setViewportView(txtarea);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnborrar) {
			do_btnborrar_actionPerformed(e);
		}
		if (e.getSource() == btnprocesar) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		
	   //Declaración de variables 
		
		double precio, importecompra,importedescuento, importepagar;
		int cantidad;
		
		//Entrada de datos 
		
		precio = Double.parseDouble(txtprecio.getText());
		cantidad = Integer.parseInt(txtcantidad.getText());
		
		//Proceso de cálculo 
		
		importecompra = precio * cantidad;
		
		if(importecompra > 500) {
			importedescuento = importecompra * 0.12;
			
		} else if (importecompra >= 100 && importecompra < 500){ 
			importedescuento = importecompra * 0.05;
		} else {
			importedescuento = 0;
		}
	  	importepagar= importecompra - importedescuento;
		
		  // Salida de resultados
	  		
		txtarea.setText("SALIDA DE RESULTADOS\n\n");
		txtarea.append("Importe de Compras: "	+"S/ " + importecompra + "\n");
		txtarea.append("Importe de Descuento: "+"S/ " + importedescuento + "\n");	
		txtarea.append("Importe de Pagar: "	+"S/ " + importepagar + "\n");	
			}
		
					
	protected void do_btnborrar_actionPerformed(ActionEvent e) {
		txtprecio.setText("");
		txtcantidad.setText("");
		txtarea.setText("");
		txtprecio.requestFocus();
			}
				
	
}
