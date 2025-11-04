package utils;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.UIManager;

public class Theme {
	
	//This is the void that I call in the main.java for the colors and style
	public static void applyDark(){
		 	Color background = new Color(24, 26, 27);       
		 	Color bg = new Color(28, 33, 40);    
	        Color panel = new Color(37, 42, 50); 
	        Color accent = new Color(0, 168, 232); 
	        Color text = new Color(235, 235, 235);
	        Color button = new Color(45, 50, 58);

	        UIManager.put("control", panel);
	        UIManager.put("info", panel);
	        UIManager.put("nimbusBase", bg);
	        UIManager.put("nimbusBlueGrey", bg);
	        UIManager.put("text", text);

	        UIManager.put("Panel.background", panel);
	        UIManager.put("Viewport.background", panel);
	        UIManager.put("Label.foreground", text);
	        UIManager.put("Button.background", button);
	        UIManager.put("Button.foreground", text);
	        UIManager.put("Button.select", accent);
	        UIManager.put("Button.focus", accent);

	        UIManager.put("TextField.background", new Color(55, 60, 70));
	        UIManager.put("TextField.foreground", text);
	        UIManager.put("TextArea.background", new Color(55, 60, 70));
	        UIManager.put("TextArea.foreground", text);

	        UIManager.put("MenuBar.background", bg);
	        UIManager.put("Menu.foreground", text);
	        UIManager.put("Menu.background", bg);
	        UIManager.put("MenuItem.background", panel);
	        UIManager.put("MenuItem.foreground", text);

	        UIManager.put("ProgressBar.background", panel);
	        UIManager.put("ProgressBar.foreground", accent);
	        UIManager.put("List.background", new Color(40, 45, 53));
	        UIManager.put("List.foreground", text);
	        UIManager.put("List.selectionBackground", accent);
	        UIManager.put("List.selectionForeground", Color.BLACK);
	        
	        UIManager.put("OptionPane.background", panel);
	        UIManager.put("OptionPane.messageForeground", text);
	        UIManager.put("OptionPane.foreground", text);
	        UIManager.put("OptionPane.border", BorderFactory.createLineBorder(accent));

	        UIManager.put("Panel.background", panel); 
	        UIManager.put("TextField.caretForeground", accent);

	        UIManager.put("TextField.border", BorderFactory.createLineBorder(accent.darker(), 1));
	        UIManager.put("TextField.inactiveForeground", text.brighter());
	        	
	        //Global font
	        Font base = new Font("Segoe UI", Font.PLAIN, 13);
	        java.util.List<Object> keys = new java.util.ArrayList<>(UIManager.getLookAndFeelDefaults().keySet());
	        for (Object key : keys) {
	            Object val = UIManager.get(key);
	            if (val instanceof Font) {
	                UIManager.put(key, base);
            }
        }
    }



	public static void bumpFont(int delt) {
		for(Object key: UIManager.getLookAndFeelDefaults().keySet()){
			Object val = UIManager.get(key);
				if(val instanceof Font){
				Font f=(Font)val; UIManager.put(key, f.deriveFont((float)Math.max(10, f.getSize() + delt)));
			}
		}
		JFrame.getFrames();
	}
	
	
}
