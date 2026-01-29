package com.example.binarypuzzle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Random;

public class BinaryPuzzleApp extends JFrame {
	private static final int DEFAULT_SIZE = 10;
	private static final int MAX_SIZE = 18;

	private BinaryPuzzle currentPuzzle;
	private BinaryPuzzle solvedPuzzle;
	private int selectedSize = DEFAULT_SIZE;
	private Difficulty selectedDifficulty = Difficulty.MEDIUM;

	private enum Difficulty {
		EASY(0.3), MEDIUM(0.5), HARD(0.7), RANDOM(-1);

		private final double emptyRatio;

		Difficulty(double emptyRatio) {
			this.emptyRatio = emptyRatio;
		}

		public double getEmptyRatio() {
			if (this == RANDOM) {
				Random random = new Random();
				return 0.3 + (random.nextDouble() * 0.6);
			}
			return emptyRatio;
		}
	}

	public BinaryPuzzleApp() {
		setTitle("Binary Puzzle Factory");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(800, 600);
		setLocationRelativeTo(null);

		createMenuBar();
		showWelcomeScreen();
	}

	private void createMenuBar() {
		JMenuBar menuBar = new JMenuBar();

		JMenu difficultyMenu = new JMenu("Difficulty");
		JMenuItem easyItem = new JMenuItem("Easy");
		JMenuItem mediumItem = new JMenuItem("Medium");
		JMenuItem hardItem = new JMenuItem("Hard");
		JMenuItem randomItem = new JMenuItem("Random");

		easyItem.addActionListener(e -> {
			selectedDifficulty = Difficulty.EASY;
			generatePuzzle();
		});

		mediumItem.addActionListener(e -> {
			selectedDifficulty = Difficulty.MEDIUM;
			generatePuzzle();
		});

		hardItem.addActionListener(e -> {
			selectedDifficulty = Difficulty.HARD;
			generatePuzzle();
		});

		randomItem.addActionListener(e -> {
			selectedDifficulty = Difficulty.RANDOM;
			generatePuzzle();
		});

		difficultyMenu.add(easyItem);
		difficultyMenu.add(mediumItem);
		difficultyMenu.add(hardItem);
		difficultyMenu.add(randomItem);

		JMenu sizeMenu = new JMenu("Size");
		for (int size = 4; size <= MAX_SIZE; size += 2) {
			JMenuItem sizeItem = new JMenuItem(size + "x" + size);
			final int puzzleSize = size;
			sizeItem.addActionListener(e -> {
				selectedSize = puzzleSize;
				JOptionPane.showMessageDialog(this, "Size set to " + puzzleSize + "x" + puzzleSize + ". Next puzzle will use this size.");
			});
			sizeMenu.add(sizeItem);
		}

		menuBar.add(difficultyMenu);
		menuBar.add(sizeMenu);
		setJMenuBar(menuBar);
	}

