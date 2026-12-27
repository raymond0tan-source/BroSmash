/*
- This code is protected under the Gnu General Public License (Copyleft), 2005 by
- IBM and the Computer Science Teachers of America organization. It may be freely
- modified and redistributed under educational fair use.
 */

import java.awt.Color;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.Timer;

/**
- An abstract Game class which can be built into Pong.<br>
- <br>
- The default controls are for "Player 1" to move with the 'W', 'A', 'S' and
- 'D' keys and attack with the 'X', 'C' and 'V' keys, and "Player 2" to move
- with the arrow keys and attack with the 'I', 'O' and 'P' keys.<br>
- <br>
- Before the Game begins, the <code>setup</code> method is executed. This will
- allow the programmer to add any objects to the game and set them up. When the
- game begins, the <code>act</code> method is executed every millisecond. This
- will allow the programmer to check for user input and respond to it.
- 
- @see GameObject
 */
public abstract class Game extends JFrame {
	private boolean _isSetup = false;
	private boolean _initialized = false;
	private ArrayList _ObjectList = new ArrayList();
	private Timer _t;

	/**
- <code>true</code> if the 'W' key is being held down
	 */
	private boolean p1Up = false;

	/**
- <code>true</code> if the 'S' key is being held down.
	 */
	private boolean p1Down = false;

	/**
- <code>true</code> if the 'A' key is being held down
	 */
	private boolean p1Left = false;

	/**
- <code>true</code> if the 'D' key is being held down.
	 */
	private boolean p1Right = false;

	/**
- <code>true</code> if the 'E' key is being held down.
	 */
	private boolean p1Dash = false;

	/**
- <code>true</code> if the 'X' key is being held down.
	 */
	private boolean p1AtkOne = false;

	/**
- <code>true</code> if the 'C' key is being held down.
	 */
	private boolean p1AtkTwo = false;

	/**
- <code>true</code> if the 'V' key is being held down.
	 */
	private boolean p1AtkThree = false;

	/**
- <code>true</code> if the 'Up Arrow' key is being held down
	 */
	private boolean p2Up = false;

	/**
- <code>true</code> if the 'Down Arrow' key is being held down.
	 */
	private boolean p2Down = false;

	/**
- <code>true</code> if the 'Left Arrow' key is being held down
	 */
	private boolean p2Left = false;

	/**
- <code>true</code> if the 'Right Arrow' key is being held down.
	 */
	private boolean p2Right = false;

	/**
- <code>true</code> if the Right Control key is being held down.
	 */
	private boolean p2Dash = false;

	/**
- <code>true</code> if the 'I' key is being held down.
	 */
	private boolean p2AtkOne = false;

	/**
- <code>true</code> if the 'O' key is being held down.
	 */
	private boolean p2AtkTwo = false;

	/**
- <code>true</code> if the 'P' key is being held down.
	 */
	private boolean p2AtkThree = false;

	/**
- Returns <code>true</code> if the 'W' key is being pressed down
- 
- @return <code>true</code> if the 'W' key is being pressed down
	 */
	public boolean WKeyPressed() {
		return p1Up;
	}

	/**
- Returns <code>true</code> if the 'S' key is being pressed down
- 
- @return <code>true</code> if the 'S' key is being pressed down
	 */
	public boolean SKeyPressed() {
		return p1Down;
	}

	/**
- Returns <code>true</code> if the 'A' key is being pressed down
- 
- @return <code>true</code> if the 'A' key is being pressed down
	 */
	public boolean AKeyPressed() {
		return p1Left;
	}

	/**
- Returns <code>true</code> if the 'D' key is being pressed down
- 
- @return <code>true</code> if the 'D' key is being pressed down
	 */
	public boolean DKeyPressed() {
		return p1Right;
	}

	/**
- Returns <code>true</code> if the 'E' key is being pressed down
- 
- @return <code>true</code> if the 'E' key is being pressed down
	 */
	public boolean EKeyPressed() {
		return p1Dash;
	}

	/**
- Returns <code>true</code> if the 'X' key is being pressed down
- 
- @return <code>true</code> if the 'X' key is being pressed down
	 */
	public boolean XKeyPressed() {
		return p1AtkOne;
	}

