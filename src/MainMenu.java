
/*
 * Raymond Tan
 * 2026-11-02
 * stores code required to make the main menu
 */
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * the main menu that is shown when the game opens, it has a start button, a
 * tutorial button that shows how to play and an exit button, and the background
 * changes depending on which button the mouse is over.
 */
public class MainMenu extends JPanel implements ActionListener {
	private static final double HOVER_GROWTH = 1.1; // buttons grow by 10% while the mouse is over them

	// reference to main game
	private BroSmash game;

	// backgrounds, one for each button the mouse can hover over
	private ImageIcon defaultBackground;
	private ImageIcon startBackground;
	private ImageIcon tutorialBackground;
	private ImageIcon exitBackground;

	private JLabel curBackground; // the label that shows whichever background is being used

	// buttons
	private JButton start;
	private JButton tutorial;
	private JButton exit;

	/**
	 * one listener shared by all of the buttons, it changes the background and
	 * makes the button grow while the mouse is over it
	 */
	private final MouseAdapter buttonHoverListener = new MouseAdapter() {
		// how much the hovered button grew by, so it can shrink back by the same amount
		int changeX;
		int changeY;

		/**
		 * changes the background, the colors and the size of the button the mouse just
		 * entered
		 * 
		 * @param e the mouse event, used to find which button was entered
		 */
		@Override
		public void mouseEntered(MouseEvent e) {
			// grab whichever button the mouse just entered
			JButton button = (JButton) e.getSource();

			// change background depending on which button it is
			if (button == start) {
				curBackground.setIcon(startBackground);

			} else if (button == tutorial) {
				curBackground.setIcon(tutorialBackground);
			} else if (button == exit) {
				curBackground.setIcon(exitBackground);
			}

			// swap the colors of the button
			button.setBackground(Color.WHITE);
			button.setForeground(Color.BLACK);

			// work out how much the button grows by, based on its own size
			changeX = (int) (button.getWidth() * HOVER_GROWTH - button.getWidth());
			changeY = (int) (button.getHeight() * HOVER_GROWTH - button.getHeight());

			// grow from the center of the button
			button.setBounds(button.getX() - (changeX / 2), button.getY() - (changeY / 2), button.getWidth() + changeX,
					button.getHeight() + changeY);

			repaint();
		}

		/**
		 * puts the background, colors and size back to normal when the mouse leaves a
		 * button
		 * 
		 * @param e the mouse event, used to find which button was exited
		 */
		@Override
		public void mouseExited(MouseEvent e) {
			// grab whichever button the mouse just exited
			JButton button = (JButton) e.getSource();

			// reset background
			curBackground.setIcon(defaultBackground);

			// reset colors
			button.setBackground(Color.BLACK);
			button.setForeground(Color.WHITE);

			// shrink back to its original position and size
			button.setBounds(button.getX() + (changeX / 2), button.getY() + (changeY / 2), button.getWidth() - changeX,
					button.getHeight() - changeY);

			repaint();
		}

		/**
		 * changes the button to gray while the mouse is held down on it
		 * 
		 * @param e the mouse event, used to find which button was pressed
		 */
		@Override
		public void mousePressed(MouseEvent e) {
			JButton button = (JButton) e.getSource();
			button.setBackground(Color.LIGHT_GRAY);
		}

		/**
		 * returns the button to its hover color when the click is released
		 * 
		 * @param e the mouse event, used to find which button was released
		 */
		@Override
		public void mouseReleased(MouseEvent e) {
			JButton button = (JButton) e.getSource();
			button.setBackground(Color.WHITE);
		}
	};

