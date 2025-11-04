package ui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import controllers.TaskController;
import models.Task;

//A Jpanel for the timer
public class TimerPanel extends JPanel{
	//Variables and buttons
	private final TaskController controller = TaskController.get();
	private ScheduledExecutorService ses;
	private Task current;
	private final JLabel lbl = new JLabel("00:00:00");
	private final JButton start = new JButton("Start");
	private final JButton stop = new JButton("Stop");
	
	public TimerPanel timerPanel;
	
	//Constructor
	public TimerPanel() {
		setLayout(new BorderLayout());
		lbl.setHorizontalAlignment(SwingConstants.CENTER);
		lbl.setFont(lbl.getFont().deriveFont(Font.BOLD, 32f));
		add(lbl, BorderLayout.CENTER);
		
		JPanel south = new JPanel();
		south.add(start);
		south.add(stop);
		add(south, BorderLayout.SOUTH);
		
		start.addActionListener(e -> startTimer(25  * 60));
		stop.addActionListener(e -> stopTimer());
	}
	
	//Voids for the timer
	private void startTimer(int seconds) {
		stopTimer();
		
		if (current == null) {
		    JOptionPane.showMessageDialog(this, "Select a task first");
		    return;
		}
		
		if(current == null) {
			JOptionPane.showMessageDialog(this, "There is no tasks");
			return;
		}
		
		current.setSecondsRemaining(seconds);
		ses = Executors.newSingleThreadScheduledExecutor();
		current.setSecondsRemaining(seconds);
		lbl.setText(fmt(seconds));
		ses.scheduleAtFixedRate(() -> {
			int s = current.getSecondsRemaining();
			if(s <= 0) {
				stopTimer();
				JOptionPane.showMessageDialog(this, "TIMEOUT \n" + current.getTitle());
				return;
			}
			current.setSecondsRemaining(s -1);
			SwingUtilities.invokeLater(() -> lbl.setText(fmt(current.getSecondsRemaining())));
		}, 0, 1, TimeUnit.SECONDS);
	}
	
	public void setTimerPanel(TimerPanel timerPanel) {
	    this.timerPanel = timerPanel;
	}
	
	private void stopTimer() {
		if(ses != null) {
			ses.shutdownNow();
			ses = null;
			controller.save();
		}
	}
	
	public void setCurrentTask(Task task) {
		this.current = task;
		if(task != null) {
			lbl.setText(fmt(task.getSecondsRemaining()));
			
		}else {
			lbl.setText("00:00:00");
		}
	}
	//A format for the string
	private static String fmt(int s){
		int h=s/3600, m=(s%3600)/60, sec=s%60;
		return String.format("%02d:%02d:%02d", h,m,sec);
	}
}
