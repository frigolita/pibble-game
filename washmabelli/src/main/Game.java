package main;

public class Game {
	
	private GameWindow gameWindow;
	// private GamePanel gamePanel;
	private MainMenuPanel menuPanel;
	
	//Constructor
	public Game() {
		// gameWindow = new GameWindow();
		// gamePanel = new GamePanel();
		
		menuPanel = new MainMenuPanel();
		gameWindow = new GameWindow(menuPanel);
	}
}
