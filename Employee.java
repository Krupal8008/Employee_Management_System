package ems;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.io.File;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

//https://stackoverflow.com/questions/21898053/display-records-from-mysql-database-using-jtable-in-java
//refrence for dynamic table data


public class Employee extends JFrame implements ActionListener
{
    JTextField emp_id_t,emp_name_t,emp_cont,emp_posst,empsal_id,leave_allot;
    JTextArea emp_addr;
    JButton emp_input,emp_delete,emp_update,emp_display ,emp_clear1,emp_clear2;
    JComboBox dept;
    JTable emp_table;
    JScrollPane emp_sp;
    public Employee(){
        ImageIcon emp_img=new ImageIcon("C:\\krupal_internship\\images\\emp_20.png");
        JLabel emp_img_load=new JLabel(emp_img,JLabel.CENTER);
        add(emp_img_load);
        emp_img_load.setBounds(60, 30, 150, 100);
        //"C:\krupal_internship\images\logo.PNG"
        JLabel emp_title=new JLabel("EMPLOYEE   DATA");
        add(emp_title);
        emp_title.setBounds(250, 45, 450, 100);
        emp_title.setFont(new Font("Serif", Font.PLAIN, 40));
        
        JLabel emp_id=new JLabel("Enter emp ID: ");
        add(emp_id);
        emp_id.setBounds(70,160,150,100);
        emp_id.setFont(new Font("Serif", Font.PLAIN, 25));
        emp_id_t=new JTextField();
        emp_id_t.setBounds(260,200,200,25);
        add(emp_id_t);
        
        JLabel emp_name=new JLabel("Enter name: ");
        add(emp_name);
        emp_name.setBounds(70,200,150,100);
        emp_name.setFont(new Font("Serif", Font.PLAIN, 25));
        emp_name_t=new JTextField();
        emp_name_t.setBounds(260,240,200,25);
        add(emp_name_t);
        
        JLabel emp_contact=new JLabel("Enter contact: ");
        add(emp_contact);
        emp_contact.setBounds(70,250,150,100);
        emp_contact.setFont(new Font("Serif", Font.PLAIN, 25));    
        emp_cont=new JTextField();
        emp_cont.setBounds(260,290,200,25);
        add(emp_cont);
        
        JLabel emp_address=new JLabel("Enter Address: ");
        add(emp_address);
        emp_address.setBounds(70,290,170,100);
        emp_address.setFont(new Font("Serif", Font.PLAIN, 25));
        emp_addr= new JTextArea();
        emp_addr.setBounds(260,330,280,110);
        add(emp_addr);
        
        JLabel emp_post=new JLabel("Enter Post: ");
        add(emp_post);
        emp_post.setBounds(70,420,170,100);
        emp_post.setFont(new Font("Serif", Font.PLAIN, 25));
        emp_posst=new JTextField();
        add(emp_posst);
        emp_posst.setBounds(260, 460, 200, 25);
        
        JLabel emp_dep=new JLabel("Enter Department: ");
        add(emp_dep);
        emp_dep.setBounds(70,460,200,110);
        emp_dep.setFont(new Font("Serif", Font.PLAIN, 25));
        String department[]={"IT","Production","Sales"};
        dept=new JComboBox(department);
        add(dept);
        dept.setBounds(260, 505, 200, 25);
        
        
        JLabel sal_id=new JLabel("Enter Salary ID: ");
        add(sal_id);
        sal_id.setBounds(70,500,200,110);
        sal_id.setFont(new Font("Serif", Font.PLAIN, 25));
        empsal_id=new JTextField();
        add(empsal_id);
        empsal_id.setBounds(260, 545, 200, 25);
        
        JLabel leave1=new JLabel("No. of Leaves : ");
        add(leave1);
        leave1.setBounds(70,540,200,110);
        leave1.setFont(new Font("Serif", Font.PLAIN, 25));
        JLabel leave2=new JLabel("(NOTE: if leaves are in negetive update it to zero)");
        add(leave2);
        leave2.setBounds(70,570,420,110);
        leave2.setFont(new Font("Serif", Font.PLAIN, 20));
        leave2.setForeground(Color.blue);
        leave_allot=new JTextField();
        add(leave_allot);
        leave_allot.setBounds(260, 585, 200, 25);
       
        
        ImageIcon clear_img = new ImageIcon("C:\\Users\\Exam\\Desktop\\clearog.png");
        emp_clear1 = new JButton(clear_img);
        add(emp_clear1);
        emp_clear1.addActionListener(this);
        emp_clear1.setBounds(450, 650, 40, 40);
        emp_clear1.setBorderPainted(false);
        emp_clear1.setContentAreaFilled(false);
        emp_clear1.setFocusPainted(false);
        emp_clear1.setOpaque(false);
        emp_clear1.addActionListener(this);
        
        
        //BUTTONS
        emp_input=new JButton("Input");
        add(emp_input);
        emp_input.setBounds(100, 700, 90, 40);
        emp_input.addActionListener(this);
        
        emp_delete=new JButton("delete");
        add(emp_delete);
        emp_delete.setBounds(250, 700, 90, 40);
        emp_delete.addActionListener(this);
        
        
        emp_update=new JButton("update");
        add(emp_update);
        emp_update.setBounds(100, 750, 90, 40);
        emp_update.addActionListener(this);
        
        emp_display=new JButton("display");
        add(emp_display);
        emp_display.setBounds(250, 750, 90, 40);
        emp_display.addActionListener(this);
        
        //table
        emp_table= new JTable();
        emp_table.setEnabled(false);
        // used to stop Jtable from hiding horizontal scrollbar
        emp_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        //scroolpan
        emp_sp = new JScrollPane(emp_table);
        //policy manually set to stop scrollbar error becuse of awt.constant and swing.constant
        //directly using Jscrollpane shuts down the ambiguity problem
        emp_sp.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
        emp_sp.setBounds(570, 220, 650, 600);
        add(emp_sp);
        emp_table.setBounds(570, 220, 650, 600);
        
        
        
        setLocation(550, 00);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1250,1020);
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[] args) 
    {
        Employee emp1=new Employee();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
            if (e.getSource() == emp_input) 
            {
                boolean vali_emp=full_validater();
                if (vali_emp==true)
                {
                    emp_input();
                }
            }
            else if(e.getSource() == emp_update)
            {
               boolean vali_emp=full_validater();
               if (vali_emp==true)
               {
                   emp_update();
               }
            }
            else if (e.getSource() == emp_delete)
            {
                boolean vali_emp2=part_validator();
                if (vali_emp2==true)
                {
                    emp_remove();
                }
            }
            else if(e.getSource() == emp_display)
            {
                emp_show();
            }
            else if(e.getSource() == emp_clear1)
            {
                emp_clean();
            }
        
    }
    private void emp_input()
    {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement emp_pstmt = con.prepareStatement("insert into employees (emp_id,emp_name,emp_contact,emp_address,emp_post,emp_department,sal_id,no_of_leaves) values(?,?,?,?,?,?,?,?)");  
            emp_pstmt.setInt(1, Integer.parseInt( emp_id_t.getText()));
            emp_pstmt.setString(2, emp_name_t.getText());
            emp_pstmt.setString(3, emp_cont.getText());            
            emp_pstmt.setString(4, emp_addr.getText()); 
            emp_pstmt.setString(5, emp_posst.getText()); 
            emp_pstmt.setString(6,(String) dept.getSelectedItem());
            emp_pstmt.setInt(7, Integer.parseInt( empsal_id.getText()));
            emp_pstmt.setInt(8, Integer.parseInt( leave_allot.getText()));
            
                        
            int ans = emp_pstmt.executeUpdate();
            con.close();
            JOptionPane.showMessageDialog(this, "Data inserted successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            emp_clean();
            
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
    }
    private void emp_update()
    {
        int leaves = Integer.parseInt(leave_allot.getText());
        if (leaves < 0) {
            leaves = 0;
        }
        try{
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement emp_pstmt = con.prepareStatement("update employees set emp_name=?, emp_contact=?, emp_address=?, emp_post=?, emp_department=?, sal_id=?, no_of_leaves=? where emp_id=?");
            emp_pstmt.setString(1, emp_name_t.getText());
            emp_pstmt.setString(2, emp_cont.getText());
            emp_pstmt.setString(3, emp_addr.getText());
            emp_pstmt.setString(4, emp_posst.getText());
            emp_pstmt.setString(5, (String) dept.getSelectedItem());
            emp_pstmt.setInt(6, Integer.parseInt(empsal_id.getText()));
            emp_pstmt.setInt(7, leaves);
            emp_pstmt.setInt(8, Integer.parseInt(emp_id_t.getText()));
            int ans = emp_pstmt.executeUpdate();
            con.close();
            if (ans > 0) 
            {
                JOptionPane.showMessageDialog(this, "Data updated successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
                emp_clean();
            } else {
                JOptionPane.showMessageDialog(this, "Employee ID not found", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(Exception e4)
        {
            e4.printStackTrace();
        }
    }
    private void emp_remove()
    {
        try 
        {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement emp_pstmt = con.prepareStatement("delete from employees where emp_id=?");  
            emp_pstmt.setInt(1, Integer.parseInt( emp_id_t.getText()));                      
                        
            int ans = emp_pstmt.executeUpdate();
            con.close();
            JOptionPane.showMessageDialog(this, "Data deleted successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            emp_clean();
            
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
    }
    private void emp_show()
    {
        String[] columnNames={"  employee_id  ","  name  ","  contact  ","  adress  ","  post  ","  department  ","no. of leaves"};
        DefaultTableModel model=new DefaultTableModel(columnNames,0);
        emp_table.setModel(model);
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement log_pstmt = con.prepareStatement("SELECT emp_id,emp_name,emp_contact,emp_address,emp_post,emp_department,no_of_leaves FROM employees ");
            ResultSet rs = log_pstmt.executeQuery();
            
            while(rs.next())
            {
                Object[] row={
                    rs.getInt("emp_id"),
                    rs.getString("emp_name"),
                    rs.getString("emp_contact"),
                    rs.getString("emp_address"),
                    rs.getString("emp_post"),
                    rs.getString("emp_department"),
                    rs.getInt("no_of_leaves"),
                    
                };
                model.addRow(row);
            }
            con.close();

        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
    private void emp_clean()
    {
        emp_id_t.setText("");
        emp_name_t.setText("");
        emp_cont.setText("");
        emp_addr.setText("");
        emp_posst.setText("");
        empsal_id.setText("");
        leave_allot.setText("");
    }
    public boolean full_validater()
    {
        String tepm_cont=emp_cont.getText();
        String tepm_eid=emp_id_t.getText();
        String tepm_sid=empsal_id.getText();
        String tepm_leave=leave_allot.getText();
        String tepm_name=emp_name_t.getText();
        String tepm_addr=emp_addr.getText();
        String tepm_post=emp_posst.getText();
        
        
        int i=tepm_eid.length();
        int i1=tepm_sid.length();
        int i2=tepm_leave.length();
        
        if(tepm_eid.equals("") || tepm_name.equals("") || tepm_cont.equals("") || tepm_addr.equals("") || tepm_post.equals("") || tepm_sid.equals("") || tepm_leave.equals(""))
        {
           JOptionPane.showMessageDialog(this, "Enter values in all fields", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        if (!tepm_cont.matches("\\d{10}"))
        {
           JOptionPane.showMessageDialog(this, "Contact must be 10 digits and number", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }        
        if (i==0 || i>3 || i1==0 || i1>3 || !tepm_eid.matches("\\d+") || !tepm_sid.matches("\\d+"))
        {
           JOptionPane.showMessageDialog(this, "ID must be digit | max 3 digits", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }   
        if (i2==0 || i2>3 || !tepm_leave.matches("-?\\d+"))
        {
           JOptionPane.showMessageDialog(this, "No.of leaves must be digit", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        } 
         
        return true;
    }
    public boolean part_validator()
    {
        String tepm_eid=emp_id_t.getText();
        int i=tepm_eid.length();
        
        if(i==0 || i>3 || !tepm_eid.matches("\\d+") )
        {
           JOptionPane.showMessageDialog(this, "ID must be digit | max 3 digits", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        return true;
    }
}
//if times is there add image logo

//        ImageIcon emp1_img=new ImageIcon("C:\\krupal_internship\\images\\logo.PNG");
//        JLabel emp11_img_load=new JLabel(emp1_img,JLabel.CENTER);
//        add(emp11_img_load);
//        emp11_img_load.setBounds(350, 330, 150, 100);