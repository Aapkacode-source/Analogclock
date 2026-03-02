package analogclock;

import javax.swing.*;

import com.sun.tools.javac.Main;

import java.awt.*;
import java.net.URL;
import java.time.LocalTime;
import java.util.List;

public class AnalogClock extends JLabel implements Runnable {
    private int hour;
    private int minute;
    private int seconds;
    boolean b = true;
    Thread t;
 
   
    
    public AnalogClock() {
        setPreferredSize(new Dimension(400, 400));
        t = new Thread(this);
        t.start();
        setFocusable(true);
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d= (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw clock circle
        g2d.setColor(Color.GREEN);
        g2d.fillRect(0, 0, 400, 400);
        g2d.setColor(Color.black);
        g2d.fillOval(20,20,360,360);
        g2d.setColor(Color.lightGray);
        g2d.fillOval(60,60,280,280);

        //Draw hour hand
        int hourAngle =(hour % 12 +minute/60)*30;
        g2d.setColor(Color.black);
        g2d.setStroke(new BasicStroke(5));
        g2d.drawLine(200,200,(int) (200+100*Math.sin(Math.toRadians(hourAngle))),(int)(200-100*Math.cos(Math.toRadians(hourAngle))));

        //Draw minute hand
        int minuteAngle =minute*6;
        g2d.setColor(Color.black);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(200,200,(int) (200+130*Math.sin(Math.toRadians(minuteAngle))),(int)(200-130*Math.cos(Math.toRadians(minuteAngle))));

        //Draw second hand
        int secondAngle =seconds*6;
        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(1));
        g2d.drawLine(200,200,(int) (200+150*Math.sin(Math.toRadians(secondAngle))),(int)(200-150*Math.cos(Math.toRadians(secondAngle))));

        g.setColor(Color.blue);
        g.setFont(new Font("Arial", Font.ITALIC, 20));
        g.drawString("Created By ABHISHEK",100,150);
        g.setColor(Color.orange);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("1.",(int) (200+150*Math.sin(Math.toRadians(30))),(int)(200-150*Math.cos(Math.toRadians(30))));
        g.drawString("2.", (int) (200+150*Math.sin(Math.toRadians(60))),(int)(200-150*Math.cos(Math.toRadians(60))));
        g.drawString("3.",  (int) (200+150*Math.sin(Math.toRadians(95))),(int)(200-150*Math.cos(Math.toRadians(95))));
        g.drawString("4.",  (int) (200+150*Math.sin(Math.toRadians(127))),(int)(200-150*Math.cos(Math.toRadians(127))));
        g.drawString("5.", (int) (200+170*Math.sin(Math.toRadians(155))),(int)(200-170*Math.cos(Math.toRadians(155))));
        g.drawString("6.",  (int) (200+170*Math.sin(Math.toRadians(182))),(int)(200-170*Math.cos(Math.toRadians(182))));
        g.drawString("7.",  (int) (200+170*Math.sin(Math.toRadians(210))),(int)(200-170*Math.cos(Math.toRadians(210))));
        g.drawString("8.",  (int) (200+170*Math.sin(Math.toRadians(240))),(int)(200-170*Math.cos(Math.toRadians(240))));
        g.drawString("9.",  (int) (200+170*Math.sin(Math.toRadians(265))),(int)(200-170*Math.cos(Math.toRadians(265))));
        g.drawString("10.",  (int) (200+170*Math.sin(Math.toRadians(295))),(int)(200-170*Math.cos(Math.toRadians(295))));
        g.drawString("11.",  (int) (200+160*Math.sin(Math.toRadians(320))),(int)(200-160*Math.cos(Math.toRadians(320))));
        g.drawString("12.",  (int) (200+150*Math.sin(Math.toRadians(355))),(int)(200-150*Math.cos(Math.toRadians(355))));
        g2d.setColor(Color.orange);
        g2d.fillOval(195,195,10,10);

    }
    

    public static void main(String[] args) {
        JFrame frame = new JFrame("Clock");
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new AnalogClock());
        
        ClassLoader cld= Main.class.getClassLoader();
        URL reurl= cld.getResource("res/Analog icon.ico");
       
          
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }
    @Override
    public void run() {
        while (b) {
            LocalTime  time=LocalTime.now();
            hour=time.getHour();
            minute=time.getMinute();
            seconds=time.getSecond();
            try {
                    Thread.sleep(1000);
                    repaint();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

}
