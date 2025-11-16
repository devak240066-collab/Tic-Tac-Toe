package oops;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorPaletteProgram extends JFrame implements ActionListener {

    private final Color[] colors = {
        Color.RED, Color.GREEN, Color.BLUE,
        Color.YELLOW, Color.CYAN, Color.MAGENTA,
        Color.ORANGE, Color.PINK, Color.LIGHT_GRAY
    };

    private final JPanel displayPanel;
    private final JLabel statusLabel;

    public ColorPaletteProgram() {
        setTitle("Swing Color Palette");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout()); // Use BorderLayout for the frame

        // 1. Color Palette Panel (Center)
        JPanel palettePanel = new JPanel();
        palettePanel.setLayout(new GridLayout(3, 3)); // 3x3 grid

        for (Color color : colors) {
            JButton colorButton = new JButton();
            colorButton.setBackground(color);
            colorButton.setPreferredSize(new Dimension(50, 50)); // Set size
            colorButton.setOpaque(true); // Ensure background color is visible
            colorButton.setBorderPainted(false); // Optional: for a cleaner look
            colorButton.addActionListener(this);
            palettePanel.add(colorButton);
        }

        // 2. Display Panel (Top)
        displayPanel = new JPanel();
        displayPanel.setPreferredSize(new Dimension(0, 100));
        displayPanel.setBackground(Color.WHITE);
        displayPanel.setBorder(BorderFactory.createTitledBorder("Selected Color Display"));

        // 3. Status Label (Bottom)
        statusLabel = new JLabel("Click a color to select it.", SwingConstants.CENTER);

        // Add components to the frame
        add(displayPanel, BorderLayout.NORTH);
        add(palettePanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        pack(); // Size the frame based on components
        setLocationRelativeTo(null); // Center the frame
        setVisible(true);
    }

    // Event handling for color button clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton source = (JButton) e.getSource();
        Color selectedColor = source.getBackground();

        // Update the display panel color
        displayPanel.setBackground(selectedColor);

        // Update the status label
        String colorName = getColorName(selectedColor);
        statusLabel.setText("Selected Color: " + colorName + " (RGB: " + selectedColor.getRed() + ", " + selectedColor.getGreen() + ", " + selectedColor.getBlue() + ")");
    }

    // Helper method to get a simple name for common colors
    private String getColorName(Color color) {
        if (color.equals(Color.RED)) return "Red";
        if (color.equals(Color.GREEN)) return "Green";
        if (color.equals(Color.BLUE)) return "Blue";
        if (color.equals(Color.YELLOW)) return "Yellow";
        if (color.equals(Color.CYAN)) return "Cyan";
        if (color.equals(Color.MAGENTA)) return "Magenta";
        if (color.equals(Color.ORANGE)) return "Orange";
        if (color.equals(Color.PINK)) return "Pink";
        if (color.equals(Color.LIGHT_GRAY)) return "Light Gray";
        return "Custom Color";
    }

    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(ColorPaletteProgram::new);
    }
}