	/**
- Returns <code>true</code> if the 'C' key is being pressed down
- 
- @return <code>true</code> if the 'C' key is being pressed down
	 */
	public boolean CKeyPressed() {
		return p1AtkTwo;
	}

	/**
- Returns <code>true</code> if the 'V' key is being pressed down
- 
- @return <code>true</code> if the 'V' key is being pressed down
	 */
	public boolean VKeyPressed() {
		return p1AtkThree;
	}

	/**
- Returns <code>true</code> if the 'Up Arrow' key is being pressed down
- 
- @return <code>true</code> if the 'Up Arrow' key is being pressed down
	 */
	public boolean upKeyPressed() {
		return p2Up;
	}

	/**
- Returns <code>true</code> if the 'Down Arrow' key is being pressed down
- 
- @return <code>true</code> if the 'Down Arrow' key is being pressed down
	 */
	public boolean downKeyPressed() {
		return p2Down;
	}

	/**
- Returns <code>true</code> if the 'Left Arrow' key is being pressed down
- 
- @return <code>true</code> if the 'Left Arrow' key is being pressed down
	 */
	public boolean leftKeyPressed() {
		return p2Left;
	}

	/**
- Returns <code>true</code> if the 'Right Arrow' key is being pressed down
- 
- @return <code>true</code> if the 'Right Arrow' key is being pressed down
	 */
	public boolean rightKeyPressed() {
		return p2Right;
	}

	/**
- Returns <code>true</code> if the Right Control key is being pressed down
- 
- @return <code>true</code> if the Right Control key is being pressed down
	 */
	public boolean rightControlKeyPressed() {
		return p2Dash;
	}

	/**
- Returns <code>true</code> if the 'I' key is being pressed down
- 
- @return <code>true</code> if the 'I' key is being pressed down
	 */
	public boolean IKeyPressed() {
		return p2AtkOne;
	}

	/**
- Returns <code>true</code> if the 'O' key is being pressed down
- 
- @return <code>true</code> if the 'O' key is being pressed down
	 */
	public boolean OKeyPressed() {
		return p2AtkTwo;
	}

	/**
- Returns <code>true</code> if the 'P' key is being pressed down
- 
- @return <code>true</code> if the 'P' key is being pressed down
	 */
	public boolean PKeyPressed() {
		return p2AtkThree;
	}

	/**
- When implemented, this will allow the programmer to initialize the game
- before it begins running
- 
- Adding objects to the game and setting their initial positions should be done
- here.
- 
- @see GameObject
	 */
	public abstract void setup();

	/**
- When the game begins, this method will automatically be executed every
- millisecond
- 
- This may be used as a control method for checking user input and collision
- between any game objects
	 */
	public abstract void act();

	/**
- Sets up the game and any objects.
	 *
- This method should never be called by anything other than a <code>main</code>
- method after the frame becomes visible.
	 */
	public void initComponents() {
		getContentPane().setBackground(Color.BLACK);
		setup();
		for (int i = 0; i < _ObjectList.size(); i++) {
			GameObject o = (GameObject) _ObjectList.get(i);
			o.repaint();
		}
		_t.start();
	}

	/**
- Adds a game object to the screen
- 
- Any added objects will have their <code>act</code> method called every
- millisecond
- 
- @param o the <code>GameObject</code> to add.
- @see GameObject#act()
	 */
	public void add(GameObject o) {
		_ObjectList.add(o);
		getContentPane().add(o);
	}

	/**
- Removes a game object from the screen
- 
- @param o the <code>GameObject</code> to remove
- @see GameObject
	 */
	public void remove(GameObject o) {
		_ObjectList.remove(o);
		getContentPane().remove(o);
	}

	/**
- Sets the millisecond delay between calls to <code>act</code> methods.
- 
- Increasing the delay will make the game run "slower." The default delay is 1
- millisecond.
- 
- @param delay the number of milliseconds between calls to <code>act</code>
- @see Game#act()
- @see GameObject#act()
	 */
	public void setDelay(int delay) {
		_t.setDelay(delay);
	}

	/**
- Sets the background color of the playing field
- 
- The default color is black
- 
- @see java.awt.Color
	 */
	public void setBackground(Color c) {
		getContentPane().setBackground(c);
	}

