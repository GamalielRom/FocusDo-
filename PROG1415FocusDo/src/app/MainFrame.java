package app;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JSplitPane;

import ui.MenuBarFactory;
import ui.TimerPanel;
import ui.TodoPanel;

import javax.swing.*;
import java.awt.*;


public class MainFrame extends JFrame {
	public MainFrame(){
		super("FocusDo – Gama's Studios");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(720, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setJMenuBar(MenuBarFactory.create(this));

        //Initiate the panels 
        TodoPanel todoPanel = new TodoPanel();
        TimerPanel timerPanel = new TimerPanel();
        todoPanel.setTimerPanel(timerPanel);
        
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                todoPanel, timerPanel);
        split.setDividerLocation(420);
        add(split, BorderLayout.CENTER);
	}
}	
