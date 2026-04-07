package ems;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.io.File;
import java.sql.*;
public class Forgot_1 extends JFrame implements ActionListener
{
    //opt idea     https://youtu.be/2z8lk0RkkTc?si=SmV9jEQJTXsxc9AL
    String username;
    String email;
   
    JPasswordField new_pass,con_pass;
    JButton pass_submit,simon_goback,newpass_clear;
    public Forgot_1 (String username,String email){
        this.username = username;
        this.email = email;
        
        ImageIcon for_img=new ImageIcon("C:\\krupal_internship\\images\\forgot_77.png");
        JLabel for_img_lbl=new JLabel(for_img,JLabel.CENTER);
        add(for_img_lbl);
        for_img_lbl.setBounds(320, 60, 80, 80);
        
        JLabel for_title=new JLabel("Forgot Password");
        add(for_title);
        for_title.setBounds(240, 100, 280, 150);
        for_title.setFont(new Font("Serif", Font.PLAIN, 40));
        
 
        
        JLabel for_npass=new JLabel("New Password: ");
        add(for_npass);
        for_npass.setBounds(170,200,180,100);
        for_npass.setFont(new Font("Serif", Font.PLAIN, 25));
        new_pass=new JPasswordField();
        add(new_pass);
        new_pass.setBounds(380,240,200,25);
        
        JLabel for_cpass=new JLabel("Confirm Password: ");
        add(for_cpass);
        for_cpass.setBounds(170,260,200,100);
        for_cpass.setFont(new Font("Serif", Font.PLAIN, 25));
        con_pass=new JPasswordField();
        add(con_pass);
        con_pass.setBounds(380, 300, 200, 25);
        
        
        
        
        ImageIcon clear_img = new ImageIcon("C:\\Users\\Exam\\Desktop\\clearog.png");
        newpass_clear = new JButton(clear_img);
        add(newpass_clear);
        newpass_clear.addActionListener(this);
        newpass_clear.setBounds(530, 330, 40, 40);
        newpass_clear.setBorderPainted(false);
        newpass_clear.setContentAreaFilled(false);
        newpass_clear.setFocusPainted(false);
        newpass_clear.setOpaque(false);
        newpass_clear.addActionListener(this);
       
        
        pass_submit=new JButton("Submit");
        add(pass_submit);
        pass_submit.setBounds(460, 390, 90, 40);
        pass_submit.addActionListener(this);
        
        simon_goback=new JButton("Go Back");
        add(simon_goback);
        simon_goback.setBounds(220, 390, 90, 40);
        simon_goback.addActionListener(this);
        
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750,700);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       if (e.getSource() == pass_submit) 
       {
           boolean newpasser=validate_newpass();
           if (newpasser==true)
           {
              pass_submit();
           }
       } 
       else if (e.getSource() == newpass_clear)
       {
           newpass_n_clear();
       } 
       else if (e.getSource() == simon_goback)
       {
           Signup gobacker=new Signup();
           gobacker.goback();
           this.dispose();
       }
    }
    private void  pass_submit()
    {
        try {
            String pass_temp = new String(con_pass.getPassword());
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement newpass_pstmt = con.prepareStatement("update sys_user set user_password=? where user_name=? and user_email=?");  
            newpass_pstmt.setString(1, pass_temp);
            newpass_pstmt.setString(2, username);
            newpass_pstmt.setString(3, email);
                        
            int ans = newpass_pstmt.executeUpdate();
            con.close();
            JOptionPane.showMessageDialog(this, "Password changed successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            newpass_n_clear();
            
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
    }
    private boolean validate_newpass()
    {   
        String new_temp = new String(new_pass.getPassword());
        String con_temp = new String(con_pass.getPassword());
        if(new_temp.equals("") || con_temp.equals("") )
        {
           JOptionPane.showMessageDialog(this, "Enter values in all fields", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        if(new_temp.length()<6)
        {
           JOptionPane.showMessageDialog(this, "Passwrod must be atlest 6 digits", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        if(!new_temp.equals(con_temp))
        {
           JOptionPane.showMessageDialog(this, "Password does not match: try again", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        
        
        
        return true;
    }
    private void newpass_n_clear()
    {
        new_pass.setText("");
        con_pass.setText("");
    }
}
