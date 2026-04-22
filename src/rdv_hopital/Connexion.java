package rdv_hopital;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

import java.awt.Font;
import java.awt.Image;
import java.security.MessageDigest;

import javax.swing.JTextField;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.ImageIcon;

@SuppressWarnings("serial")
public class Connexion extends JFrame {

	private JTextField usernameField;
	private JPasswordField passwordField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Connexion window = new Connexion();
					window.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Connexion() {
		initialize();
	}


	private void initialize() {
		this.setSize(700, 370);
		this.setResizable(false);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().setLayout(null);

		JLabel lblTitle = new JLabel("Connexion");
		lblTitle.setFont(new Font("Times New Roman", Font.BOLD, 22));
		lblTitle.setBounds(276, 46, 136, 32);
		this.getContentPane().add(lblTitle);

		JLabel lblUsername = new JLabel("Nom d'utilisateur");
		lblUsername.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblUsername.setBounds(10, 119, 184, 32);
		this.getContentPane().add(lblUsername);

		usernameField = new JTextField();
		usernameField.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		usernameField.setBounds(248, 119, 428, 32);
		this.getContentPane().add(usernameField);

		JLabel lblPassword = new JLabel("Mot de passe");
		lblPassword.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblPassword.setBounds(10, 182, 184, 32);
		this.getContentPane().add(lblPassword);

		JButton btnLogin = new JButton("Se connecter");
		btnLogin.setFont(new Font("Times New Roman", Font.BOLD, 18));
		btnLogin.setBounds(218, 279, 194, 39);
		this.getContentPane().add(btnLogin);
		final boolean [] isvisible= {false};
		
		JPanel mdp = new JPanel();
		mdp.setBounds(248, 182, 428, 32);
		mdp.setBorder(BorderFactory.createLineBorder(Color.getColor("black"), 1));
		getContentPane().add(mdp);
		mdp.setLayout(new BorderLayout());
		passwordField = new JPasswordField();
		passwordField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		passwordField.setEchoChar('*');
		mdp.add(passwordField,BorderLayout.CENTER);
		JButton verifier = new JButton("");
		ImageIcon originalvoir = new ImageIcon(Adduser.class.getResource("/icones/voir.png"));
		Image scaledvoir = originalvoir.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
		ImageIcon voir = new ImageIcon(scaledvoir);
		verifier.setIcon(voir);
	//	verifier.setIcon(new ImageIcon(Connexion.class.getResource("/icones/voir.png")));
		verifier.setFocusable(false);
		verifier.setBorder(null);
		verifier.setContentAreaFilled(false);
		verifier.setFocusPainted(false);
		verifier.setOpaque(false); 
		verifier.setFont(new Font("Dialog", Font.PLAIN, 14));
		mdp.add(verifier,BorderLayout.EAST);
		verifier.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				isvisible[0]=!isvisible[0];
				if (isvisible[0]) {
					passwordField.setEchoChar((char)0);
				}
				else {
					passwordField.setEchoChar('*');
				}
			}
		});
		btnLogin.addActionListener(e -> verifierLogin());
	}

	private void verifierLogin() {
		String username = usernameField.getText().trim();
		String password = new String(passwordField.getPassword()).trim();

		try {
			String hashedPassword = hashPassword(password);

			Connection con = ConnexionBdd.getConnection();

			String query = "SELECT 'user' AS role, nom FROM users WHERE username=? AND mdp=? " +
					"UNION " +
					"SELECT 'admin' AS role, nomComplet as nom FROM admin WHERE username=? AND mdp=?";

			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, username);
			pst.setString(2, hashedPassword);
			pst.setString(3, username);
			pst.setString(4, hashedPassword);

			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				String role = rs.getString("role");
				String nom = rs.getString("nom");

				JOptionPane.showMessageDialog(this, "Bienvenue " + " (" + role + ") "+nom);

				this.dispose(); 

				if (role.equals("admin")) {
					
					All_rdv rdv = new All_rdv("tous");
					rdv.setVisible(true);
				} else {
					
					Liste_rdv listeUser = new Liste_rdv("jour");
					JButton tRdv = new JButton("Tous les rendez-vous");
					tRdv.addActionListener(e -> {
						  Liste_rdv fenetreTous = new Liste_rdv("tous");
						    JButton rdvj = new JButton("Rendez-vous du jour");
						    rdvj.addActionListener(evt -> {
						    	listeUser.setVisible(true);
						    	fenetreTous.dispose();
						    });

						    rdvj.setFont(new Font("Times New Roman", Font.BOLD, 18));
						    rdvj.setBounds(212, 585, 236, 48);
						    fenetreTous.getContentPane().add(rdvj);
						    fenetreTous.getContentPane().setLayout(null);
						   fenetreTous.setVisible(true);
						   listeUser.dispose();
					});
					tRdv.setBounds(212, 585, 236, 48);
					tRdv.setFont(new Font("Times New Roman", Font.BOLD, 18));
					listeUser.getContentPane().add(tRdv);
					listeUser.setVisible(true);
				}

			} else {
				JOptionPane.showMessageDialog(this, "Identifiants incorrects", "Erreur", JOptionPane.ERROR_MESSAGE);
			}

			con.close();
		} catch (Exception e) {
			
			JOptionPane.showMessageDialog(this, "Erreur : " + e.getMessage(), "Erreur de connexion", JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
			
		}
	}

	private String hashPassword(String password) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] hash = md.digest(password.getBytes("UTF-8"));
			StringBuilder sb = new StringBuilder();
			for (byte b : hash) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}


}
