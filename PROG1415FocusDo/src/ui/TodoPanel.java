package ui;

import ui.TimerPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.event.ListSelectionEvent;

import controllers.TaskController;
import models.Task;

//The main panel
public class TodoPanel extends JPanel {
	private final TaskController controller = TaskController.get();
	private final DefaultListModel<Task> model = new DefaultListModel<>();
	private final JList<Task> list = new JList<>(model);
	private TimerPanel timerPanel;
	
	public TodoPanel() {
		setLayout(new BorderLayout());
		JLabel title = new JLabel("Tasks");
		title.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
		add(title, BorderLayout.NORTH);
		
		list.setCellRenderer((JList<? extends Task> l, Task t, int i, boolean sel, boolean focus) -> {
			JLabel lab = new JLabel((t.isCompleted()?"Done ":"Not Done: ") + t.getTitle());
			lab.setOpaque(true);
			lab.setBackground(sel? new Color(30,30,30) : new Color(20,20,20));
			lab.setForeground(Color.WHITE);
			lab.setBorder(BorderFactory.createEmptyBorder(6,10,6,10));
			return lab;
		});
		
		list.getAccessibleContext().setAccessibleName("List of tasks");
		add(new JScrollPane(list), BorderLayout.CENTER);
		
		JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JButton add = new JButton("Add");
		JButton edit = new JButton("Edit");
		JButton del = new JButton("Delete");
		JButton done = new JButton("Check");
		add.getAccessibleContext().setAccessibleName("Add task button");
		edit.getAccessibleContext().setAccessibleName("Edit task button");
		del.getAccessibleContext().setAccessibleName("Delete task button");
		done.getAccessibleContext().setAccessibleName("Mark completed button");
		buttons.add(add);
		buttons.add(edit);
		buttons.add(del);
		buttons.add(done);
		add(buttons, BorderLayout.SOUTH);
		list.setFocusable(true);
		list.setSelectionBackground(new Color(0, 184, 212));
		list.setSelectionForeground(Color.BLACK);
		
		refresh();
		
		add.addActionListener(e -> {
			String t  = JOptionPane.showInputDialog(this, "Task Title");
			
			if(t != null && !t.isBlank()) {
				controller.add(new Task(t));
				refresh();
			}
		});
		
		//Event listener for the buttons
		edit.addActionListener(e -> {
			Task sel = list.getSelectedValue(); if(sel==null) return;
			String n = JOptionPane.showInputDialog(this, "New Title", sel.getTitle());
			if(n!=null && !n.isBlank()){ sel.setTitle(n); controller.save(); refresh(); }
		});
		
		del.addActionListener(e -> {
			Task sel = list.getSelectedValue();
			if(sel == null) return;
			controller.remove(sel);
			refresh();
		});
		
		done.addActionListener(e -> {
			Task sel = list.getSelectedValue();
			if(sel == null) return;
			sel.setCompleted(!sel.isCompleted());
		});
		
		list.addListSelectionListener((ListSelectionEvent e) -> {
		    if (!e.getValueIsAdjusting() && timerPanel != null) {
		        Task selected = list.getSelectedValue();
		        timerPanel.setCurrentTask(selected);
		    }
		});
		
	}
	//Refresh the list
	private void refresh() {
		model.clear();
		for(Task t: controller.list()) {
			model.addElement(t);
		}
	}
	
	public void setTimerPanel(TimerPanel timerPanel) {
	    this.timerPanel = timerPanel;
	}
}
