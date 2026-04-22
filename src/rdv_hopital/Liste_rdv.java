package rdv_hopital;


import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.ImageIcon;

public class Liste_rdv extends JFrame{
 static final long serialVersionUID = 1L;
	private JTable table;
	private DefaultTableModel tableModel;
	private String type;
	JTextField recherche;
	private TableRowSorter<DefaultTableModel> sorter;
	
	/**
	 * Create the application.
	 */
	public Liste_rdv(String type) {
		this.type=type;

		initialize();
	}

	/**
	 * Initialize the contents of the this.
	 */

	public void initialize() {

		this.setSize(1170, 680);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 140, 1138, 434);
		this.getContentPane().add(scrollPane);

		tableModel = new DefaultTableModel(
				new Object[][] {},
				new String[] {"ID","Nom","Prénom","N° Téléphone","Date","Heure","Service","Médécin","Statut"}
				)
		{
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			public boolean isCellEditable(int row, int column) {
				return column != 0;
			}
		};


		table = new JTable(tableModel);
		table.setFont(new Font("Tahoma", Font.PLAIN, 14));
		sorter = new TableRowSorter<>(tableModel);
		table.setRowSorter(sorter);


		scrollPane.setViewportView(table);
		if ("jour".equals(type)) {
			chargerRdvDuJour();
		} else {
			chargerTousLesRdv();
		}

		tableModel.addTableModelListener(e -> {
			if (e.getType() == TableModelEvent.UPDATE) {
				int row = e.getFirstRow();
				int column = e.getColumn();
				String columnName = table.getColumnName(column);
				Object newValue = tableModel.getValueAt(row, column);
				int id = (int) tableModel.getValueAt(row, 0);

				mettreAJourBase(id, columnName, newValue);
			}
		});

