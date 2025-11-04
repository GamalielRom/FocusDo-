package app;

import java.awt.BorderLayout;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JWindow;
import javax.swing.SwingUtilities;

public class SpashScreen {
	
	
    private final Runnable onFinish;
    public SpashScreen(Runnable onFinish){ 
        this.onFinish = onFinish; 
    }

    //This is the Splash Screen for the loading screen
    public void showSplash(){
        JWindow splash = new JWindow();
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setStringPainted(true);
        JPanel p = new JPanel(new BorderLayout());
        p.add(new JLabel("  FocusDo loading..."), BorderLayout.NORTH);
        p.add(bar, BorderLayout.SOUTH);
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        splash.add(p);
        splash.setSize(300,100);
        splash.setLocationRelativeTo(null);
        splash.setVisible(true);

        ExecutorService exec = Executors.newSingleThreadExecutor();
        exec.submit(() -> {
            for(int i=0;i<=100;i+=5){
                try{ Thread.sleep(50); } catch(InterruptedException ignored){}
                final int v=i;
                SwingUtilities.invokeLater(() -> bar.setValue(v));
            }

          
            SwingUtilities.invokeLater(() -> {
                splash.setVisible(false);
                splash.dispose();
                onFinish.run();
            });

            exec.shutdown();
        });
    }
}
