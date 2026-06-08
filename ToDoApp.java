import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp extends JFrame implements ActionListener {

    JTextField taskField;
    JButton addButton, deleteButton;
    DefaultListModel<String> taskModel;
    JList<String> taskList;

    public ToDoApp() {

        setTitle("ToDo App");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Input field
        taskField = new JTextField(20);

        // Buttons
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");

        addButton.addActionListener(this);
        deleteButton.addActionListener(this);

        // List Model
        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);

        JScrollPane scrollPane = new JScrollPane(taskList);

        // Top Panel
        JPanel topPanel = new JPanel();
        topPanel.add(taskField);
        topPanel.add(addButton);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);

        // Layout
        setLayout(new BorderLayout());

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            String task = taskField.getText().trim();

            if (!task.isEmpty()) {
                taskModel.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Please enter a task!");
            }
        }

        if (e.getSource() == deleteButton) {

            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {
                taskModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Select a task to delete!");
            }
        }
    }

    public static void main(String[] args) {
        new ToDoApp();
    }
}