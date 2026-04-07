package ems;

import java.util.Scanner;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.io.File;
import java.sql.*;



public class Login extends JFrame implements ActionListener {

    JTextField user_name;
    JPasswordField user_pass;
    JButton clear, submit, forgot, signup;

    public Login() {
        ImageIcon login_user = new ImageIcon("C:\\krupal_internship\\images\\login_avatar.png");
        JLabel log_image = new JLabel(login_user, JLabel.CENTER);
        add(log_image);
        log_image.setBounds(320, 60, 80, 80);

        JLabel title = new JLabel("LOGIN");
        add(title);
        title.setBounds(295, 100, 180, 150);
        title.setFont(new Font("Serif", Font.PLAIN, 40));
        //title.setForeground();

        //id
        JLabel l_user = new JLabel("Enter Username: ");
        add(l_user);
        l_user.setBounds(180, 180, 180, 100);
        l_user.setFont(new Font("Serif", Font.PLAIN, 25));
        user_name = new JTextField();
        user_name.setBounds(380, 220, 200, 25);
        add(user_name);

        //Password
        JLabel l_pass = new JLabel("Enter Password: ");
        add(l_pass);
        l_pass.setBounds(180, 220, 180, 100);
        l_pass.setFont(new Font("Serif", Font.PLAIN, 25));
        user_pass = new JPasswordField();
        add(user_pass);
        user_pass.setBounds(380, 260, 200, 25);

        //Buttons        
        submit = new JButton("Login");
        add(submit);
        submit.setBounds(320, 340, 90, 40);
        submit.addActionListener(this);

        ImageIcon clear_img = new ImageIcon("C:\\Users\\Exam\\Desktop\\clearog.png");
        clear = new JButton(clear_img);
        add(clear);
        clear.addActionListener(this);
        clear.setBounds(530, 290, 40, 40);
        clear.setBorderPainted(false);
        clear.setContentAreaFilled(false);
        clear.setFocusPainted(false);
        clear.setOpaque(false);
        clear.addActionListener(this);

        forgot = new JButton("forgot password?");
        add(forgot);
        forgot.setBounds(175, 440, 185, 25);
        forgot.addActionListener(this);
        forgot.setForeground(Color.blue);
        forgot.setFont(new Font("Serif", Font.BOLD, 18));
         forgot.setBorderPainted(false);
        forgot.setContentAreaFilled(false);
        forgot.setFocusPainted(false);
        forgot.setOpaque(false);
        

        signup = new JButton("SignUp");
        add(signup);
        signup.setBounds(450, 440, 140, 25);
        signup.addActionListener(this);
        signup.setForeground(Color.blue);
        signup.setFont(new Font("Serif", Font.BOLD, 18));
        signup.setBorderPainted(false);
        signup.setContentAreaFilled(false);
        signup.setFocusPainted(false);
        signup.setOpaque(false);

        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 700);
        setLayout(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        Login logger = new Login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) 
        {
            log_submit();
        } 
        else if (e.getSource() == clear)
        {
            log_clear();
        } 
        else if (e.getSource() == forgot)
        {
            log_forgot();
        } 
        else if (e.getSource() == signup) 
        {
            log_signup();
        }
    }

    private void log_submit() {
        try {
            int count = 0;
            String pass_temp = new String(user_pass.getPassword());
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement log_pstmt = con.prepareStatement("SELECT * FROM sys_user where user_name=? and user_password=?");
            log_pstmt.setString(1, user_name.getText());
            log_pstmt.setString(2, pass_temp);
            ResultSet rs = log_pstmt.executeQuery();
            if (rs.next()) {
                load();
            } 
            else if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "ENTER CORRECT USERNAME AND PASSWORD", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
                log_clear();
            }
            con.close();

        } catch (Exception e1) {
            e1.printStackTrace();
        }

    }
    private void  log_clear(){
        user_name.setText("");
        user_pass.setText("");             
    }
    private void log_signup()
    {
        Signup newuser=new Signup();
        newuser.setVisible(true);
        this.dispose();
    }
    private void log_forgot()
    {
        Forgot_confirm validate_user=new Forgot_confirm();
        validate_user.setVisible(true);
        this.dispose();
    }

    private void load() {
        Loading_data secondWindow = new Loading_data();
        secondWindow.setVisible(true);

        // Optional: Hide the current window
        this.dispose();
    }

}
