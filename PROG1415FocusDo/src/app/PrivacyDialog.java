package app;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import storage.Settings;


//The class that gives the privacy dialog to the app
public class PrivacyDialog {
	public static void ensureAccepted() {
		if(Settings.isPrivacyAccepted()) return;
		
		//JArea
		JTextArea area = new JTextArea(12, 40);
		area.setText(PrivacyPolicyText.TEXT);
		area.setLineWrap(true); 
		area.setWrapStyleWord(true);
		area.setEditable(false);
		area.setCaretPosition(0);
		JScrollPane sp = new JScrollPane(area);
		
		//Acept or not the policy
		int res = JOptionPane.showOptionDialog(null, sp,  "Privacy Policy", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE, null,
				new Object[] {"I Agree", "Decline"}, "I Agree");
		
		if(res == JOptionPane.YES_NO_OPTION) {
			Settings.setPrivacyAccepted(true);
		}else {
			System.exit(0);
		}
		
	}
}

//The text of the policy
class PrivacyPolicyText {
static final String TEXT = "This is a sample privacy policy for the course FocusDo saves tasks locally in files and does not share data By accepting, you consent to the local storage of your tasks and preferences.";

}