import java.io.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TaskManagerApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(TaskManagerUI::new);
    }
}

class Task {
    private String title;
    private String description;
    private Date deadline;
    private int priority;

    public Task(String title, String description, Date deadline, int priority) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public Date getDeadline() {
        return deadline;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return title + " (Priority: " + priority + ", Deadline: " + deadline + ")";
    }
}

class TaskManagerService {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void saveTasksToFile(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(tasks);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadTasksFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            tasks = (List<Task>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

class TaskManagerUI {
    private TaskManagerService service = new TaskManagerService();

    public TaskManagerUI() {
        JFrame frame = new JFrame("Task Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JTextArea taskList = new JTextArea();
        taskList.setEditable(false);
        panel.add(new JScrollPane(taskList), BorderLayout.CENTER);

        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Enter task title:");
            String description = JOptionPane.showInputDialog("Enter task description:");
            Date deadline = new Date(); // Simplified for demo
            int priority = Integer.parseInt(JOptionPane.showInputDialog("Enter priority (1-5):"));
            service.addTask(new Task(title, description, deadline, priority));
            updateTaskList(taskList);
        });
        panel.add(addButton, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);
    }

    private void updateTaskList(JTextArea taskList) {
        StringBuilder sb = new StringBuilder();
        for (Task task : service.getTasks()) {
            sb.append(task).append("\n");
        }
        taskList.setText(sb.toString());
    }
}
