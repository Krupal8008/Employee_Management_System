package ems;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.io.File;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.ScrollPaneConstants;

public class Salary extends JFrame implements ActionListener{
    
    JTextField salary_id,sal_emp_id_t,base_salary,ebi,tax_and_pf,attned_id_sal;
    JButton sal_insert,sal_update,sal_delete,sal_display,sal_clear1;
    JTable sal_table;
    JScrollPane sal_sp;
    Salary(){
        ImageIcon emp_img=new ImageIcon("C:\\krupal_internship\\images\\salary_25.png");
        JLabel emp_img_load=new JLabel(emp_img,JLabel.CENTER);
        add(emp_img_load);
        emp_img_load.setBounds(60, 30, 170, 120);
        
        JLabel sal_title=new JLabel("SALARY   DATA");
        add(sal_title);
        sal_title.setBounds(280, 65, 450, 100);
        sal_title.setFont(new Font("Serif", Font.PLAIN, 40));
        
        JLabel salary_id_l=new JLabel("Enter Salary ID: ");
        add(salary_id_l);
        salary_id_l.setBounds(70,150,180,100);
        salary_id_l.setFont(new Font("Serif", Font.PLAIN, 25));
        salary_id=new JTextField();
        salary_id.setBounds(260,190,200,25);
        add(salary_id);
        
        JLabel sal_emp_id=new JLabel("Enter Emp ID: ");
        add(sal_emp_id);
        sal_emp_id.setBounds(70,200,180,100);
        sal_emp_id.setFont(new Font("Serif", Font.PLAIN, 25));
        sal_emp_id_t=new JTextField();
        sal_emp_id_t.setBounds(260,240,200,25);
        add(sal_emp_id_t);
        
        JLabel base_sal_lbl=new JLabel("Enter Base salary: ");
        add(base_sal_lbl);
        base_sal_lbl.setBounds(70,240,200,100);
        base_sal_lbl.setFont(new Font("Serif", Font.PLAIN, 25));
        base_salary=new JTextField();
        base_salary.setBounds(260,285,200,25);
        add(base_salary);
        
        JLabel ebi_lbl=new JLabel("EBI     : ");
        add(ebi_lbl);
        ebi_lbl.setBounds(70,280,200,100);
        ebi_lbl.setFont(new Font("Serif", Font.PLAIN, 25));
        JLabel ebi_lbl2=new JLabel("*Employee Benefit Expences");
        add(ebi_lbl2);
        ebi_lbl2.setBounds(70,310,250,100);
        ebi_lbl2.setFont(new Font("Serif", Font.BOLD, 20));
        ebi_lbl2.setForeground(Color.red);
        ebi=new JTextField();
        add(ebi);
        ebi.setBounds(260,320,200,25);
        
        
        
        JLabel tax_pf_lbl=new JLabel("Tax and PF: ");
        add(tax_pf_lbl);
        tax_pf_lbl.setBounds(70,390,250,100);
        tax_pf_lbl.setFont(new Font("Serif", Font.PLAIN, 25));
        tax_and_pf=new JTextField();
        add(tax_and_pf);
        tax_and_pf.setBounds(260,430,200,25);
        
        JLabel attned_id_sal_lbl=new JLabel("Attendence ID: ");
        add(attned_id_sal_lbl);
        attned_id_sal_lbl.setBounds(70,430,250,100);
        attned_id_sal_lbl.setFont(new Font("Serif", Font.PLAIN, 25));       
        attned_id_sal=new JTextField();
        add(attned_id_sal);
        attned_id_sal.setBounds(260,470,200,25);
        
        // botton
        
        ImageIcon clear_img = new ImageIcon("C:\\Users\\Exam\\Desktop\\clearog.png");
        sal_clear1 = new JButton(clear_img);
        add(sal_clear1);
        sal_clear1.addActionListener(this);
        sal_clear1.setBounds(420, 520, 40, 40);
        sal_clear1.setBorderPainted(false);
        sal_clear1.setContentAreaFilled(false);
        sal_clear1.setFocusPainted(false);
        sal_clear1.setOpaque(false);
        sal_clear1.addActionListener(this);
        
        
        sal_insert=new JButton("Input");
        add(sal_insert);
        sal_insert.setBounds(100, 600, 90, 40);
        sal_insert.addActionListener(this);
        
        sal_delete=new JButton("delete");
        add(sal_delete);
        sal_delete.setBounds(250, 600, 90, 40);
        sal_delete.addActionListener(this);
        
        sal_update=new JButton("update");
        add(sal_update);
        sal_update.setBounds(100, 650, 90, 40);
        sal_update.addActionListener(this);
        
        sal_display=new JButton("display");
        add(sal_display);
        sal_display.setBounds(250, 650, 90, 40);
        sal_display.addActionListener(this);   
        
        
        
        
        sal_table= new JTable();
        sal_table.setEnabled(false);
        // used to stop Jtable from hiding horizontal scrollbar
        sal_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        sal_sp = new JScrollPane(sal_table);
        //policy manually set to stop scrollbar error becuse of awt.constant and swing.constant
        //directly using Jscrollpane shuts down the ambiguity problem
        sal_sp.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
        
       
        sal_sp.setBounds(570, 220, 650, 600);
        add(sal_sp);
        sal_table.setBounds(570, 220, 650, 600);

        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1250,1020);
        setLayout(null);
        setVisible(true);
    }    
    public static void main(String[] args) 
    {
        Salary salvy=new Salary();
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == sal_insert) 
            {
                boolean vali_emp=full_validatsal();
                if (vali_emp==true)
                {
                    sal_input();
                }
            }
            else if(e.getSource() == sal_update)
            {
               boolean vali_emp3=full_validatsal();
                if (vali_emp3==true)
                {
                    sal_update();
                }
            }
            else if (e.getSource() == sal_delete)
            {
                boolean vali_emp2=part_validatsal();
                if (vali_emp2==true)
                {
                    sal_remove();
                }
            }
            else if(e.getSource() == sal_display)
            {
                sal_show();
            }
            else if(e.getSource() == sal_clear1)
            {
                sal_clean();
            }
    }
    //Insert your dtaa
    private void sal_input()
    {
        int current=0;
        int salary_fine=0;
        int month_days=0;
        int base= Integer.parseInt( base_salary.getText());
        int ebi_exp= Integer.parseInt( ebi.getText());
        int taxpf= Integer.parseInt( tax_and_pf.getText());
        int g_sal=0;
        int net_sal=0;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            //fetching no of leaves if negetive then salary will be deducted
            PreparedStatement leave_sal=con.prepareStatement("select no_of_leaves from employees where emp_id=?");
            leave_sal.setInt(1, Integer.parseInt( sal_emp_id_t.getText()));
            ResultSet rs=leave_sal.executeQuery();
            if (rs.next()){
                current=rs.getInt("no_of_leaves");
            }
            g_sal= base+ebi_exp;
            if(current<0)
            {
                PreparedStatement noof_days=con.prepareStatement("select working_days from attendence where attend_id=?");
                noof_days.setInt(1, Integer.parseInt( attned_id_sal.getText()));
                ResultSet rs1=noof_days.executeQuery();
                if(rs1.next()){
                    month_days=rs1.getInt("working_days");
                }
                //converts the negetive leave into positive for calculation
                int unpaidLeaves = Math.abs(current);
                //it calculates the salary for each day
                double perDay = (double) g_sal / month_days;
                //multiplying it with no of leaves ti to find the fine to be charged
                salary_fine = (int) (perDay * unpaidLeaves);
            }
            else  { salary_fine = 0;}
            
             
            net_sal=g_sal - taxpf - salary_fine;
            
            PreparedStatement sal_pstmt = con.prepareStatement("insert into salary (sal_id,emp_id,sal_base,ebi,gross_salary,net_salary,tax_and_pf,attend_id) values (?,?,?,?,?,?,?,?)  ");  
            sal_pstmt.setInt(1, Integer.parseInt( salary_id.getText()));            
            sal_pstmt.setInt(2, Integer.parseInt( sal_emp_id_t.getText()));            
            sal_pstmt.setInt(3,base);            
            sal_pstmt.setInt(4,ebi_exp);            
            sal_pstmt.setInt(5,g_sal);            
            sal_pstmt.setInt(6,net_sal );            
            sal_pstmt.setInt(7,taxpf);            
            sal_pstmt.setInt(8, Integer.parseInt( attned_id_sal.getText()));            
                        
            int ans = sal_pstmt.executeUpdate();
            con.close();
            JOptionPane.showMessageDialog(this, "Data inserted successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            sal_clean();
            
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
    }
    private void sal_update()
    {
        int current = 0;
        int salary_fine = 0;
        int month_days = 0;
        int base = Integer.parseInt(base_salary.getText());
        int ebi_exp = Integer.parseInt(ebi.getText());
        int taxpf = Integer.parseInt(tax_and_pf.getText());
        int g_sal = base + ebi_exp;
        int net_sal;

        try 
        {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            //fetching no of leaves if negetive then salary will be deducted
            PreparedStatement leave_sal=con.prepareStatement("select no_of_leaves from employees where emp_id=?");
            leave_sal.setInt(1, Integer.parseInt( sal_emp_id_t.getText()));
            ResultSet rs=leave_sal.executeQuery();
            if (rs.next()){
                current=rs.getInt("no_of_leaves");
            }
            g_sal= base+ebi_exp;
            if(current<0)
            {
                PreparedStatement noof_days=con.prepareStatement("select working_days from attendence where attend_id=?");
                noof_days.setInt(1, Integer.parseInt( attned_id_sal.getText()));
                ResultSet rs1=noof_days.executeQuery();
                if(rs1.next()){
                    month_days=rs1.getInt("working_days");
                }
                //converts the negetive leave into positive for calculation
                int unpaidLeaves = Math.abs(current);
                //it calculates the salary for each day
                double perDay = (double) g_sal / month_days;
                //multiplying it with no of leaves ti to find the fine to be charged
                salary_fine = (int) (perDay * unpaidLeaves);
            }
            else  
            { 
                salary_fine = 0;
            }
            net_sal=g_sal - taxpf - salary_fine;
            //Now updating actual data without manually calculating salary values
            PreparedStatement sal_pstmt = con.prepareStatement("update salary set emp_id=?, sal_base=?, ebi=?, gross_salary=?, net_salary=?, tax_and_pf=?, attend_id=? where sal_id=?");
            sal_pstmt.setInt(1, Integer.parseInt(sal_emp_id_t.getText()));
            sal_pstmt.setInt(2, base);
            sal_pstmt.setInt(3, ebi_exp);
            sal_pstmt.setInt(4, g_sal);
            sal_pstmt.setInt(5, net_sal);
            sal_pstmt.setInt(6, taxpf);
            sal_pstmt.setInt(7, Integer.parseInt(attned_id_sal.getText()));
            sal_pstmt.setInt(8, Integer.parseInt(salary_id.getText()));
            int ans = sal_pstmt.executeUpdate();
            con.close();            
            if (ans > 0) {
                JOptionPane.showMessageDialog(this, "Data inserted successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
                sal_clean();
            } 
            else
            {
                JOptionPane.showMessageDialog(this, "Salary ID not found", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
    }
    private void sal_remove()
    {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement sal_pstmt = con.prepareStatement("delete from salary where sal_id=?");  
            sal_pstmt.setInt(1, Integer.parseInt( salary_id.getText()));            
            
            int ans = sal_pstmt.executeUpdate();
            con.close();
            JOptionPane.showMessageDialog(this, "Data Deleted successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            sal_clean();
            
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
    }
    private void sal_show()
    {
        String[] columnNames={"Salary id","Employee id","Name","contact","base salary","ebi","groos salary","net salary","taxx and pf"};
        DefaultTableModel sal_model=new DefaultTableModel(columnNames,0);
        sal_table.setModel(sal_model);
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            String sql="SELECT sal.sal_id,emp.emp_id,emp.emp_name,emp.emp_contact,sal.sal_base,sal.ebi,sal.gross_salary,sal.net_salary,sal.tax_and_pf from employees emp left join salary sal ON emp.emp_id=sal.emp_id";
            PreparedStatement log_pstmt = con.prepareStatement(sql);
            ResultSet rs = log_pstmt.executeQuery();
            
            while(rs.next())
            {
                Object[] row={
                    rs.getInt("sal_id"),
                    rs.getInt("emp_id"),
                    rs.getString("emp_name"),
                    rs.getString("emp_contact"),
                    rs.getInt("sal_base"),
                    rs.getInt("ebi"),
                    rs.getInt("gross_salary"),
                    rs.getInt("net_salary"),
                    rs.getInt("tax_and_pf")     
                    
                };
                sal_model.addRow(row);
            }
            con.close();

        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
    //clear function
    private void sal_clean()
    {
        salary_id.setText("");
        sal_emp_id_t.setText("");
        base_salary.setText("");
        ebi.setText("");
        tax_and_pf.setText("");
        attned_id_sal.setText("");
    }
    //fuul validation for input
    private boolean full_validatsal()
    {
        String tepm_sid=salary_id.getText();
        String tepm_eid=sal_emp_id_t.getText();
        String tepm_attend=attned_id_sal.getText();
        String tepm_base_sal=base_salary.getText();
        String tepm_ebi=ebi.getText();
        String tepm_taxpf=tax_and_pf.getText();
       
                
        int i=tepm_eid.length();
        int i1=tepm_sid.length();
        int i2=tepm_attend.length();
        if(tepm_sid.trim().isEmpty() || tepm_eid.trim().isEmpty() || tepm_base_sal.trim().isEmpty() || tepm_ebi.trim().isEmpty() || tepm_taxpf.trim().isEmpty() ||  tepm_attend.trim().isEmpty())
        {
           JOptionPane.showMessageDialog(this, "Enter values in all fields", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        if (i==0 || i>3 || i1==0 || i1>3 || i2==0 || i2>3 ||!tepm_eid.matches("\\d+") || !tepm_attend.matches("\\d+") || !tepm_sid.matches("\\d+"))
        {
           JOptionPane.showMessageDialog(this, "ID must be digit | max 3 digits", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        } 
        
        return true;
    }
    // part validation for delete
    private boolean part_validatsal()
    {
        String tepm_salid=salary_id.getText();
        int i=tepm_salid.length();
        
        if(i==0 || i>3 || !tepm_salid.matches("\\d+") )
        {
           JOptionPane.showMessageDialog(this, "ID must be digit | max 3 digits", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        return true;

    }
    
}
//sal.sal_id,emp.emp_id,emp.emp_name,emp.emp_contact,sal.sal_base,sal.ebi,sal.gross_salary,sal.net_salary,sal.tax_and_pf
