import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class Task {
    String title;
    boolean done;

    Task(String t) {
        title = t;
        done = false;
    }
}

public class TaskMasterUI extends JFrame {

    private ArrayList<Task> tasks = new ArrayList<>();
    private JPanel taskPanel;
    private JTextField inputField;
    private JProgressBar progressBar;
    private JLabel progressLabel;

    public TaskMasterUI() {
        setTitle("Task Master");
        setSize(600, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel();
        main.setBackground(new Color(245, 247, 250));
        main.setLayout(new BorderLayout());
        add(main);

        // ===== HEADER =====
        JPanel header = new JPanel();
        header.setBackground(new Color(245, 247, 250));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("✔ Task Master");
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(new Color(0, 160, 180));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Stay organized, get things done");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(Box.createVerticalStrut(20));
        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);
        header.add(Box.createVerticalStrut(20));

        main.add(header, BorderLayout.NORTH);

        // ===== MAIN CARD =====
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(15, 15));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        main.add(card, BorderLayout.CENTER);

        // ===== INPUT =====
        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        inputPanel.setBackground(Color.WHITE);

        inputField = new JTextField("Add a new task...");
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JButton addBtn = new JButton("+");
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        addBtn.setBackground(new Color(0, 160, 180));
        addBtn.setForeground(Color.WHITE);

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(addBtn, BorderLayout.EAST);

        card.add(inputPanel, BorderLayout.NORTH);

        // ===== CENTER AREA =====
        JPanel center = new JPanel();
        center.setLayout(new BorderLayout(10, 10));
        center.setBackground(Color.WHITE);

        // Progress
        JPanel progressPanel = new JPanel(new BorderLayout());
        progressPanel.setBackground(Color.WHITE);

        progressLabel = new JLabel("0 of 0 completed");
        progressLabel.setForeground(Color.GRAY);

        progressBar = new JProgressBar();
        progressBar.setValue(0);

        progressPanel.add(progressLabel, BorderLayout.WEST);
        progressPanel.add(progressBar, BorderLayout.EAST);

        center.add(progressPanel, BorderLayout.NORTH);

        // Task List
        taskPanel = new JPanel();
        taskPanel.setLayout(new BoxLayout(taskPanel, BoxLayout.Y_AXIS));
        taskPanel.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(taskPanel);
        scroll.setBorder(null);

        center.add(scroll, BorderLayout.CENTER);

        card.add(center, BorderLayout.CENTER);

        // Add Button Action
        addBtn.addActionListener(e -> addTask());

        setVisible(true);
    }

    private void addTask() {
        String text = inputField.getText();
        if (text.isEmpty() || text.equals("Add a new task...")) return;

        Task task = new Task(text);
        tasks.add(task);

        JPanel item = new JPanel(new BorderLayout(10, 10));
        item.setBackground(new Color(250, 250, 250));
        item.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10),
                BorderFactory.createLineBorder(new Color(220, 220, 220))
        ));

        // Checkbox
        JCheckBox check = new JCheckBox();
        check.setPreferredSize(new Dimension(25, 25));

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        check.addActionListener(e -> {
            task.done = check.isSelected();

            if (task.done) {
                check.setBackground(new Color(0, 200, 100));
                check.setOpaque(true);
                label.setText("<html><strike>" + text + "</strike></html>");
            } else {
                check.setBackground(null);
                check.setOpaque(false);
                label.setText(text);
            }

            updateProgress();
        });

        item.add(check, BorderLayout.WEST);
        item.add(label, BorderLayout.CENTER);

        taskPanel.add(item);
        taskPanel.add(Box.createVerticalStrut(10));

        taskPanel.revalidate();

        inputField.setText("");
        updateProgress();
    }

    private void updateProgress() {
        long completed = tasks.stream().filter(t -> t.done).count();

        progressLabel.setText(completed + " of " + tasks.size() + " completed");

        int percent = tasks.size() == 0 ? 0 : (int)((completed * 100) / tasks.size());
        progressBar.setValue(percent);
    }

    public static void main(String[] args) {
        new TaskMasterUI();
    }
}
