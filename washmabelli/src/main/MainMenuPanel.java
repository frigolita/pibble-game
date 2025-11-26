package main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;



public class MainMenuPanel extends JPanel{
	
	private Clip clip;
	private boolean isMuted = false;
	
	private Image menuImage;
	
	
		public MainMenuPanel() {
		
		loadMusic();
		playMusicLoop();
	
		menuImage = new ImageIcon(getClass().getResource("/res/zibble menu2.jpg")).getImage();
		// geebleImage = new ImageIcon(getClass().getResource("/res/bulldog-butterfly.png")).getImage(); // GEEBLE PIC BUTTON

		
		setLayout(null);
		
		// FONT
		Font menuButtonFont = new Font("SansSerif", Font.BOLD, 40);
		
		// COLOR OF THE BUTTONS
		Color lightPink = new Color(255, 105, 190);
		Color buttonTextPurple = new Color(138, 43, 226);
		
		
		// PLAY BUTTON
		JButton playButton = new JButton("PLAY");
		playButton.setFont(menuButtonFont);
		playButton.setBackground(lightPink);
		playButton.setBounds(250, 200, 300, 60);
		playButton.setBorderPainted(false);
		add(playButton);
		
		playButton.addActionListener(e -> {
            LevelMenu levelMenu1 = new LevelMenu();

            // Switch the window content
            JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            topFrame.getContentPane().removeAll();
            topFrame.add(levelMenu1);
            topFrame.revalidate();
            topFrame.repaint();
        }); 
		
		// EXIT BUTTON
		JButton exitButton = new JButton("EXIT");
		exitButton.setFont(menuButtonFont);
		exitButton.setBackground(lightPink);
        exitButton.setBounds(250, 300, 300, 60);
        exitButton.setBorderPainted(false);
        add(exitButton);

        exitButton.addActionListener(e -> System.exit(0));
        
        // GEEBLE BUTTON
        JButton geebleButton = new JButton("GEEBLE!!");
        geebleButton.setFont(menuButtonFont);
        geebleButton.setBackground(lightPink);
		geebleButton.setBounds(250, 400, 300, 60);
		geebleButton.setBorderPainted(false);
		add(geebleButton);
		

		
		// MUTE MUSIC BUTTON
		JButton muteButton = new JButton("MUTE");
		muteButton.setFont(menuButtonFont);
		muteButton.setBackground(lightPink);
		muteButton.setBounds(250, 500, 300, 60);
		muteButton.setBorderPainted(false);
		
		muteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                toggleMute(muteButton);
            }
        });
		
		add(muteButton);
		
	}
		private void playMusicLoop() {
		    if (clip != null) {
		        clip.loop(Clip.LOOP_CONTINUOUSLY);
		        clip.start();
		    }
		}

		private void loadMusic() {
	        try {
	            // Load the audio from resources
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(
	                getClass().getResource("/res/The Pibble Theme.wav")
	            );

	            clip = AudioSystem.getClip();
	            clip.open(audioStream);

	        } catch (Exception e) {
	            System.out.println("Failed to load music:");
	            e.printStackTrace();
	        }
	    }
		
		private void toggleMute(JButton button) {
		    if (clip == null) return;

		    if (isMuted) {
		        // Unmute
		        clip.start();
		        clip.loop(Clip.LOOP_CONTINUOUSLY);
		        button.setText("MUTE");
		        isMuted = false;
		    } else {
		        // Mute
		        clip.stop();
		        button.setText("UNMUTE");
		        isMuted = true;
		    }
		}



	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.drawImage(menuImage, 0, 0, getWidth(), getHeight(), null);
}


}
