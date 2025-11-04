package ui;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import utils.Theme;

public class MenuBarFactory {
	public static JMenuBar create(JFrame owner){
		JMenuBar mb = new JMenuBar();
		JMenu view = new JMenu("Watch");
		JMenuItem inc = new JMenuItem("Increse");
		JMenuItem dec = new JMenuItem("Reduce");
		inc.addActionListener(e -> Theme.bumpFont(+1));
		dec.addActionListener(e -> Theme.bumpFont(-1));
		view.add(inc); view.add(dec);
		mb.add(view);
		return mb;
	}
}
