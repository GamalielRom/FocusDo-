package app;


import app.SpashScreen;

import javax.swing.*;

import utils.Theme;


//Main class to initiate each JFrame 
public class Main {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
		try {
		    UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
		} catch (Exception e) {
		    e.printStackTrace();
		}
		
		Theme.applyDark();
			new SpashScreen(() -> {
			PrivacyDialog.ensureAccepted();
			MainFrame frame = new MainFrame();
			frame.setVisible(true);
			}).showSplash();
		});
	}
}
