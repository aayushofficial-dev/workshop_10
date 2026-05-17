package workshop;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.io.*;

public class question3 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField firstname;
	private JTextField lastname;
	private JTextField address;
	private JTextField contactnumber;
	private JTextField semester;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					question3 frame = new question3();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public question3() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Firstname");
		lblNewLabel.setBounds(37, 6, 62, 16);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Lastname");
		lblNewLabel_1.setBounds(38, 34, 61, 16);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Address");
		lblNewLabel_2.setBounds(37, 62, 61, 16);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("ContactNumber");
		lblNewLabel_3.setBounds(37, 90, 108, 16);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Semester");
		lblNewLabel_4.setBounds(38, 118, 61, 16);
		contentPane.add(lblNewLabel_4);
		
		firstname = new JTextField();
		firstname.setBounds(169, 1, 130, 26);
		contentPane.add(firstname);
		firstname.setColumns(10);
		
		lastname = new JTextField();
		lastname.setBounds(169, 29, 130, 26);
		contentPane.add(lastname);
		lastname.setColumns(10);
		
		address = new JTextField();
		address.setBounds(169, 57, 130, 26);
		contentPane.add(address);
		address.setColumns(10);
		
		contactnumber = new JTextField();
		contactnumber.setBounds(169, 85, 130, 26);
		contentPane.add(contactnumber);
		contactnumber.setColumns(10);
		
		semester = new JTextField();
		semester.setBounds(169, 113, 130, 26);
		contentPane.add(semester);
		semester.setColumns(10);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = firstname.getText();
				String b = lastname.getText();
				String c = address.getText();
				String d = contactnumber.getText();
				String s = semester.getText();
				
				try {
					
					BufferedWriter bw = new BufferedWriter(new FileWriter("details.csv", true));
					
					bw.write(a + "," + b + "," + c + "," + d + "," + s);
					bw.newLine();
					
					bw.close();
					
					System.out.println("Data Written Successfully");
					
				} catch (IOException ex) {
					ex.printStackTrace();
				}
			}
		});
		btnNewButton.setBounds(106, 172, 117, 29);
		contentPane.add(btnNewButton);

	}

}
