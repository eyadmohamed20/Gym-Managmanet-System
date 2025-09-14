package frontend;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI extends JFrame implements ActionListener {

    JButton adminButton;
    JButton trainerButton;

    public GUI() {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(200, 0, 0));
        setSize(550, 550);
        setLayout(new BorderLayout());

        ImageIcon icon = new ImageIcon("logo.jpg");
        Image scaledImage = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel label = new JLabel();
        label.setIcon(scaledIcon);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(40, 0, 40, 0));
        add(label, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(new Color(200, 0, 0));
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        adminButton = createButton("Admin Role",200,50);
        adminButton.addActionListener(this);
        buttonPanel.add(adminButton);

        buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        trainerButton = createButton("Trainer Role",200,50);
        trainerButton.addActionListener(this);
        buttonPanel.add(trainerButton);

        add(buttonPanel, BorderLayout.CENTER);
        setIconImage(icon.getImage());
        setTitle("Gym System");
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == adminButton) {
            new AdminRoleFrame();
            dispose();
        }
        else if (e.getSource() == trainerButton) {
            new TrainerRoleFrame();
            dispose();
        }
    }

    public static JButton createButton(String text ,int x, int y){
        JButton button = new JButton(text);
        button.setFocusable(false);
        button.setPreferredSize(new Dimension(x, y));
        button.setMaximumSize(new Dimension(x,y));
        button.setMinimumSize(new Dimension(x, y));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.white);
        return button;
    }

    public static JButton createButton(String text){
        JButton button = new JButton(text);
        button.setFocusable(false);
        button.setPreferredSize(new Dimension(350, 50));
        button.setMaximumSize(new Dimension(350,50));
        button.setMinimumSize(new Dimension(350, 50));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.white);
        return button;
    }

    public static JLabel createLabel(String text){
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setForeground(Color.BLACK);
        label.setOpaque(true);
        label.setBackground(new Color(150, 250, 150));
        label.setPreferredSize(new Dimension(120, 30));
        label.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        return label;
    }

    public static void main(String[] args) {
        new GUI();
    }
}