	/**
- The default constructor for the game.
- 
- The default window size is maximized, defaults to 400x400 when minimized
	 */
	public Game() {
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setSize(400, 400);
		getContentPane().setBackground(Color.BLACK);
		getContentPane().setLayout(null);
		setTitle("BroSmash");

		// Add window listener.
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
		_t = new Timer(1, new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				act();
				for (int i = 0; i < _ObjectList.size(); i++) {
					GameObject o = (GameObject) _ObjectList.get(i);
					o.act();
				}
			}
		});
		addKeyListener(new KeyListener() {
			public void keyTyped(KeyEvent e) {
			}

			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_CONTROL) {
					if (e.getKeyLocation() == KeyEvent.KEY_LOCATION_RIGHT) {
						p2Dash = true;
					}
				} else {
					setKey(e.getKeyCode(), true);
				}
			}

			public void keyReleased(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_CONTROL) {
					if (e.getKeyLocation() == KeyEvent.KEY_LOCATION_RIGHT) {
						p2Dash = false;
					}
				} else {
					setKey(e.getKeyCode(), false);
				}
			}
		});
	}

	/**
- Records whether a control key is being held down
- 
- @param code the key code of the key that was pressed or released
- @param held <code>true</code> if pressed, <code>false</code> if released
	 */
	private void setKey(int code, boolean held) {
		switch (code) {
		// Player 1
		case KeyEvent.VK_W:
			p1Up = held;
			break;
		case KeyEvent.VK_S:
			p1Down = held;
			break;
		case KeyEvent.VK_A:
			p1Left = held;
			break;
		case KeyEvent.VK_D:
			p1Right = held;
			break;
		case KeyEvent.VK_E:
			p1Dash = held;
			break;
		case KeyEvent.VK_X:
			p1AtkOne = held;
			break;
		case KeyEvent.VK_C:
			p1AtkTwo = held;
			break;
		case KeyEvent.VK_V:
			p1AtkThree = held;
			break;
		// Player 2
		case KeyEvent.VK_UP:
			p2Up = held;
			break;
		case KeyEvent.VK_DOWN:
			p2Down = held;
			break;
		case KeyEvent.VK_LEFT:
			p2Left = held;
			break;
		case KeyEvent.VK_RIGHT:
			p2Right = held;
			break;
		case KeyEvent.VK_I:
			p2AtkOne = held;
			break;
		case KeyEvent.VK_O:
			p2AtkTwo = held;
			break;
		case KeyEvent.VK_P:
			p2AtkThree = held;
			break;
		}
	}

	/**
- Starts updates to the game
	 *
- The game should automatically start.
- 
- @see Game#stopGame()
	 */
	public void startGame() {
		_t.start();
	}

	/**
- Stops updates to the game
	 *
- This can act like a "pause" method
- 
- @see Game#startGame()
	 */
	public void stopGame() {
		_t.stop();
	}

	/**
- Displays a dialog that says "Player 1 Wins!"
	 *
	 */
	public void p1Wins() {
		_WinDialog d = new _WinDialog(this, "Player 1 Wins!");
		d.setVisible(true);
	}

	/**
- Displays a dialog that says "Player 2 Wins!"
	 *
	 */
	public void p2Wins() {
		_WinDialog d = new _WinDialog(this, "Player 2 Wins!");
		d.setVisible(true);
	}

	/**
- Gets the pixel width of the visible playing field
- 
- @return a width in pixels
	 */
	public int getFieldWidth() {
		return getContentPane().getBounds().width;
	}

	/**
- Gets the pixel height of the visible playing field
- 
- @return a height in pixels
	 */
	public int getFieldHeight() {
		return getContentPane().getBounds().height;
	}

	class _WinDialog extends JDialog {
		JButton ok = new JButton("OK");

		_WinDialog(JFrame owner, String title) {
			super(owner, title);
			Rectangle r = owner.getBounds();
			setSize(200, 100);
			setLocation(r.x + r.width / 2 - 100, r.y + r.height / 2 - 50);
			getContentPane().add(ok);
			ok.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					_WinDialog.this.setVisible(false);
					System.exit(0);
				}
			});
		}
	}
}