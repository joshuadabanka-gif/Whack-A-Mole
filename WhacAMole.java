import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;
import java.awt.Color;

public class WhacAMole{

	int boardwidth = 600;
	int boardheight = 650;// 50 extra for the text at the top

	JFrame frame = new JFrame("Mario: Whac A Mole");
	JLabel textLabel = new JLabel();
	JPanel textPanel = new JPanel();
	JPanel boardPanel = new JPanel();

	JButton[]board = new JButton[16];
	ImageIcon moleIcon;
	ImageIcon plantIcon;

	JButton currMoleTile;
	JButton currPlantTile;

	Random random = new Random();

	// ADDED COLOR LIBRARY
	Color[] colors = {
		Color.GREEN,
		Color.BLUE,
		Color.YELLOW,
		Color.ORANGE,
		Color.PINK,
		Color.CYAN,
		Color.MAGENTA
	};

	int colorIndex = 0;

	Timer setMoleTimer;
	Timer setPlantTimer;
	int Score = 0;

	WhacAMole(){

		//frame.setVisible(true);
		frame.setSize(boardwidth, boardheight);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new BorderLayout());

		//creating the header and giving it a font
		textLabel.setFont(new Font("Arial", Font.PLAIN, 50));
		textLabel.setHorizontalAlignment(JLabel.CENTER);
		textLabel.setText("Score:0");
		textLabel.setOpaque(true);

		//making the header and title i guess go to the top
		textPanel.setLayout(new BorderLayout());
		textPanel.add(textLabel);
		frame.add(textPanel, BorderLayout.NORTH);

		//this is for the grids perparing for the buttons
		boardPanel.setLayout(new GridLayout(4, 4));
		//boardPanel.setBackground(Color.yellow);
		frame.add(boardPanel);

		//plantIcon = new ImageIcon(getClass().getResource("./piranha.png"));
		Image plantImg =  new ImageIcon(getClass().getResource("./piranha.png")).getImage();
		plantIcon = new ImageIcon(plantImg.getScaledInstance(150, 150, java.awt.Image.SCALE_SMOOTH));

		//mole version
		Image moleImg =  new ImageIcon(getClass().getResource("./monty.png")).getImage();
		moleIcon = new ImageIcon(moleImg.getScaledInstance(150, 150, java.awt.Image.SCALE_SMOOTH));

		for(int i = 0; i < 16; i++){

			JButton tile = new JButton();

			board[i] = tile;

			// CHANGED THIS
			tile.setBackground(colors[colorIndex]);

			boardPanel.add(tile);

			tile.setFocusable(false);

			//tile.setIcon(moleIcon);

			tile.addActionListener(new ActionListener() {

				public void actionPerformed(ActionEvent e) {

					JButton tile = (JButton) e.getSource();

					if(tile == currMoleTile) {

						Score += 10;

						textLabel.setText("Score:" + Integer.toString(Score));

						// ADDED COLOR CHANGE
						colorIndex++;

						if(colorIndex >= colors.length) {
							colorIndex = 0;
						}

						for(int i = 0; i < 16; i++) {
							board[i].setBackground(colors[colorIndex]);
						}
					}

					else if (tile == currPlantTile) {

						// ADDED RED GAME OVER TILE
						tile.setBackground(Color.RED);

						textLabel.setText("Game is Over:" + Integer.toString(Score));

						setMoleTimer.stop();
						setPlantTimer.stop();

						for(int i = 0; i < 16; i++) {
							board[i].setEnabled(false);
						}
					}
				}
			});
		}

		//mole and speed
		setMoleTimer = new Timer(1000, new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				if (currMoleTile != null) {

					currMoleTile.setIcon(null);
					currMoleTile = null;
				}

				//randomly select another tile
				int num = random.nextInt(16); //be from 0-15

				JButton tile = board[num];

				//if tile is occupied skip tile
				if(currPlantTile == tile)return;

				//set tile to mole
				currMoleTile = tile;
				currMoleTile.setIcon(moleIcon);
			}
		});

		//plant and speed
		setPlantTimer = new Timer(1500, new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				if (currPlantTile != null) {

					currPlantTile.setIcon(null);
					currPlantTile = null;
				}

				int num = random.nextInt(16); //be from 0-15

				JButton tile = board[num];

				//if tile is occupied skip tile
				if(currMoleTile == tile)return;

				currPlantTile = tile;
				currPlantTile.setIcon(plantIcon);
			}
		});

		setMoleTimer.start();
		setPlantTimer.start();

		frame.setVisible(true);
	}
}