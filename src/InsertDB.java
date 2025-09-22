import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class InsertDB extends JFrame {

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/insertdb";
    private static final String USER = "root";     
    private static final String PASS = "Root@404"; 

    private JTextField nameField, ageField;
    private JButton insertButton,deleteBUtton;

    public InsertDB() {
        setTitle("Insert Student Data");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Name:"));
        nameField = new JTextField(15);
        add(nameField);

        add(new JLabel("Age:"));
        ageField = new JTextField(5);
        add(ageField);

        insertButton = new JButton("Insert");
        add(insertButton);

        insertButton.addActionListener(e -> insertData());

        //deleteButton = new Jbutton("DELETE");
        //add(deleteButton);

        setVisible(true);
    }

    private void insertData() {
        String name = nameField.getText();
        String ageText = ageField.getText();

        if (name.isEmpty() || ageText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            int age = Integer.parseInt(ageText);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String sql = "INSERT INTO students(name, age) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Data inserted successfully!");
                nameField.setText("");
                ageField.setText("");
            }

            ps.close();
            con.close();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InsertDB::new);
    }
}

// to compile  javac -d bin -cp "lib/mysql-connector-j-9.4.0.jar;src" src/InsertDB.java
// to run java -cp "bin;lib/mysql-connector-j-9.4.0.jar" InsertDB