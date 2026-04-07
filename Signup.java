package ems;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.io.File;
import java.sql.*;


public class Signup extends JFrame implements ActionListener{
    JTextField s_name,signup_mail,sign_cont;
    JPasswordField sign_pass;
    JButton Sign_up,go_back,sign_clear;
    public Signup(){
        // TOP
        ImageIcon sign_user=new ImageIcon("C:\\krupal_internship\\images\\signup_avatarog.png");
        JLabel sign_image=new JLabel(sign_user,JLabel.CENTER);
        add(sign_image);
        sign_image.setBounds(320, 60, 80, 80);
        
        JLabel signtitle=new JLabel("Sign Up");
        add(signtitle);
        signtitle.setBounds(295, 100, 180, 150);
        signtitle.setFont(new Font("Serif", Font.PLAIN, 40));
        
        //ID CAN BE IN AUTO INCREMENT
        //NAME
        JLabel sign_name=new JLabel("Enter Name: ");
        add(sign_name);
        sign_name.setBounds(180,180,150,100);
        sign_name.setFont(new Font("Serif", Font.PLAIN, 25));
        s_name=new JTextField();
        s_name.setBounds(380,220,200,25);
        add(s_name);
        //PASSWORD
        JLabel sign_lpass=new JLabel("Enter Password: ");
        add(sign_lpass);
        sign_lpass.setBounds(180,220,180,100);
        sign_lpass.setFont(new Font("Serif", Font.PLAIN, 25));
        sign_pass=new JPasswordField();
        add(sign_pass);
        sign_pass.setBounds(380, 260, 200, 25);
        
        //admin key
        JLabel sign_mail=new JLabel("Enter Email: ");
        add(sign_mail);
        sign_mail.setBounds(180,260,185,100);
        sign_mail.setFont(new Font("Serif", Font.PLAIN, 25));
        signup_mail=new JTextField();
        add(signup_mail);
        signup_mail.setBounds(380, 300, 200, 25);
        
        //contact
        JLabel sign_lcont=new JLabel("Enter Contact: ");
        add(sign_lcont);
        sign_lcont.setBounds(180,300,185,100);
        sign_lcont.setFont(new Font("Serif", Font.PLAIN, 25));
        sign_cont=new JTextField();
        add(sign_cont);
        sign_cont.setBounds(380, 340, 200, 25);
        
        
        ImageIcon clear_img = new ImageIcon("C:\\Users\\Exam\\Desktop\\clearog.png");
        sign_clear = new JButton(clear_img);
        add(sign_clear);
        sign_clear.addActionListener(this);
        sign_clear.setBounds(530, 380, 40, 40);
        sign_clear.setBorderPainted(false);
        sign_clear.setContentAreaFilled(false);
        sign_clear.setFocusPainted(false);
        sign_clear.setOpaque(false);
        sign_clear.addActionListener(this);
        sign_clear.addActionListener(this);
        
        Sign_up=new JButton("Sign Up");
        add(Sign_up);
        Sign_up.setBounds(450, 450, 90, 40);
        Sign_up.addActionListener(this);
        
        
        go_back=new JButton("Go Back");
        add(go_back);
        go_back.setBounds(200, 450, 90, 40);
        go_back.addActionListener(this);
        
        
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //setLocation(650,200);
        setSize(750,700);
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[] args) {
        Signup signer=new Signup();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Sign_up) 
        {
            boolean a=sign_validate();
            if (a==true){
                sign_Signup();
            }
        } 
        else if (e.getSource() == go_back)
        {
            goback();
        }
        else if (e.getSource() == sign_clear)
        {
            sign_clear();
        }
    }
    private void sign_Signup()
    {
        try {
            int count = 0;
            String pass_temp = new String(sign_pass.getPassword());
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement sign_pstmt = con.prepareStatement("insert into sys_user (user_name,user_contact,user_email,user_password) values (?,?,?,?)");  
            sign_pstmt.setString(1, s_name.getText());
            sign_pstmt.setString(2, sign_cont.getText());
            sign_pstmt.setString(3, signup_mail.getText());
            sign_pstmt.setString(4, pass_temp);
            int ans = sign_pstmt.executeUpdate();
            con.close();
            JOptionPane.showMessageDialog(this, "login success", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            sign_clear();
            
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
    }
    public void goback()
    {
        Login newuser=new Login();
        newuser.setVisible(true);
        this.dispose();
    }
    private void sign_clear()
    {
        s_name.setText("");
        sign_cont.setText("");
        signup_mail.setText("");
        sign_pass.setText("");
    }
    public boolean sign_validate()
    {
        
        String temp_cont=sign_cont.getText();
        String nm=s_name.getText();
        String mail=signup_mail.getText();
        String pwd= new String(sign_pass.getPassword());
        if(temp_cont.equals("") || nm.equals("") || mail.equals("") || pwd.equals(""))
        {
           JOptionPane.showMessageDialog(this, "Enter values in all fields", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        if (!temp_cont.matches("\\d{10}"))
        {
           JOptionPane.showMessageDialog(this, "Contact must be 10 digits and number", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        if (!mail.matches("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$"))
        {
           JOptionPane.showMessageDialog(this, "Enter valid email address", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        if(pwd.length()<6)
        {
           JOptionPane.showMessageDialog(this, "Passwrod must be atlest 6 digits", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        return true;
    }
}
