package app;

import java.awt.*;

public class App {
	Frame mainFrame;
	public App() {
		// Frame Created
	}
	
	public void showBattleView() {
		mainFrame = new Frame();
		mainFrame.setSize(500, 500);
        mainFrame.setLayout(null);
        mainFrame.setVisible(true);
	}
}
