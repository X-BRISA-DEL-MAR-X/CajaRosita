package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Ejercicio2puntos implements ActionListener {

	private JFrame frmSueldo;
	private JLabel lblNewLabel;
	private JTextField txtHoras;
	private JButton btnProcesar;
	private JButton btnNuevo;
	private JScrollPane scrollPane;
	private JTextArea txtS;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio2puntos window = new Ejercicio2puntos();
					window.frmSueldo.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio2puntos() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmSueldo = new JFrame();
		frmSueldo.setTitle("SUELDO");
		frmSueldo.setBounds(100, 100, 490, 395);
		frmSueldo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSueldo.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("HORAS");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setBounds(75, 24, 91, 32);
		frmSueldo.getContentPane().add(lblNewLabel);
		
		txtHoras = new JTextField();
		txtHoras.setBounds(176, 33, 141, 20);
		frmSueldo.getContentPane().add(txtHoras);
		txtHoras.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(359, 24, 89, 23);
		frmSueldo.getContentPane().add(btnProcesar);
		
		btnNuevo = new JButton("Borrar");
		btnNuevo.addActionListener(this);
		btnNuevo.setBounds(359, 58, 89, 23);
		frmSueldo.getContentPane().add(btnNuevo);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(75, 88, 373, 254);
		frmSueldo.getContentPane().add(scrollPane);
		
		txtS = new JTextArea();
		scrollPane.setViewportView(txtS);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
		if (e.getSource() == btnNuevo) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		txtHoras.setText("");
		txtS.setText("");
		txtHoras.requestFocus();
			}
			
		
	
	protected void do_btnProcesar_actionPerformed(ActionEvent e) {
		
		double sueldo,calculosemanal,bonoextra;
		int thoras,hsemana, hextras;
		
		//Entrada de datos 
		
		thoras= Integer.parseInt(txtHoras.getText());
		hsemana= 48;
		
		//Proceso de cálculo 
		
		
		if (thoras <= hsemana) {
			hextras		 = 0;
			bonoextra    = 0;
			calculosemanal	 = thoras * 15;
			sueldo = calculosemanal;
							
		} 
			else {
				hextras 		 = thoras - hsemana ;
				calculosemanal   = hsemana * 15 ;
				bonoextra 		 = hextras * 20 ;
				sueldo           = calculosemanal + bonoextra;
			}
		
	    // Salida de resultados
		
		txtS.setText("CALCULO DE HORAS TRABAJADAS\n\n");
		
		txtS.append("---Detalle de Horas---\n");
		txtS.append("Horas trabajadas: " + thoras + "\n");
		txtS.append("Horas extras: " + hextras +"\n\n");
		
		txtS.append("---Detalle de Abono---\n");
		txtS.append("Sueldo Extra: S/ " + bonoextra + "\n");
		txtS.append("Sueldo Base: S/ " + calculosemanal+ "\n");
		txtS.append("Sueldo:  S/ " + sueldo + "\n");
		
	}
}