	private void showWelcomeScreen() {
		JPanel welcomePanel = new JPanel(new BorderLayout());
		welcomePanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

		JLabel welcomeLabel = new JLabel("Welcome to the Binary Puzzle Factory!", SwingConstants.CENTER);
		welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
		welcomePanel.add(welcomeLabel, BorderLayout.NORTH);

		JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
		buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));

		JButton easyButton = new JButton("Easy Puzzle");
		JButton mediumButton = new JButton("Medium Puzzle");
		JButton hardButton = new JButton("Hard Puzzle");
		JButton randomButton = new JButton("Random Puzzle");

		easyButton.addActionListener(e -> {
			selectedDifficulty = Difficulty.EASY;
			generatePuzzle();
		});

		mediumButton.addActionListener(e -> {
			selectedDifficulty = Difficulty.MEDIUM;
			generatePuzzle();
		});

		hardButton.addActionListener(e -> {
			selectedDifficulty = Difficulty.HARD;
			generatePuzzle();
		});

		randomButton.addActionListener(e -> {
			selectedDifficulty = Difficulty.RANDOM;
			generatePuzzle();
		});

		buttonPanel.add(easyButton);
		buttonPanel.add(mediumButton);
		buttonPanel.add(hardButton);
		buttonPanel.add(randomButton);

		welcomePanel.add(buttonPanel, BorderLayout.CENTER);

		setContentPane(welcomePanel);
		revalidate();
		repaint();
	}

	private void generatePuzzle() {
		BinaryPuzzleFactory factory = new BinaryPuzzleFactory();
		currentPuzzle = factory.generatePuzzle(selectedSize, selectedDifficulty.getEmptyRatio());

		BinaryPuzzleSolver solver = new BinaryPuzzleSolver();
		solvedPuzzle = new BinaryPuzzle(currentPuzzle);
		solver.solve(solvedPuzzle);

		if (currentPuzzle.isComplete()) {
			showSolvedPuzzle();
		} else {
			showPuzzle();
		}
	}

	private void showPuzzle() {
		JPanel puzzlePanel = new JPanel(new BorderLayout());
		puzzlePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JLabel titleLabel = new JLabel("Binary Puzzle (" + selectedSize + "x" + selectedSize + ")", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
		puzzlePanel.add(titleLabel, BorderLayout.NORTH);

		JPanel gridPanel = createGridPanel(currentPuzzle);
		puzzlePanel.add(gridPanel, BorderLayout.CENTER);

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		JButton solveButton = new JButton("Solve");
		JButton newPuzzleButton = new JButton("New Puzzle");

		solveButton.addActionListener(e -> {
			currentPuzzle = new BinaryPuzzle(solvedPuzzle);
			showSolvedPuzzle();
		});

		newPuzzleButton.addActionListener(e -> {
			JPanel choicePanel = new JPanel(new GridLayout(2, 2, 10, 10));
			JButton easyButton = new JButton("Easy");
			JButton mediumButton = new JButton("Medium");
			JButton hardButton = new JButton("Hard");
			JButton randomButton = new JButton("Random");

			easyButton.addActionListener(ev -> {
				selectedDifficulty = Difficulty.EASY;
				generatePuzzle();
			});

			mediumButton.addActionListener(ev -> {
				selectedDifficulty = Difficulty.MEDIUM;
				generatePuzzle();
			});

			hardButton.addActionListener(ev -> {
				selectedDifficulty = Difficulty.HARD;
				generatePuzzle();
			});

			randomButton.addActionListener(ev -> {
				selectedDifficulty = Difficulty.RANDOM;
				generatePuzzle();
			});

			choicePanel.add(easyButton);
			choicePanel.add(mediumButton);
			choicePanel.add(hardButton);
			choicePanel.add(randomButton);

			JPanel container = new JPanel(new BorderLayout());
			container.add(new JLabel("Select difficulty for new puzzle:", SwingConstants.CENTER), BorderLayout.NORTH);
			container.add(choicePanel, BorderLayout.CENTER);
			container.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

			setContentPane(container);
			revalidate();
			repaint();
		});

		buttonPanel.add(solveButton);
		buttonPanel.add(newPuzzleButton);
		puzzlePanel.add(buttonPanel, BorderLayout.SOUTH);

		setContentPane(puzzlePanel);
		revalidate();
		repaint();
	}

	private void showSolvedPuzzle() {
		JPanel puzzlePanel = new JPanel(new BorderLayout());
		puzzlePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JLabel titleLabel = new JLabel("Solved Puzzle (" + selectedSize + "x" + selectedSize + ")", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
		puzzlePanel.add(titleLabel, BorderLayout.NORTH);

		JPanel gridPanel = createGridPanel(currentPuzzle);
		puzzlePanel.add(gridPanel, BorderLayout.CENTER);

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		JButton newPuzzleButton = new JButton("Generate Another Puzzle");

		newPuzzleButton.addActionListener(e -> {
			JPanel choicePanel = new JPanel(new GridLayout(2, 2, 10, 10));
			JButton easyButton = new JButton("Easy");
			JButton mediumButton = new JButton("Medium");
			JButton hardButton = new JButton("Hard");
			JButton randomButton = new JButton("Random");

			easyButton.addActionListener(ev -> {
				selectedDifficulty = Difficulty.EASY;
				generatePuzzle();
			});

			mediumButton.addActionListener(ev -> {
				selectedDifficulty = Difficulty.MEDIUM;
				generatePuzzle();
			});

			hardButton.addActionListener(ev -> {
				selectedDifficulty = Difficulty.HARD;
				generatePuzzle();
			});

			randomButton.addActionListener(ev -> {
				selectedDifficulty = Difficulty.RANDOM;
				generatePuzzle();
			});

			choicePanel.add(easyButton);
			choicePanel.add(mediumButton);
			choicePanel.add(hardButton);
			choicePanel.add(randomButton);

			JPanel container = new JPanel(new BorderLayout());
			container.add(new JLabel("Select difficulty for new puzzle:", SwingConstants.CENTER), BorderLayout.NORTH);
			container.add(choicePanel, BorderLayout.CENTER);
			container.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

			setContentPane(container);
			revalidate();
			repaint();
		});

		buttonPanel.add(newPuzzleButton);
		puzzlePanel.add(buttonPanel, BorderLayout.SOUTH);

		setContentPane(puzzlePanel);
		revalidate();
		repaint();
	}

	private JPanel createGridPanel(BinaryPuzzle puzzle) {
		int size = puzzle.getSize();
		JPanel gridPanel = new JPanel(new GridLayout(size, size, 1, 1));
		gridPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				BinaryPuzzle.CellValue value = puzzle.getValue(row, col);
				JLabel cellLabel = new JLabel(value.toString(), SwingConstants.CENTER);
				cellLabel.setFont(new Font("Arial", Font.BOLD, 16));
				cellLabel.setOpaque(true);
				cellLabel.setBackground(Color.WHITE);
				cellLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

				if (value == BinaryPuzzle.CellValue.ONE) {
					cellLabel.setForeground(Color.BLUE);
				} else if (value == BinaryPuzzle.CellValue.ZERO) {
					cellLabel.setForeground(Color.RED);
				}

				gridPanel.add(cellLabel);
			}
		}

		return gridPanel;
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			BinaryPuzzleApp app = new BinaryPuzzleApp();
			app.setVisible(true);
		});
	}
}
