package ems;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.awt.Color;
import java.io.File;

public class Dashboard extends JFrame implements ActionListener{
    
    JButton employee,salary,attendence;
    
    public Dashboard() 
    {
        ImageIcon emp_img=new ImageIcon("C:\\krupal_internship\\images\\logo.png");
        JLabel emp_img_load=new JLabel(emp_img,JLabel.CENTER);
        add(emp_img_load);
        emp_img_load.setBounds(60, 30, 190, 140);
        
        JLabel dash_title=new JLabel("Employee Management System");
        add(dash_title);
        dash_title.setBounds(350, 65, 750, 100);
        dash_title.setFont(new Font("Serif", Font.PLAIN, 50));
        
        JPanel pan=new JPanel(null);
        add(pan);
        pan.setBounds(490, 200, 1300, 750);
        pan.setBackground(Color.gray);
        
        
        
        ImageIcon emp_dash=new ImageIcon("C:\\krupal_internship\\images\\emp_20.png");
        employee=new JButton(emp_dash);
        add(employee);
        employee.setBounds(100, 300, 102, 102);
        employee.addActionListener(this);
        JLabel emp_desc=new JLabel("Employee Data");
        add(emp_desc);
        emp_desc.setBounds(100, 370, 200, 100);
        emp_desc.setFont(new Font("Serif", Font.BOLD, 20));
        
        
        ImageIcon attend_dash=new ImageIcon("C:\\krupal_internship\\images\\attendence_23.png");
        attendence=new JButton(attend_dash);
        add(attendence);
        attendence.setBounds(100, 450, 120, 120);
        attendence.addActionListener(this);
        JLabel attend_desc=new JLabel("Attendence Data");
        add(attend_desc);
        attend_desc.setBounds(100, 540, 200, 100);
        attend_desc.setFont(new Font("Serif", Font.BOLD, 20));
        
        ImageIcon salary_dash=new ImageIcon("C:\\krupal_internship\\images\\salary_25.png");
        salary=new JButton(salary_dash);
        add(salary);
        salary.setBounds(100, 620, 120, 120);
        salary.addActionListener(this);
        JLabel Salary_desc=new JLabel("Salary Data");
        add(Salary_desc);
        Salary_desc.setBounds(100, 710, 200, 100);
        Salary_desc.setFont(new Font("Serif", Font.BOLD, 20));
        
        
       
        
        getContentPane().setBackground(Color.decode("#ffe9ec"));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
//        setResizable(false);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setSize(1150,920);
        setLayout(null);
        setVisible(true);
    }    
    public static void main(String[] args) {
        Dashboard dash=new Dashboard();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       if (e.getSource() == employee) 
       {
            Employee empobj=new Employee();
            empobj.setVisible(true);
       }
       else if (e.getSource() == salary)
       {
           Salary salobj=new Salary();
           salobj.setVisible(true);
       }
       else if (e.getSource() == attendence)
       {
           Attendence attendobj=new Attendence();
           attendobj.setVisible(true);
       }
    }
}

