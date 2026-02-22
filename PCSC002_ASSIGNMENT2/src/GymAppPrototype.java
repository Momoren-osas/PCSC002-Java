import javax.swing.*;
import java.awt.*;

public class GymAppPrototype {
	JFrame f;
	public GymAppPrototype() {
		f = new JFrame("Gym Statistics");
		
		JPanel cards = new JPanel(new GridLayout(3,2,20,20));
		cards.setBackground(new Color(12,12,12));
		cards.setOpaque(true);
		
		String[] cardPaths = {
				"D:\\Gym App\\Calorie.png", "D:\\Gym App\\Workout.png", "D:\\Gym App\\Heartrate.png", 
				"D:\\Gym App\\BloodOxygen.png", "D:\\Gym App\\Steps.png", "D:\\Gym App\\Stress.png"
		};
		for (String paths : cardPaths) {
			ImageIcon card = new ImageIcon(paths);
			Image img = card.getImage().getScaledInstance(188, 209, Image.SCALE_SMOOTH);
			JButton button = new JButton(new ImageIcon(img));
			button.setFocusPainted(true);
            button.setBorderPainted(false);
            button.setContentAreaFilled(false);
            button.setSize(180,150);
			cards.add(button);
		}
		f.add(cards,BorderLayout.CENTER);
		
		JPanel bottomNav = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
		bottomNav.setBackground(new Color(30,30,30));
		
		String[] navIcon = {
				"D:\\Gym App\\Home.png","D:\\Gym App\\Calender.png","D:\\Gym App\\member.png","D:\\Gym App\\Stats.png"
		};
		for (String iconPath : navIcon) {
			ImageIcon icon = new ImageIcon(iconPath);
            Image img = icon.getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH);
            JButton navButton = new JButton(new ImageIcon(img));
            navButton.setFocusPainted(true);
            navButton.setBorderPainted(false);
            navButton.setContentAreaFilled(false);
            bottomNav.add(navButton);
		}
		f.add(bottomNav,BorderLayout.SOUTH);
		
		JPanel topPanel = new JPanel(new BorderLayout());
		topPanel.setBackground(new Color(12,12,12));
		
		JLabel titleLabel = new JLabel("Activity");
        titleLabel.setForeground(new Color(189,248,48));
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 0, 0));
        topPanel.add(titleLabel, BorderLayout.CENTER);
        
        JButton profileButton = new JButton();
        ImageIcon profileIcon = new ImageIcon("D:\\Gym App\\profile.png");
        Image img = profileIcon.getImage().getScaledInstance(45, 45, Image.SCALE_SMOOTH);
        profileButton.setIcon(new ImageIcon(img));
        profileButton.setFocusPainted(true);
        profileButton.setBorderPainted(false);
        profileButton.setContentAreaFilled(false);
        profileButton.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 20));
        topPanel.add(profileButton, BorderLayout.EAST);
        f.add(topPanel,BorderLayout.NORTH);
		
		f.setSize(400,825);
		f.setVisible(true);
		f.setLocationRelativeTo(null);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setResizable(false);
		f.getContentPane().setBackground(new Color(12,12,12));
	}
	public static void main(String[]args) {
		new GymAppPrototype();
	}
}
