package storage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

public class Settings {
	//Create the file and properties
	private static final File FILE = new File("settings.properties");
	private static final Properties P = new Properties();
	static {load();}
	
	//Load the file
	private static void load() {
		if(FILE.exists()) {
			try(FileInputStream in = new FileInputStream(FILE)) 
				{
					P.load(in);
				}catch(Exception ignored) {
					
				}
		}
	}
	
	//Save the file
	private static void save() {
		try(FileOutputStream out = new FileOutputStream(FILE)){
			P.store(out, "FocusDo settings");
		}catch(Exception ignored) {
			
		}
	}
	
	//The privacy is accepted
	public static boolean isPrivacyAccepted() {
		return Boolean.parseBoolean(P.getProperty("privacy.accepted", "false"));
		
	}
	
	public static void setPrivacyAccepted(boolean v) {
		P.setProperty("Privacy.accepted", String.valueOf(v));
		save();
	}
}
