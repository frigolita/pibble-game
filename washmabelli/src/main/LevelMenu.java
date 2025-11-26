package main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class LevelMenu extends JPanel{
	
	private Image menuLevelImage;
	
	public LevelMenu(){
		
		menuLevelImage = new ImageIcon(getClass().getResource("/res/pibblemenu2.jpg")).getImage();
		
		setLayout(null);
		
		Font font = new Font("SansSerif", Font.BOLD, 40);
        Color lightPink = new Color(255, 105, 190);
        
     // LEVEL 1 BUTTON
        JButton level1 = new JButton("1");
        level1.setBounds(100, 100, 100, 100);
        level1.setBackground(lightPink);
        level1.setFont(font);
        level1.setBorderPainted(false);
        add(level1);

        // LEVEL 2 BUTTON
        JButton level2 = new JButton("LEVEL 2");
        level2.setBounds(100, 250, 100, 100);
        level2.setBackground(lightPink);
        level2.setFont(font);
        level2.setBorderPainted(false);
        add(level2);

        // BACK BUTTON
        JButton back = new JButton("BACK");
        back.setBounds(250, 500, 300, 60);
        back.setBackground(lightPink);
        back.setFont(font);
        back.setBorderPainted(false);
        add(back);

        // Go back to Main Menu
        back.addActionListener(e -> {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            frame.getContentPane().removeAll();
            frame.add(new MainMenuPanel());
            frame.revalidate();
            frame.repaint();
        });
	    }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(menuLevelImage, 0, 0, getWidth(), getHeight(), null);
        
	}

}