	/**
	 * creates the main menu, covering the whole game window
	 * 
	 * @param pong the game that the menu starts when the start button is clicked
	 */
	public MainMenu(BroSmash game) {
		// get reference to the main game
		this.game = game;

		// remove default layout manager so I can use absolute positioning
		setLayout(null);

		// set main menu location, it covers the whole window
		int width = game.getWidth();
		int height = game.getHeight();
		setBounds(0, 0, width, height);

		// set background images
		defaultBackground = loadScaledIcon("MainMenuDefaultBackground.png", width, height);
		startBackground = loadScaledIcon("MainMenuStartBackground.png", width, height);
		tutorialBackground = loadScaledIcon("MainMenuTutorialBackground.png", width, height);
		exitBackground = loadScaledIcon("MainMenuExitBackground.png", width, height);

		// add a game name display
		ImageIcon gameNameImage = new ImageIcon("GameName.png");
		int gameNameWidth = 400;
		int gameNameHeight = 300;
		JLabel gameNameDisplay = new JLabel(gameNameImage);
		gameNameDisplay.setBounds((width - gameNameWidth) / 2, (height - gameNameHeight) / 8, gameNameWidth,
				gameNameHeight);
		add(gameNameDisplay);

		// all three buttons share the same size, x position and font
		String startText = "START GAME";
		int buttonWidth = (int) (width * .4); // make the width 40% of the main menu width
		int buttonHeight = (int) (height * .1); // make the height 10% of the main menu height
		int buttonX = (width - buttonWidth) / 2; // center the buttons horizontally
		int buttonY = (height - buttonHeight) / 2; // center the first button vertically
		int buttonIncrement = (int) (height * .15); // each button is 15% of the height below the last one
		Font buttonFont = new Font("Monospaced", Font.BOLD, buttonWidth / startText.length());

		// create the buttons, each one is one increment below the last
		start = makeButton(startText, buttonX, buttonY, buttonWidth, buttonHeight, buttonFont);
		tutorial = makeButton("TUTORIAL", buttonX, buttonY + buttonIncrement, buttonWidth, buttonHeight, buttonFont);
		exit = makeButton("EXIT", buttonX, buttonY + 2 * buttonIncrement, buttonWidth, buttonHeight, buttonFont);
		add(start);
		add(tutorial);
		add(exit);

		// set background, it is added last so it is drawn behind everything else
		curBackground = new JLabel(defaultBackground);
		curBackground.setBounds(0, 0, width, height);
		add(curBackground);
	}

	/**
	 * loads an image from a file and scales it to the given size
	 * 
	 * @param fileName the name of the image file
	 * @param sizeX    the width to scale the image to
	 * @param sizeY    the height to scale the image to
	 * @return the scaled image as an icon
	 */
	private ImageIcon loadScaledIcon(String fileName, int sizeX, int sizeY) {
		return new ImageIcon(new ImageIcon(fileName).getImage().getScaledInstance(sizeX, sizeY, Image.SCALE_SMOOTH));
	}

	/**
	 * creates a button with the style used by every button in the menu
	 * 
	 * @param text  the text on the button
	 * @param posX  the x position of the button
	 * @param posY  the y position of the button
	 * @param sizeX the width of the button
	 * @param sizeY the height of the button
	 * @param font  the font of the text on the button
	 * @return the finished button
	 */
	private JButton makeButton(String text, int posX, int posY, int sizeX, int sizeY, Font font) {
		JButton button = new JButton(text);

		// create button style, white text on a black button
		button.setForeground(Color.WHITE);
		button.setBackground(Color.BLACK);
		button.setFont(font);
		button.setBounds(posX, posY, sizeX, sizeY);

		// add listeners
		button.addActionListener(this);
		button.addMouseListener(buttonHoverListener);

		// turns off the default light-blue click effect and focus ring
		button.setContentAreaFilled(false);
		button.setOpaque(true);
		button.setFocusPainted(false);
		return button;
	}

	/**
	 * runs when a button is clicked, starts the game, shows the instructions or
	 * closes the program
	 * 
	 * @param e the action event, used to find which button was clicked
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == start) {
			game.startWeaponSelect();
		} else if (e.getSource() == tutorial) {
			ImageIcon icon = new ImageIcon("Instructions.png");

			if (icon.getIconWidth() > 0) {
				// the instructions image loaded, so show it
				JOptionPane.showMessageDialog(this, new JLabel(icon), "How to Play", JOptionPane.PLAIN_MESSAGE);
			} else {
				// the image is missing (for example the jar was moved without it), so show the
				// instructions as text instead
				String instructions = "Player One: Z moves your paddle up, X moves it down.\n"
						+ "Player Two: N moves your paddle up, M moves it down.\n\n"
						+ "Hit the ball past your opponent to score, first to" + " points wins.\n"
						+ "Moving your paddle when the ball hits it changes the angle of the ball.\n\n"
						+ "Random events happen as the game goes on: obstacles appear, extra balls are added,\n"
						+ "paddles get longer and faster, and balls get bigger or smaller.\n"
						+ "Everything goes back to normal after each point.";
				JOptionPane.showMessageDialog(this, instructions, "How to Play", JOptionPane.PLAIN_MESSAGE);
			}
		} else if (e.getSource() == exit) {
			System.exit(0);
		}
	}

}
