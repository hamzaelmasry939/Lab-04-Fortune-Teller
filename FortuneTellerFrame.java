import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {

    private JTextArea fortuneTextArea;
    private int lastIndex = -1;
    private Random random = new Random();

    private Font titleFont   = new Font("Serif", Font.BOLD, 36);
    private Font fortuneFont = new Font("SansSerif", Font.PLAIN, 18);
    private Font buttonFont  = new Font("SansSerif", Font.BOLD, 16);

    private String[] fortunes = {
            "You will find what you seek, but not where you expected.",
            "A surprise is heading your way — duck.",
            "Your future is bright. Sunglasses recommended.",
            "Hard work pays off. Eventually. Probably.",
            "Someone is thinking of you right now. Hopefully kindly.",
            "Good things come to those who wait, and also to those who just go get them.",
            "You will soon laugh at a problem that once seemed impossible.",
            "The stars align in your favor — unless it's cloudy.",
            "An unexpected visitor will bring great news. Or pizza. Both are acceptable.",
            "Today is a great day to start something new. Or nap. The cosmos supports both.",
            "You have more friends than you realize. They just text poorly.",
            "A small act of kindness today will return to you tenfold."
    };

    public FortuneTellerFrame() {
        setTitle("Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Size to 3/4 of screen and center
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int width  = (int)(screenSize.width  * 0.75);
        int height = (int)(screenSize.height * 0.75);
        setSize(width, height);
        setLocation((screenSize.width - width) / 2, (screenSize.height - height) / 2);

        // --- Top Panel ---
        JPanel topPanel = new JPanel();

        // Image: place crystal_ball.png inside the src/ folder in IntelliJ
        // Then mark src/ as Sources Root — getResource will find it automatically
        ImageIcon icon = null;
        java.net.URL imgURL = getClass().getResource("/crystal_ball.png");
        if (imgURL != null) {
            icon = new ImageIcon(imgURL);
        }

        JLabel titleLabel = (icon != null)
                ? new JLabel("Fortune Teller", icon, JLabel.CENTER)
                : new JLabel("Fortune Teller", JLabel.CENTER);

        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);
        titleLabel.setFont(titleFont);
        topPanel.add(titleLabel);
        add(topPanel, BorderLayout.NORTH);

        // --- Middle Panel ---
        fortuneTextArea = new JTextArea();
        fortuneTextArea.setFont(fortuneFont);
        fortuneTextArea.setEditable(false);
        fortuneTextArea.setLineWrap(true);
        fortuneTextArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(fortuneTextArea);
        add(scrollPane, BorderLayout.CENTER);

        // --- Bottom Panel ---
        JPanel bottomPanel = new JPanel();

        JButton readButton = new JButton("Read My Fortune!");
        readButton.setFont(buttonFont);

        JButton quitButton = new JButton("Quit");
        quitButton.setFont(buttonFont);

        readButton.addActionListener(e -> showFortune());
        quitButton.addActionListener(e -> System.exit(0));

        bottomPanel.add(readButton);
        bottomPanel.add(quitButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void showFortune() {
        int newIndex;
        do {
            newIndex = random.nextInt(fortunes.length);
        } while (newIndex == lastIndex);

        lastIndex = newIndex;
        fortuneTextArea.append(fortunes[newIndex] + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FortuneTellerFrame frame = new FortuneTellerFrame();
            frame.setVisible(true);
        });
    }
}
