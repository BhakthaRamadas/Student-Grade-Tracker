package studentgradetracker;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeTrackerGUI extends JFrame {
    private final ArrayList<Student> students = new ArrayList<>();

    private final JTextField idField = new JTextField(10);
    private final JTextField nameField = new JTextField(15);
    private final JTextField javaField = new JTextField(7);
    private final JTextField sqlField = new JTextField(7);
    private final JTextField aptitudeField = new JTextField(7);

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Student Name", "Java", "SQL", "Aptitude",
                    "Total", "Average", "Grade"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable studentTable = new JTable(tableModel);
    private void setGradeColors() {
    studentTable.getColumnModel().getColumn(7)
        .setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {

        @Override
        public java.awt.Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

            java.awt.Component cell =
                super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);

            if (!isSelected) {
                switch (String.valueOf(value)) {
                    case "A":
                        cell.setForeground(new Color(22, 163, 74));
                        break;
                    case "B":
                        cell.setForeground(new Color(37, 99, 235));
                        break;
                    case "C":
                        cell.setForeground(new Color(234, 88, 12));
                        break;
                    case "D":
                        cell.setForeground(Color.GRAY);
                        break;
                    case "F":
                        cell.setForeground(Color.RED);
                        break;
                }
            }

            setHorizontalAlignment(SwingConstants.CENTER);
            return cell;
        }
    });
}
    private final JLabel totalStudentsLabel = new JLabel("0");
    private final JLabel classAverageLabel = new JLabel("0.00");
    private final JLabel highestLabel = new JLabel("-");
    private final JLabel lowestLabel = new JLabel("-");

    public StudentGradeTrackerGUI() {
        setTitle("Student Grade Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 680);
        setMinimumSize(new Dimension(850, 580));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(16, 16));
        root.setBorder(new EmptyBorder(20, 22, 20, 22));
        root.setBackground(new Color(245, 247, 250));
        setContentPane(root);

        root.add(createHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);
        center.add(createFormPanel(), BorderLayout.NORTH);
        center.add(createTablePanel(), BorderLayout.CENTER);
        root.add(center, BorderLayout.CENTER);

        root.add(createSummaryPanel(), BorderLayout.SOUTH);
        refreshSummary();
    }

    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JLabel title = new JLabel("Student Grade Tracker");
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        title.setForeground(new Color(31, 41, 55));

        JLabel subtitle = new JLabel("Add students, manage marks and view class performance");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 116, 139));

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(subtitle);

        panel.add(textPanel, BorderLayout.WEST);
        return panel;
    }

    private JPanel createFormPanel() {
        JPanel panel = createCard();
        panel.setLayout(new BorderLayout(10, 12));

        JLabel heading = new JLabel("Add Student");
        heading.setFont(new Font("SansSerif", Font.BOLD, 17));
        panel.add(heading, BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 5, 4, 10);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        addField(fields, c, 0, "Student ID", idField);
        addField(fields, c, 1, "Student Name", nameField);
        addField(fields, c, 2, "Java (0-100)", javaField);
        addField(fields, c, 3, "SQL (0-100)", sqlField);
        addField(fields, c, 4, "Aptitude (0-100)", aptitudeField);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        actions.setOpaque(false);

        JButton addButton = createButton("Add Student", new Color(37, 99, 235));
        JButton removeButton = createButton("Remove Selected", new Color(220, 38, 38));
        JButton clearButton = createButton("Clear Fields", new Color(71, 85, 105));

        addButton.addActionListener(e -> addStudent());
        removeButton.addActionListener(e -> removeSelectedStudent());
        clearButton.addActionListener(e -> clearFields());

        actions.add(addButton);
        actions.add(removeButton);
        actions.add(clearButton);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(fields, BorderLayout.CENTER);
        bottom.add(actions, BorderLayout.SOUTH);

        panel.add(bottom, BorderLayout.CENTER);
        return panel;
    }

    private void addField(JPanel panel, GridBagConstraints c, int column,
                          String label, JTextField field) {
        c.gridx = column;
        c.gridy = 0;
        c.weightx = 0;
        JLabel nameLabel = new JLabel(label);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        panel.add(nameLabel, c);

        c.gridy = 1;
        c.weightx = 1;
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(125, 32));
        panel.add(field, c);
    }

    private JPanel createTablePanel() {
        JPanel panel = createCard();
        panel.setLayout(new BorderLayout(8, 10));

        JLabel heading = new JLabel("Student Records");
        heading.setFont(new Font("SansSerif", Font.BOLD, 17));
        panel.add(heading, BorderLayout.NORTH);

        studentTable.setRowHeight(29);
        studentTable.setFont(new Font("SansSerif", Font.PLAIN, 12));
        studentTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        studentTable.getTableHeader().setBackground(new Color(226, 232, 240));
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.setFillsViewportHeight(true);
        studentTable.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createSummaryPanel() {
        JPanel outer = new JPanel(new BorderLayout(0, 8));
        outer.setOpaque(false);

        JLabel heading = new JLabel("Class Summary");
        heading.setFont(new Font("SansSerif", Font.BOLD, 17));
        outer.add(heading, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(1, 4, 10, 0));
        cards.setOpaque(false);
        cards.add(summaryCard("Total Students", totalStudentsLabel));
        cards.add(summaryCard("Class Average", classAverageLabel));
        cards.add(summaryCard("Highest Average", highestLabel));
        cards.add(summaryCard("Lowest Average", lowestLabel));
        outer.add(cards, BorderLayout.CENTER);

        return outer;
    }

    private JPanel summaryCard(String title, JLabel value) {
        JPanel card = createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        titleLabel.setForeground(new Color(100, 116, 139));

        value.setFont(new Font("SansSerif", Font.BOLD, 20));
        value.setForeground(new Color(30, 64, 175));

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(7));
        card.add(value);
        return card;
    }

    private JPanel createCard() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                new EmptyBorder(13, 14, 13, 14)));
        return panel;
    }

    private JButton createButton(String text, Color color) {
    JButton button = new JButton(text);

    button.setFont(new Font("SansSerif", Font.BOLD, 12));
    button.setForeground(Color.WHITE);
    button.setBackground(color);

    button.setOpaque(true);
    button.setContentAreaFilled(true);
    button.setBorderPainted(false);
    button.setFocusPainted(false);

    button.setBorder(new EmptyBorder(9, 13, 9, 13));
    button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

    return button;
}

    private void addStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();

            if (id <= 0) {
                showError("Student ID must be greater than zero.");
                return;
            }

            if (name.isEmpty()) {
                showError("Please enter the student's name.");
                return;
            }

            if (findStudentById(id) != null) {
                showError("A student with this ID already exists.");
                return;
            }

            double java = readMark(javaField, "Java");
            double sql = readMark(sqlField, "SQL");
            double aptitude = readMark(aptitudeField, "Aptitude");

            Student student = new Student(id, name, java, sql, aptitude);
            students.add(student);
            addStudentToTable(student);
            refreshSummary();
            setGradeColors();
            clearFields();

            JOptionPane.showMessageDialog(this,
                    "Student added successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            showError("Enter a valid numeric student ID and marks.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private double readMark(JTextField field, String subject) {
        double mark;

        try {
            mark = Double.parseDouble(field.getText().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Enter a valid mark for " + subject + ".");
        }

        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException(subject + " marks must be between 0 and 100.");
        }

        return mark;
    }

    private void addStudentToTable(Student student) {
        tableModel.addRow(new Object[]{
                student.getId(),
                student.getName(),
                String.format("%.1f", student.getJavaMarks()),
                String.format("%.1f", student.getSqlMarks()),
                String.format("%.1f", student.getAptitudeMarks()),
                String.format("%.1f", student.getTotal()),
                String.format("%.2f", student.getAverage()),
                student.getGrade()
        });
    }

    private void removeSelectedStudent() {
        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow == -1) {
            showError("Please select a student from the table first.");
            return;
        }

        int modelRow = studentTable.convertRowIndexToModel(selectedRow);
        int id = (Integer) tableModel.getValueAt(modelRow, 0);

        int answer = JOptionPane.showConfirmDialog(this,
                "Remove the selected student?",
                "Confirm Removal", JOptionPane.YES_NO_OPTION);

        if (answer == JOptionPane.YES_OPTION) {
            students.removeIf(student -> student.getId() == id);
            tableModel.removeRow(modelRow);
            refreshSummary();
        }
    }

    private Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    private void refreshSummary() {
        totalStudentsLabel.setText(String.valueOf(students.size()));

        if (students.isEmpty()) {
            classAverageLabel.setText("0.00");
            highestLabel.setText("—");
            lowestLabel.setText("—");
            return;
        }

        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student student : students) {
            total += student.getAverage();

            if (student.getAverage() > highest.getAverage()) {
                highest = student;
            }

            if (student.getAverage() < lowest.getAverage()) {
                lowest = student;
            }
        }

        classAverageLabel.setText(String.format("%.2f", total / students.size()));
        highestLabel.setText(String.format("%.2f (%s)",
                highest.getAverage(), highest.getName()));
        lowestLabel.setText(String.format("%.2f (%s)",
                lowest.getAverage(), lowest.getName()));
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        javaField.setText("");
        sqlField.setText("");
        aptitudeField.setText("");
        idField.requestFocus();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message,
                "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Use Java's default look and feel if the system style is unavailable.
            }

            new StudentGradeTrackerGUI().setVisible(true);
        });
    }
}
