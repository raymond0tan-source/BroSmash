/*
- Jimmy Makedon
- 2026-11-02
- stores code required to make the weapon select screen
 */
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
- the weapon select screen, with 3 circular buttons on the left and 3 on the
- right that grow when hovered over over a single default background and cannot
- be pressed yet.
 */
public class WeaponSelect extends JPanel implements ActionListener {
	private static final double HOVER_GROWTH = 1.1; // buttons grow by 10% while the mouse is over them

	// reference to main game
	private BroSmash game;

	private ImageIcon defaultBackground;
	private JLabel curBackground; // the label that shows the default background

	// 3 buttons on the left, 3 on the right
	private JButton left1;
	private JButton left2;
	private JButton left3;
	private JButton right1;
	private JButton right2;
	private JButton right3;
	private JButton play; // Jimmy this is the actual play button, make it look better later

	/**
- one listener shared by all of the buttons, it makes the button grow while the
- mouse is over it
	 */
	private final MouseAdapter buttonHoverListener = new MouseAdapter() {
		// how much the hovered button grew by, so it can shrink back by the same amount
		int changeX;
		int changeY;

		/**
- changes the colors and size of the button the mouse just entered
		 *
- @param e the mouse event, used to find which button was entered
		 */
		@Override
		public void mouseEntered(MouseEvent e) {
			JButton button = (JButton) e.getSource();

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
- puts the colors and size back to normal when the mouse leaves a button
		 *
- @param e the mouse event, used to find which button was exited
		 */
		@Override
		public void mouseExited(MouseEvent e) {
			JButton button = (JButton) e.getSource();

			// reset colors
			button.setBackground(Color.BLACK);
			button.setForeground(Color.WHITE);

			// shrink back to its original position and size
			button.setBounds(button.getX() + (changeX / 2), button.getY() + (changeY / 2), button.getWidth() - changeX,
					button.getHeight() - changeY);

			repaint();
		}
	};

	/**
- creates the weapon select screen, covering the whole game window
	 *
- @param game the main game window
	 */
	public WeaponSelect(BroSmash game) {
		this.game = game;

		// remove default layout manager so I can use absolute positioning
		setLayout(null);

		int width = game.getWidth();
		int height = game.getHeight();
		setBounds(0, 0, width, height);

		// add a game name display
		ImageIcon gameNameImage = new ImageIcon("GameName.png");
		int gameNameWidth = 400;
		int gameNameHeight = 300;
		JLabel gameNameDisplay = new JLabel(gameNameImage);
		gameNameDisplay.setBounds((width - gameNameWidth) / 2, (height - gameNameHeight) / 8, gameNameWidth,
				gameNameHeight);
		add(gameNameDisplay);

		// circular button sizing for 3 buttons on the left and 3 on the right
		String sampleText = "SLOT 1";
		int diameter = Math.min((int) (width * 0.14), (int) (height * 0.18));
		int leftX = (int) (width * 0.15);
		int rightX = width - leftX - diameter;
		int topY = (int) (height * 0.25);
		int verticalGap = (int) (height * 0.22);
		Font buttonFont = new Font("Monospaced", Font.BOLD, Math.max(12, diameter / sampleText.length()));

		// 3 buttons on the left
		left1 = makeButton("1", leftX, topY, diameter, buttonFont);
		left2 = makeButton("2", leftX, topY + verticalGap, diameter, buttonFont);
		left3 = makeButton("3", leftX, topY + 2 * verticalGap, diameter, buttonFont);

		// 3 buttons on the right
		right1 = makeButton("4", rightX, topY, diameter, buttonFont);
		right2 = makeButton("5", rightX, topY + verticalGap, diameter, buttonFont);
		right3 = makeButton("6", rightX, topY + 2 * verticalGap, diameter, buttonFont);

		play = makeButton("PLAY", width / 2 - diameter, topY + verticalGap, diameter * 2, buttonFont);

		add(left1);
		add(left2);
		add(left3);
		add(right1);
		add(right2);
		add(right3);
		add(play);

		// set default background if available
		ImageIcon rawBg = new ImageIcon("WeaponSelectDefaultBackground.png");
		if (rawBg.getIconWidth() > 0) {
			defaultBackground = loadScaledIcon("WeaponSelectDefaultBackground.png", width, height);
			curBackground = new JLabel(defaultBackground);
		} else {
			curBackground = new JLabel();
			curBackground.setOpaque(true);
			curBackground.setBackground(Color.BLACK);
		}
		curBackground.setBounds(0, 0, width, height);
		add(curBackground);
	}

	/**
- loads an image from a file and scales it to the given size
	 *
- @param fileName the name of the image file
- @param sizeX    the width to scale the image to
- @param sizeY    the height to scale the image to
- @return the scaled image as an icon
	 */
	private ImageIcon loadScaledIcon(String fileName, int sizeX, int sizeY) {
		return new ImageIcon(new ImageIcon(fileName).getImage().getScaledInstance(sizeX, sizeY, Image.SCALE_SMOOTH));
	}

	/**
- creates an unpressable circular button that still responds to hover
	 *
- @param text     the text on the button
- @param posX     the x position of the button
- @param posY     the y position of the button
- @param diameter the width and height of the circle
- @param font     the font of the text on the button
- @return the finished button
	 */
	private JButton makeButton(String text, int posX, int posY, int diameter, Font font) {
		CircleButton button = new CircleButton(text);

		button.setForeground(Color.WHITE);
		button.setBackground(Color.BLACK);
		button.setFont(font);
		button.setBounds(posX, posY, diameter, diameter);

		// keep unpressable while still allowing hover growth
		// button.setEnabled(true);
		button.addActionListener(this);
		button.addMouseListener(buttonHoverListener);

		button.setContentAreaFilled(false);
		button.setOpaque(false);
		button.setFocusPainted(false);
		button.setBorderPainted(false);
		return button;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// buttons are disabled/unpressable for now
		if (e.getSource() == play) {
			game.startGame();
		}
	}

	/**
- custom JButton drawn as a circle
	 */
	private static class CircleButton extends JButton {
		public CircleButton(String text) {
			super(text);
		}

		@Override
		protected void paintComponent(Graphics g) {
			Graphics2D g2 = (Graphics2D) g.create();
			g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

			int size = Math.min(getWidth(), getHeight());
			int x = (getWidth() - size) / 2;
			int y = (getHeight() - size) / 2;
			Shape circle = new Ellipse2D.Float(x, y, size, size);

			g2.setColor(getBackground());
			g2.fill(circle);

			g2.setColor(getForeground());
			g2.setStroke(new BasicStroke(2f));
			g2.draw(circle);

			g2.setFont(getFont());
			FontMetrics fm = g2.getFontMetrics();
			String text = getText();
			int textX = (getWidth() - fm.stringWidth(text)) / 2;
			int textY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
			g2.drawString(text, textX, textY);

			g2.dispose();
		}
	}
}