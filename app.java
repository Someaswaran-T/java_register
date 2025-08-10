import java.awt.*;
import java.awt.event.*;

class MyApp extends Frame {

    Label lblTitle, lblName, lblFather, lblAge, lblGender, lblCourse, lblHobbies, lblAddress;
    TextField txtName, txtFather, txtAge;
    TextArea txtAddress;
    Checkbox checkMale, checkFemale, hobbies1, hobbies2, hobbies3, hobbies4;
    CheckboxGroup cbg;
    Choice course;
    Button btnSave, btnClear;

    public MyApp() {
        super("Som's Universe");
        setSize(1000, 650);
        setLayout(null);
        setVisible(true);

        // Background color
        Color formColor = new Color(53, 59, 72);
        setBackground(formColor);

        // Fonts
        Font titleFont = new Font("Arial", Font.BOLD, 28);
        Font labelFont = new Font("Arial", Font.PLAIN, 18);
        Font textFont = new Font("Arial", Font.PLAIN, 15);

        // ===== Title =====
        lblTitle = new Label("Registration Form");
        lblTitle.setBounds(350, 50, 400, 40);
        lblTitle.setFont(titleFont);
        lblTitle.setForeground(Color.YELLOW);
        add(lblTitle);

        // ===== Name =====
        lblName = new Label("Name:");
        lblName.setBounds(200, 120, 150, 30);
        lblName.setFont(labelFont);
        lblName.setForeground(Color.WHITE);
        add(lblName);

        txtName = new TextField();
        txtName.setBounds(370, 120, 400, 30);
        txtName.setFont(textFont);
        add(txtName);

        // ===== Father Name =====
        lblFather = new Label("Father's Name:");
        lblFather.setBounds(200, 170, 150, 30);
        lblFather.setFont(labelFont);
        lblFather.setForeground(Color.WHITE);
        add(lblFather);

        txtFather = new TextField();
        txtFather.setBounds(370, 170, 400, 30);
        txtFather.setFont(textFont);
        add(txtFather);

        // ===== Age =====
        lblAge = new Label("Age:");
        lblAge.setBounds(200, 220, 150, 30);
        lblAge.setFont(labelFont);
        lblAge.setForeground(Color.WHITE);
        add(lblAge);

        txtAge = new TextField();
        txtAge.setBounds(370, 220, 400, 30);
        txtAge.setFont(textFont);
        add(txtAge);

        // ===== Gender =====
        lblGender = new Label("Gender:");
        lblGender.setBounds(200, 270, 150, 30);
        lblGender.setFont(labelFont);
        lblGender.setForeground(Color.WHITE);
        add(lblGender);

        cbg = new CheckboxGroup();
        checkMale = new Checkbox("Male", cbg, true);
        checkMale.setBounds(370, 270, 100, 30);
        checkMale.setFont(labelFont);
        checkMale.setForeground(Color.WHITE);
        add(checkMale);

        checkFemale = new Checkbox("Female", cbg, false);
        checkFemale.setBounds(500, 270, 100, 30);
        checkFemale.setFont(labelFont);
        checkFemale.setForeground(Color.WHITE);
        add(checkFemale);

        // ===== Course =====
        lblCourse = new Label("Course:");
        lblCourse.setBounds(200, 320, 150, 30);
        lblCourse.setFont(labelFont);
        lblCourse.setForeground(Color.WHITE);
        add(lblCourse);

        course = new Choice();
        course.setFont(labelFont);
        course.setBounds(370, 320, 400, 30);
        course.add("C");
        course.add("C++");
        course.add("Java");
        course.add("Python");
        course.add("Embedded C");
        add(course);

        // ===== Hobbies =====
        lblHobbies = new Label("Hobbies:");
        lblHobbies.setBounds(200, 370, 150, 30);
        lblHobbies.setFont(labelFont);
        lblHobbies.setForeground(Color.WHITE);
        add(lblHobbies);

        hobbies1 = new Checkbox("Coding");
        hobbies1.setBounds(370, 370, 100, 30);
        hobbies1.setFont(labelFont);
        hobbies1.setForeground(Color.WHITE);
        add(hobbies1);

        hobbies2 = new Checkbox("Listening");
        hobbies2.setBounds(500, 370, 120, 30);
        hobbies2.setFont(labelFont);
        hobbies2.setForeground(Color.WHITE);
        add(hobbies2);

        hobbies3 = new Checkbox("Reading");
        hobbies3.setBounds(630, 370, 100, 30);
        hobbies3.setFont(labelFont);
        hobbies3.setForeground(Color.WHITE);
        add(hobbies3);

        hobbies4 = new Checkbox("Others");
        hobbies4.setBounds(760, 370, 100, 30);
        hobbies4.setFont(labelFont);
        hobbies4.setForeground(Color.WHITE);
        add(hobbies4);

        // ===== Address =====
        lblAddress = new Label("Address:");
        lblAddress.setBounds(200, 420, 150, 30);
        lblAddress.setFont(labelFont);
        lblAddress.setForeground(Color.WHITE);
        add(lblAddress);

        txtAddress = new TextArea(3, 30);
        txtAddress.setBounds(370, 420, 400, 60);
        txtAddress.setFont(labelFont);
        add(txtAddress);

        // ===== Buttons =====
        btnSave = new Button("Save Details");
        btnSave.setBounds(370, 520, 150, 35);
        btnSave.setFont(labelFont);
        btnSave.setForeground(Color.WHITE);
        btnSave.setBackground(Color.RED);
        add(btnSave);

        btnClear = new Button("Clear Details");
        btnClear.setBounds(530, 520, 150, 35);
        btnClear.setFont(labelFont);
        btnClear.setForeground(Color.WHITE);
        btnClear.setBackground(Color.RED);
        add(btnClear);

        // ===== Window Closing =====
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }
}

public class app {
    public static void main(String[] args) {
        new MyApp();
    }
}
