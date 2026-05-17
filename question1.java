package workshop;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class question1 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField a;
	private JPasswordField b;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					question1 frame = new question1();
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
	public question1() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Username");
		lblNewLabel.setBounds(72, 18, 75, 16);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(74, 46, 84, 23);
		contentPane.add(lblNewLabel_1);
		
		a = new JTextField();
		a.setBounds(171, 13, 130, 26);
		contentPane.add(a);
		a.setColumns(10);
		
		b = new JPasswordField();
		b.setBounds(171, 46, 123, 26);
		contentPane.add(b);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String username = a.getText();
				String password = b.getText();
				
				if(username.equals("admin") && password.equals("admin")) {
					JOptionPane.showMessageDialog(null, "Login Successful! Welcome, Admin");
				}else {
					JOptionPane.showMessageDialog(null, "Invalid Username or password", "Error", JOptionPane.ERROR_MESSAGE);
					
					a.setText("");
					b.setText("");
				}
			}
		});
		btnNewButton.setBounds(177, 105, 117, 29);
		contentPane.add(btnNewButton);

	}
}
