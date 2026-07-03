package assignment2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;


public class RadioButtonDemo extends JFrame implements ActionListener {

    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private ButtonGroup petGroup;
    private JLabel imageLabel;

    private final String[] petNames = {"Bird", "Cat", "Dog", "Rabbit", "Pig"};
    private final String[] imagePaths = {
        "images/bird.png",
        "images/cat.png",
        "images/dog.png",
        "images/rabbit.png",
        "images/pig.png"
    };

    private static final int IMAGE_WIDTH = 280;
    private static final int IMAGE_HEIGHT = 280;

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(230, 230, 230));

        // ===== LEFT: Radio Buttons =====
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
        radioPanel.setBackground(new Color(230, 230, 230));
        radioPanel.setBorder(BorderFactory.createTitledBorder("Select a Pet"));

        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        // Pig selected by default
        pigButton.setSelected(true);

        // Add listeners
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        // Group buttons
        petGroup = new ButtonGroup();
        petGroup.add(birdButton);
        petGroup.add(catButton);
        petGroup.add(dogButton);
        petGroup.add(rabbitButton);
        petGroup.add(pigButton);

        // Add to panel
        radioPanel.add(birdButton);
        radioPanel.add(Box.createVerticalStrut(8));
        radioPanel.add(catButton);
        radioPanel.add(Box.createVerticalStrut(8));
        radioPanel.add(dogButton);
        radioPanel.add(Box.createVerticalStrut(8));
        radioPanel.add(rabbitButton);
        radioPanel.add(Box.createVerticalStrut(8));
        radioPanel.add(pigButton);

        // ===== CENTER: Image Display =====
        JPanel imagePanel = new JPanel(new GridBagLayout());
        imagePanel.setBackground(Color.WHITE);
        imagePanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imagePanel.add(imageLabel);

        // ===== BOTTOM: Show Selection Button =====
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(230, 230, 230));

        JButton showButton = new JButton("Show My Selection");
        showButton.setFont(new Font("Arial", Font.BOLD, 12));
        showButton.addActionListener(e -> showSelection());
        bottomPanel.add(showButton);

        // Assemble
        mainPanel.add(radioPanel, BorderLayout.WEST);
        mainPanel.add(imagePanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Show default image (Pig)
        updateImage(4);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JRadioButton source = (JRadioButton) e.getSource();
        String selected = source.getText();

        for (int i = 0; i < petNames.length; i++) {
            if (petNames[i].equals(selected)) {
                updateImage(i);
                break;
            }
        }

        // Show message box
        JOptionPane.showMessageDialog(
            this,
            "You selected: " + selected,
            "Pet Selection",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showSelection() {
        String selected = getSelectedPet();
        if (selected != null) {
            JOptionPane.showMessageDialog(
                this,
                "You selected: " + selected,
                "Pet Selection",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private String getSelectedPet() {
        if (birdButton.isSelected()) return "Bird";
        if (catButton.isSelected()) return "Cat";
        if (dogButton.isSelected()) return "Dog";
        if (rabbitButton.isSelected()) return "Rabbit";
        if (pigButton.isSelected()) return "Pig";
        return null;
    }

    private void updateImage(int index) {
        try {
            // Get project root directory
            String projectDir = System.getProperty("user.dir");
            File imageFile = new File(projectDir, imagePaths[index]);

            if (imageFile.exists()) {
                ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());
                Image img = icon.getImage();
                Image scaled = img.getScaledInstance(IMAGE_WIDTH, IMAGE_HEIGHT, Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(scaled));
                imageLabel.setText(null);
            } else {
                imageLabel.setIcon(null);
                imageLabel.setText("<html><center><h2>" + petNames[index] + "</h2>"
                    + "<p>Image not found</p>"
                    + "<p>Path: " + imageFile.getAbsolutePath() + "</p></center></html>");
            }
        } catch (Exception ex) {
            imageLabel.setIcon(null);
            imageLabel.setText("Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // ignore
        }

        SwingUtilities.invokeLater(() -> {
            new RadioButtonDemo().setVisible(true);
        });
    }
}
public class ASSIGNMENT2 {

    public static void main(String[] args) {
     
        
    }
    
}
