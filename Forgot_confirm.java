package ems;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.io.File;
import java.sql.*;

public class Forgot_confirm extends JFrame implements ActionListener
{
    //otp idea     https://youtu.be/2z8lk0RkkTc?si=SmV9jEQJTXsxc9AL
    
    JTextField for_name,forgot_mail ;
    JButton pass_con_submit,pass_con_goback,forgetcon_clear;
    public Forgot_confirm (){
        ImageIcon for_img=new ImageIcon("C:\\krupal_internship\\images\\forgot_77.png");
        JLabel for_img_lbl=new JLabel(for_img,JLabel.CENTER);
        add(for_img_lbl);
        for_img_lbl.setBounds(320, 60, 80, 80);
        
        JLabel for_title=new JLabel("Verify User");
        add(for_title);
        for_title.setBounds(270, 100, 280, 150);
        for_title.setFont(new Font("Serif", Font.PLAIN, 40));
        
        JLabel for_nm=new JLabel("Enter Username: ");
        add(for_nm);
        for_nm.setBounds(180,200,180,100);
        for_nm.setFont(new Font("Serif", Font.PLAIN, 25));
        for_name=new JTextField();
        for_name.setBounds(380,240,200,25);
        add(for_name);
        
        
        // use regex for email validation
        JLabel for_mail=new JLabel("Enter Email: ");
        add(for_mail);
        for_mail.setBounds(180,260,180,100);
        for_mail.setFont(new Font("Serif", Font.PLAIN, 25));
        forgot_mail=new JTextField();
        add(forgot_mail);
        forgot_mail.setBounds(380, 300, 200, 25);
        
       
        ImageIcon clear_img = new ImageIcon("C:\\Users\\Exam\\Desktop\\clearog.png");
        forgetcon_clear = new JButton(clear_img);
        add(forgetcon_clear);
        forgetcon_clear.addActionListener(this);
        forgetcon_clear.setBounds(530, 330, 40, 40);
        forgetcon_clear.setBorderPainted(false);
        forgetcon_clear.setContentAreaFilled(false);
        forgetcon_clear.setFocusPainted(false);
        forgetcon_clear.setOpaque(false);
        forgetcon_clear.addActionListener(this);
        
        
        pass_con_submit=new JButton("Submit");
        add(pass_con_submit);
        pass_con_submit.setBounds(460, 420, 90, 40);
        pass_con_submit.addActionListener(this);
        
        pass_con_goback=new JButton("Go Back");
        add(pass_con_goback);
        pass_con_goback.setBounds(220, 420, 90, 40);
        pass_con_goback.addActionListener(this);
        
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750,700);
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[] args) {
        Forgot_confirm fPass=new Forgot_confirm();
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       if (e.getSource() == pass_con_submit) 
       {
           pass_conn_submit();
       } 
       else if (e.getSource() == forgetcon_clear)
       {
           forget_c_clear();
       } 
       else if (e.getSource() == pass_con_goback)
       {
           Signup gobacker=new Signup();
           gobacker.goback();
           this.dispose();
       }
    }
    private void pass_conn_submit()
    {
        String username = for_name.getText();
        String email = forgot_mail.getText();
        try {            
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement forget_con_pstmt = con.prepareStatement("SELECT * FROM sys_user where user_name=? and user_email=?");
            forget_con_pstmt.setString(1, username);
            forget_con_pstmt.setString(2, email);
            ResultSet rs = forget_con_pstmt.executeQuery();
            if (rs.next()) {
                Forgot_1 forget_window = new Forgot_1(username,email);
                forget_window.setVisible(true);        
                this.dispose();
            } 
            else if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "Username or Email doesn't match", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
                
            }
            con.close();
        }
        catch(Exception e3)
        {
            e3.printStackTrace();
        }
    }
    
    private void forget_c_clear()
    {
        for_name.setText("");
        forgot_mail.setText("");
    }
   
}
