package rdv_hopital;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.ImageIcon;
import java.awt.Color;

public class Ajouter_rdv extends JDialog{

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	private JTextField textField_6;
	private JLabel lblNewLabel;
	private JTextField textField_7;
	private All_rdv parentFenetre;
	private Liste_rdv lrdv;
	
	/**
	 * Create the application.
	 */
	public Ajouter_rdv(All_rdv parent) {
		super(parent, true); 
		initialize();
		lblNewLabel.setText("Nouveau rendez-vous");
		this.parentFenetre=parent;
	}
	/**
	 * @wbp.parser.constructor
	 */
	public Ajouter_rdv(Liste_rdv lrdv) {
		super(lrdv, true);
		initialize();
		lblNewLabel.setText("Nouveau rendez-vous");
		this.lrdv=lrdv;
	}

	private void initialize() {
		this.setSize(450, 548);
		this.setResizable(false);
		this.setLocationRelativeTo(null);
	//	this.setUndecorated(true);
		this.getContentPane().setLayout(null);
	
		lblNewLabel = new JLabel("");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 22));
		lblNewLabel.setBounds(119, 23, 219, 29);
		this.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Nom");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblNewLabel_1.setBounds(10, 95, 114, 29);
		this.getContentPane().add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setFont(new Font("Times New Roman", Font.BOLD, 18));
		textField.setBounds(134, 95, 280, 32);
		this.getContentPane().add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Prenom");
		lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblNewLabel_1_1.setBounds(10, 142, 114, 29);
		this.getContentPane().add(lblNewLabel_1_1);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Times New Roman", Font.BOLD, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(134, 142, 280, 32);
		this.getContentPane().add(textField_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("N° Tel");
		lblNewLabel_1_2.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblNewLabel_1_2.setBounds(10, 191, 114, 29);
		this.getContentPane().add(lblNewLabel_1_2);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Times New Roman", Font.BOLD, 18));
		textField_2.setColumns(10);
		textField_2.setBounds(134, 191, 280, 32);
		this.getContentPane().add(textField_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Date");
		lblNewLabel_1_3.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblNewLabel_1_3.setBounds(10, 240, 114, 29);
		this.getContentPane().add(lblNewLabel_1_3);
		
		textField_3 = new JTextField();
		textField_3.setText("2025-00-00");
		textField_3.setFont(new Font("Times New Roman", Font.BOLD, 18));
		textField_3.setColumns(10);
		textField_3.setBounds(134, 240, 280, 32);
		this.getContentPane().add(textField_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("Heure");
		lblNewLabel_1_4.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblNewLabel_1_4.setBounds(10, 286, 114, 29);
		this.getContentPane().add(lblNewLabel_1_4);
		
		textField_4 = new JTextField();
		textField_4.setText("00:00:00");
		textField_4.setFont(new Font("Times New Roman", Font.BOLD, 18));
		textField_4.setColumns(10);
		textField_4.setBounds(134, 286, 280, 32);
		this.getContentPane().add(textField_4);
		
		JLabel lblNewLabel_1_5 = new JLabel("Service");
		lblNewLabel_1_5.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblNewLabel_1_5.setBounds(10, 332, 114, 29);
		this.getContentPane().add(lblNewLabel_1_5);
		
		textField_5 = new JTextField();
		textField_5.setFont(new Font("Times New Roman", Font.BOLD, 18));
		textField_5.setColumns(10);
		textField_5.setBounds(134, 332, 280, 32);
		this.getContentPane().add(textField_5);
		
		JLabel lblNewLabel_1_6 = new JLabel("Médécin");
		lblNewLabel_1_6.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblNewLabel_1_6.setBounds(10, 375, 114, 29);
		this.getContentPane().add(lblNewLabel_1_6);
		
		textField_6 = new JTextField();
		textField_6.setText("DR.");
		textField_6.setFont(new Font("Times New Roman", Font.BOLD, 18));
		textField_6.setColumns(10);
		textField_6.setBounds(134, 375, 280, 32);
		this.getContentPane().add(textField_6);
		
		JButton ajouter = new JButton("");
		ajouter.setBackground(new Color(255, 255, 255));
		ImageIcon originaladd = new ImageIcon(Adduser.class.getResource("/icones/addb.png"));
		Image scaledadd = originaladd.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
		ImageIcon addrdv = new ImageIcon(scaledadd);
		ajouter.setIcon(addrdv);
		ajouter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ajouterRdv();
				
			}
		});
		ajouter.setFont(new Font("Times New Roman", Font.BOLD, 18));
		ajouter.setBounds(183, 470, 48, 32);
		getContentPane().add(ajouter);
		
		JButton annuler = new JButton("");
		ImageIcon originaldel = new ImageIcon(Adduser.class.getResource("/icones/del.png"));
		Image scaleddel = originaldel.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
		ImageIcon delrdv = new ImageIcon(scaleddel);
		annuler.setIcon(delrdv);
		annuler.addActionListener(e->rien());
		annuler.setFont(new Font("Times New Roman", Font.BOLD, 18));
		annuler.setBounds(285, 473, 40, 29);
		getContentPane().add(annuler);
		
		JLabel lblNewLabel_1_6_1 = new JLabel("Statut");
		lblNewLabel_1_6_1.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblNewLabel_1_6_1.setBounds(10, 427, 114, 29);
		getContentPane().add(lblNewLabel_1_6_1);
		
		textField_7 = new JTextField();
		textField_7.setFont(new Font("Times New Roman", Font.BOLD, 18));
		textField_7.setColumns(10);
		textField_7.setBounds(134, 427, 280, 32);
		getContentPane().add(textField_7);
	}
	private void rien() {
		this.setVisible(false);
		this.dispose();
	}
	private void ajouterRdv() {
		if(textField.getText().isEmpty()||textField_1.getText().isEmpty()||textField_2.getText().isEmpty()) {
			    JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs !");
			    return;
		}
	    try {
	        Connection con = ConnexionBdd.getConnection();
	        String sql = "INSERT INTO rdv (nomPatient, prenomPatient, tel, daterdv, heureRdv, service, medecin, statut) VALUES (?, ?, ?, ?, ?, ?, ?, 'En attente')";
	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setString(1, textField.getText());
	        pst.setString(2, textField_1.getText());
	        pst.setString(3, textField_2.getText());
	        pst.setString(4, textField_3.getText());
	        pst.setString(5, textField_4.getText());
	        pst.setString(6, textField_5.getText());
	        pst.setString(7, textField_6.getText());
	        pst.executeUpdate();
	        con.close();
	        JOptionPane.showMessageDialog(this, "Rendez-vous ajouté !");
	        if (parentFenetre != null) {
	            parentFenetre.rafraichirTable();
	        }
	        if (lrdv != null) {
	            lrdv.rafraichirTable();
	        }
	        rien();
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout du RDV.");
	    }
	}


}
