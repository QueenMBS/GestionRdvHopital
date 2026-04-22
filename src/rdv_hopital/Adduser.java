package rdv_hopital;


import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.ImageIcon;

public class Adduser extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTable table;
	private DefaultTableModel tableModel;
	private TableRowSorter<DefaultTableModel> sorter;
	private All_rdv parentFenetre;

	
	/**
	 * Create the application.
	 */
		public Adduser(All_rdv parent) {
		super(parent, true); 
		initialize();
		this.parentFenetre=parent;
	}
	

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		this.setSize(700, 500);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		getContentPane().setLayout(null);

		JPanel liste = new JPanel();
		liste.setBounds(0, 18, 676, 217);
		liste.setBorder(BorderFactory.createTitledBorder(null,"Liste des utilisateurs",TitledBorder.LEADING,TitledBorder.TOP,null,null));
		getContentPane().add(liste);
		liste.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 26, 656, 180);
		liste.add(scrollPane);
		tableModel = new DefaultTableModel(
				new Object[][] {},
				new String[] {"ID","Nom","Prénom","Nom d'utilisateur","mdp haché"}
				);



				table = new JTable(tableModel);
		table.setFont(new Font("Tahoma", Font.PLAIN, 12));
		sorter = new TableRowSorter<>(tableModel);
		table.setRowSorter(sorter);
		scrollPane.setViewportView(table);
		chargerDepuisRequete();

		JPanel info = new JPanel();
		info.setBounds(0, 246, 676, 217);
		info.setBorder(BorderFactory.createTitledBorder(null,"saisie des utilisateurs",TitledBorder.LEADING,TitledBorder.TOP,null,null));
		getContentPane().add(info);
		info.setLayout(null);

		JLabel nom = new JLabel("Nom");
		nom.setBounds(10, 21, 96, 25);
		nom.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		info.add(nom);

		textField = new JTextField();
		textField.setBounds(177, 23, 436, 23);
		textField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		info.add(textField);
		textField.setColumns(10);

		JLabel prenom = new JLabel("Prénom");
		prenom.setBounds(10, 57, 96, 25);
		prenom.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		info.add(prenom);

		textField_1 = new JTextField();
		textField_1.setBounds(177, 59, 436, 23);
		textField_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		textField_1.setColumns(10);
		info.add(textField_1);

		JLabel username = new JLabel("Nom d'utilisateur");
		username.setBounds(10, 101, 124, 25);
		username.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		info.add(username);

		textField_2 = new JTextField();
		textField_2.setBounds(177, 103, 436, 23);
		textField_2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		textField_2.setColumns(10);
		info.add(textField_2);

		JLabel mdp = new JLabel("Mot de passe");
		mdp.setBounds(10, 138, 96, 25);
		mdp.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		info.add(mdp);

		textField_3 = new JTextField();
		textField_3.setBounds(177, 140, 436, 23);
		textField_3.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		textField_3.setColumns(10);
		info.add(textField_3);

		JButton ajouter = new JButton("");
		ImageIcon originaladd = new ImageIcon(Adduser.class.getResource("/icones/adduser.png"));
		Image scaledadd = originaladd.getImage().getScaledInstance(25,25, Image.SCALE_SMOOTH);
		ImageIcon addu = new ImageIcon(scaledadd);
		ajouter.setIcon(addu);
		ajouter.setBounds(294, 174, 57, 34);
		ajouter.addComponentListener(new ComponentAdapter() {
			
		});
		ajouter.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				ajouteruser();
				rafraichirTable();
				rafraicheformulaire();
			}
		});
		
		ajouter.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		info.add(ajouter);

		JButton supprimer = new JButton("");
		ImageIcon originalsupp = new ImageIcon(Adduser.class.getResource("/icones/sup.png"));
		Image scaledsupp = originalsupp.getImage().getScaledInstance(25,25, Image.SCALE_SMOOTH);
		ImageIcon suppu = new ImageIcon(scaledsupp);
		supprimer.setIcon(suppu);
		supprimer.setBounds(388, 174, 50, 34);
		supprimer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedRow = table.getSelectedRow();
				if (selectedRow >= 0) {
					int id = (int) table.getValueAt(selectedRow, 0);
					int confirm = JOptionPane.showConfirmDialog(null, "Voulez-vous vraiment supprimer ce utilisateur ?", "Confirmation", JOptionPane.YES_NO_OPTION);
					if (confirm == JOptionPane.YES_OPTION) {
						try {
							Connection con = ConnexionBdd.getConnection();
							String sql = "DELETE FROM users WHERE id = ?";
							PreparedStatement pst = con.prepareStatement(sql);
							pst.setInt(1, id);
							pst.executeUpdate();
							con.close();
							((DefaultTableModel) table.getModel()).removeRow(selectedRow);
							JOptionPane.showMessageDialog(null, "utlitlisateur supprimé.");
						} catch (Exception ex) {
							ex.printStackTrace();
							JOptionPane.showMessageDialog(null, "Erreur lors de suppression.");
						}
					}
				} else {
					JOptionPane.showMessageDialog(null, "Veuillez sélectionner un utilisateur.");
				}
			}
		});
		supprimer.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		info.add(supprimer);
		
	}

	public void rafraichirTable() {
		chargerDepuisRequete();
	}
	private void chargerDepuisRequete() {
		String sql="SELECT * FROM users";

		try {
			Connection con = ConnexionBdd.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
			ResultSet rs = pst.executeQuery();

			tableModel.setRowCount(0); // clear table

			while (rs.next()) {
				Object[] row = {
						rs.getInt("id"),
						rs.getString("nom"),
						rs.getString("prenom"),
						rs.getString("username"),
						rs.getString("mdp")
				};
				tableModel.addRow(row);
			}

			con.close();
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Erreur lors du chargement des users.");
		}

	}
	private void ajouteruser() {
		
		if (textField.getText().isEmpty() || textField_1.getText().isEmpty() ||
			    textField_2.getText().isEmpty() || textField_3.getText().isEmpty()) {
			    JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs !");
			    return;
			}

	    try {
	        Connection con = ConnexionBdd.getConnection();
	        String sql = "INSERT INTO users (nom, prenom, username, mdp) VALUES (?, ?, ?,?)";
	        PreparedStatement pst = con.prepareStatement(sql);
	        pst.setString(1, textField.getText());
	        pst.setString(2, textField_1.getText());
	        pst.setString(3, textField_2.getText());
	        pst.setString(4, textField_3.getText());
	        pst.executeUpdate();
	        con.close();
	        JOptionPane.showMessageDialog(this, "utilisateur ajouté !");
	        if (parentFenetre != null) {
	            parentFenetre.rafraichirTable();
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout de l'utilisateur.");
	    }
	}
	private void rafraicheformulaire() {
		textField.setText("");
		textField_1.setText("");
		textField_2.setText("");
		textField_3.setText("");
	}
	
}