		JButton addrdv = new JButton("Ajouter rendez-vous");
		addrdv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Ajouter_rdv add=new Ajouter_rdv(Liste_rdv.this);
				add.setVisible(true);

			}
		});
		addrdv.setBounds(823, 585, 204, 48);
		addrdv.setFont(new Font("Times New Roman", Font.BOLD, 18));
		this.getContentPane().add(addrdv);

		JButton delrdv = new JButton("Supprimer rendez-vous");
		delrdv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedRow = table.getSelectedRow();
				if (selectedRow >= 0) {
					int id = (int) table.getValueAt(selectedRow, 0);
					int confirm = JOptionPane.showConfirmDialog(null, "Voulez-vous vraiment supprimer ce rendez-vous de la liste?", "Confirmation", JOptionPane.YES_NO_OPTION);
					if (confirm == JOptionPane.YES_OPTION) {
						try {
							Connection con = ConnexionBdd.getConnection();
							String sql = "DELETE FROM rdv_du_jour WHERE id = ?";
							PreparedStatement pst = con.prepareStatement(sql);
							pst.setInt(1, id);
							pst.executeUpdate();
							con.close();
							((DefaultTableModel) table.getModel()).removeRow(selectedRow);
							JOptionPane.showMessageDialog(null, "Rendez-vous supprimé.");
						} catch (Exception ex) {
							ex.printStackTrace();
							JOptionPane.showMessageDialog(null, "Erreur lors de la suppression.");
						}
					}
				} else {
					JOptionPane.showMessageDialog(null, "Veuillez sélectionner un rendez-vous.");
				}
			}
		});

		delrdv.setBounds(518, 585, 236, 48);
		delrdv.setFont(new Font("Times New Roman", Font.BOLD, 18));
		this.getContentPane().add(delrdv);

		String titre = "jour".equals(type) ? "les rendez-vous du jour" : "la liste de tous les rendez-vous";
		JLabel acceuil = new JLabel("Bienvenue, voici " + titre);
		acceuil.setBounds(385, 11, 447, 43);
		acceuil.setFont(new Font("Times New Roman", Font.PLAIN, 22));
		this.getContentPane().add(acceuil);

		JPanel panelrecherche = new JPanel();
		panelrecherche.setBounds(111, 79, 887, 30);
		panelrecherche.setBorder(BorderFactory.createLineBorder(Color.getColor("black"), 1));
		getContentPane().add(panelrecherche);
		panelrecherche.setLayout(new BorderLayout());

		recherche = new JTextField();
		recherche.setFont(new Font("Tahoma", Font.PLAIN, 14));
		recherche.setBounds(201, 75, 707, 32);
		recherche.setBorder(null);
		recherche.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
			public void insertUpdate(javax.swing.event.DocumentEvent e) {
				filtrerTable();
			}
			public void removeUpdate(javax.swing.event.DocumentEvent e) {
				filtrerTable();
			}
			public void changedUpdate(javax.swing.event.DocumentEvent e) {
				filtrerTable();
			}
		});

		panelrecherche.add(recherche,BorderLayout.CENTER);
		recherche.setColumns(10);

		JButton del = new JButton("");
		ImageIcon originaldel = new ImageIcon(Adduser.class.getResource("/icones/del.png"));
		Image scaleddel = originaldel.getImage().getScaledInstance(25,25, Image.SCALE_SMOOTH);
		ImageIcon delete = new ImageIcon(scaleddel);
		del.setIcon(delete);del.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				recherche.setText("");
			}
		});
		//actu.setBounds(1044, 75, 89, 29);
		del.setFocusable(false);
		del.setBorder(null);
		del.setContentAreaFilled(false);
		del.setFocusPainted(false);
		del.setOpaque(false); 
		del.setFont(new Font("Dialog", Font.PLAIN, 14));
		panelrecherche.add(del,BorderLayout.EAST);


	}

	private void chargerTousLesRdv() {
		chargerDepuisRequete("SELECT * FROM rdv");
	}

	private void chargerRdvDuJour() {
		chargerDepuisRequete("SELECT * FROM rdv_du_jour");
	}

	private void chargerDepuisRequete(String sql) {
		try {
			Connection con = ConnexionBdd.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
			ResultSet rs = pst.executeQuery();

			tableModel.setRowCount(0); // clear table

			while (rs.next()) {
				Object[] row = {
						rs.getInt("id"),
						rs.getString("nomPatient"),
						rs.getString("prenomPatient"),
						rs.getString("tel"),
						rs.getDate("daterdv"),
						rs.getTime("heureRdv"),
						rs.getString("service"),
						rs.getString("medecin"),
						rs.getString("statut")
				};
				tableModel.addRow(row);
			}

			con.close();
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Erreur lors du chargement des rendez-vous.");
		}
	}


	public void rafraichirTable() {
		if ("jour".equals(type)) {
			chargerRdvDuJour();
		} else {
			chargerTousLesRdv();
		}
	}
	private void mettreAJourBase(int id, String colonne, Object nouvelleValeur) {
		switch (colonne) {
		case "Nom":
			colonne = "nomPatient"; break;
		case "Prénom":
			colonne = "prenomPatient"; break;
		case "N° Téléphone":
			colonne = "tel"; break;
		case "Date":
			colonne = "daterdv"; break;
		case "Heure":
			colonne = "heureRdv"; break;
		case "Service":
			colonne = "service"; break;
		case "Médécin":
			colonne = "medecin"; break;
		case "Statut":
			colonne="statut";
			break;
		default:
			return; // colonne non autorisée
		}

		String sql = "UPDATE rdv SET " + colonne + " = ? WHERE id = ?";
		try (Connection con = ConnexionBdd.getConnection();
				PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setObject(1, nouvelleValeur);
			pst.setInt(2, id);
			pst.executeUpdate();
			System.out.println("Base mise à jour : " + colonne + " = " + nouvelleValeur + " pour ID " + id);

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Erreur lors de la mise à jour.");
		}
	}
	private void filtrerTable() {
		String texte = recherche.getText();
		if (texte.trim().length() == 0) {
			sorter.setRowFilter(null);
		} else {
			RowFilter<DefaultTableModel, Object> filter = RowFilter.orFilter(
					java.util.Arrays.asList(
							RowFilter.regexFilter("(?i)" + texte, 1),
							RowFilter.regexFilter("(?i)" + texte, 2),
							RowFilter.regexFilter("(?i)" + texte, 6),
							RowFilter.regexFilter("(?i)" + texte, 7)
							)
					);
			sorter.setRowFilter(filter);
		}
	}



}
