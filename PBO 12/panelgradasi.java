package koneksidatabase;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class panelgradasi extends JPanel {
    
    public panelgradasi() {
        setOpaque(false); 
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color warnaAwal = new Color(224, 64, 251);   
        Color warnaAkhir = new Color(0, 229, 255);  

        GradientPaint gp = new GradientPaint(0, 0, warnaAwal, getWidth(), getHeight(), warnaAkhir);
        
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }
}