package ems;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.io.File;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class Attendence extends JFrame implements ActionListener
{
    JTextField attend_id_t,attend_empid,attend_sal,wokingdays,days_present,leave_taken;
    JButton attend_insert,attend_update,attend_delete,attend_display,attend_clear1;
    JTable attend_table;
    JScrollPane attend_sp;
    Attendence(){
        
        ImageIcon attend_img=new ImageIcon("C:\\krupal_internship\\images\\attendence_23.png");
        JLabel attend_img_load=new JLabel(attend_img,JLabel.CENTER);
        add(attend_img_load);
        attend_img_load.setBounds(60, 30, 170, 120);
        
        JLabel emp_title=new JLabel("Attendance Data");
        add(emp_title);
        emp_title.setBounds(250, 45, 450, 100);
        emp_title.setFont(new Font("Serif", Font.PLAIN, 40));
        
        JLabel attend_id=new JLabel("Enter AttendID: ");
        add(attend_id);
        attend_id.setBounds(70,150,170,100);
        attend_id.setFont(new Font("Serif", Font.PLAIN, 25));
        attend_id_t=new JTextField();
        add(attend_id_t);
        attend_id_t.setBounds(280, 190, 200, 25);
        
        JLabel emp_atd_id=new JLabel("Enter EmpID: ");
        add(emp_atd_id);
        emp_atd_id.setBounds(70,200,170,100);
        emp_atd_id.setFont(new Font("Serif", Font.PLAIN, 25));
        attend_empid=new JTextField();
        add(attend_empid);
        attend_empid.setBounds(280, 240, 200, 25);
                
        JLabel attend_sal_id=new JLabel("Enter Salary ID: ");
        add(attend_sal_id);
        attend_sal_id.setBounds(70,250,170,100);
        attend_sal_id.setFont(new Font("Serif", Font.PLAIN, 25));
        attend_sal=new JTextField();
        add(attend_sal);
        attend_sal.setBounds(280, 290, 200, 25);
                 
        JLabel workday=new JLabel("N0.of WorkingDay: ");
        add(workday);
        workday.setBounds(70,300,210,100);
        workday.setFont(new Font("Serif", Font.PLAIN, 25));
        wokingdays=new JTextField();
        add(wokingdays);
        wokingdays.setBounds(280, 340, 200, 25);
        
        JLabel presentday=new JLabel("Days Present");
        add(presentday);
        presentday.setBounds(70,350,210,100);
        presentday.setFont(new Font("Serif", Font.PLAIN, 25));
        days_present=new JTextField(); 
        add(days_present);
        days_present.setBounds(280, 390, 200, 25);
        
        JLabel no_leave=new JLabel("Leaves Taken");
        add(no_leave);
        no_leave.setBounds(70,400,210,100);
        no_leave.setFont(new Font("Serif", Font.PLAIN, 25));
        leave_taken=new JTextField(); 
        add(leave_taken);
        leave_taken.setBounds(280, 440, 200, 25);
        
        
        //Buttom
        
        ImageIcon clear_img = new ImageIcon("C:\\Users\\Exam\\Desktop\\clearog.png");
        attend_clear1 = new JButton(clear_img);
        add(attend_clear1);
        attend_clear1.addActionListener(this);
        attend_clear1.setBounds(420, 520, 40, 40);
        attend_clear1.setBorderPainted(false);
        attend_clear1.setContentAreaFilled(false);
        attend_clear1.setFocusPainted(false);
        attend_clear1.setOpaque(false);
        attend_clear1.addActionListener(this);
        
        
        attend_insert=new JButton("Input");
        add(attend_insert);
        attend_insert.setBounds(100, 600, 90, 40);
        attend_insert.addActionListener(this);
        
        attend_delete=new JButton("delete");
        add(attend_delete);
        attend_delete.setBounds(250, 600, 90, 40);
        attend_delete.addActionListener(this);
        
        attend_update=new JButton("update");
        add(attend_update);
        attend_update.setBounds(100, 650, 90, 40);
        attend_update.addActionListener(this);
        
        attend_display=new JButton("display");
        add(attend_display);
        attend_display.setBounds(250, 650, 90, 40);
        attend_display.addActionListener(this);
        
        
        attend_table= new JTable();
        attend_table.setEnabled(false);
        // used to stop Jtable from hiding horizontal scrollbar
        attend_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        attend_sp = new JScrollPane(attend_table);
        //policy manually set to stop scrollbar error becuse of awt.constant and swing.constant
        //directly using Jscrollpane shuts down the ambiguity problem
        attend_sp.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
        attend_sp.setBounds(530, 200, 580, 530);
        add(attend_sp);
        
        attend_table.setBounds(530, 200, 580, 530);

        
        
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1150,920);
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[] args) {
        Attendence attend=new Attendence();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == attend_insert) 
            {
                boolean vali_emp=full_validatattend();
                if (vali_emp==true)
                {
                    attend_input();
                }
            }
            else if(e.getSource() == attend_update)
            {
                boolean vali_emp3=full_validatattend();
                if (vali_emp3==true)
                {
                    attend_update();
                }
               
            }
            else if (e.getSource() == attend_delete)
            {
                boolean vali_emp2=part_validatattend();
                if (vali_emp2==true)
                {
                    attend_remove();
                }
            }
            else if(e.getSource() == attend_display)
            {
                attend_show();
            }
            else if(e.getSource() == attend_clear1)
            {
                attend_clean();
            }
    }
    private void attend_input()
    {
        int current=0,new_leave=0;
        int live=Integer.parseInt( leave_taken.getText());
        if (live>0)
        {
            try{
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement current_leave = con.prepareStatement("select no_of_leaves from employees where emp_id=?");
            current_leave.setInt(1, Integer.parseInt( attend_empid.getText()));
            ResultSet rs=current_leave.executeQuery();
            if (rs.next())
                current=rs.getInt("no_of_leaves");
            new_leave=current-live;
            PreparedStatement update_leave = con.prepareStatement("update employees set no_of_leaves=? where emp_id=?");
            update_leave.setInt(1, new_leave);
            update_leave.setInt(2, Integer.parseInt( attend_empid.getText()));
            update_leave.executeUpdate();
            }
            catch(Exception lev){lev.printStackTrace();}
        }
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement attend_pstmt = con.prepareStatement("insert into attendence (attend_id,emp_id,sal_id,working_days,days_present,leave_taken) values(?,?,?,?,?,?)");  
            attend_pstmt.setInt(1, Integer.parseInt( attend_id_t.getText()));
            attend_pstmt.setInt(2, Integer.parseInt( attend_empid.getText()));
            attend_pstmt.setInt(3, Integer.parseInt( attend_sal.getText()));
            attend_pstmt.setInt(4, Integer.parseInt( wokingdays.getText()));
            attend_pstmt.setInt(5, Integer.parseInt( days_present.getText()));
            attend_pstmt.setInt(6, Integer.parseInt( leave_taken.getText()));
                        
            int ans = attend_pstmt.executeUpdate();
            con.close();
            JOptionPane.showMessageDialog(this, "Data inserted successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            attend_clean();
            
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
    }
    private void attend_update()
    {
        //updated leave employee has taken
        int newleave = Integer.parseInt(leave_taken.getText());
        //the leave that was entered in attendence table
        int oldleave=0;
        int currentleave=0;
        
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            
            // this is for  getting currently stored value of leave_taken 
            PreparedStatement  current_leave_ps= con.prepareStatement("select leave_taken from attendence where attend_id=?");
            current_leave_ps.setInt(1, Integer.parseInt( attend_id_t.getText()));                  
            ResultSet rs1=current_leave_ps.executeQuery();
            if(rs1.next())
            {
               oldleave=rs1.getInt("leave_taken");
            }
             // this is for  getting currently stored value of employee no_of_leaves  
            PreparedStatement emp_cuurent_leave = con.prepareStatement("select no_of_leaves from employees where emp_id=?");
            emp_cuurent_leave.setInt(1, Integer.parseInt(attend_empid.getText()));
            ResultSet rs2 = emp_cuurent_leave.executeQuery();
            if (rs2.next()) {
                currentleave = rs2.getInt("no_of_leaves");
            }
            //fixing no of leaves employee has which was altered due to wrong entry
            int adjustedLeave = currentleave + oldleave - newleave;
            PreparedStatement ps3 = con.prepareStatement("update employees set no_of_leaves=? where emp_id=?");
            ps3.setInt(1, adjustedLeave);
            ps3.setInt(2, Integer.parseInt(attend_empid.getText()));
            ps3.executeUpdate();
            
            PreparedStatement ps4 = con.prepareStatement("update attendence set emp_id=?, sal_id=?, working_days=?, days_present=?, leave_taken=? where attend_id=?");
            ps4.setInt(1, Integer.parseInt(attend_empid.getText()));
            ps4.setInt(2, Integer.parseInt(attend_sal.getText()));
            ps4.setInt(3, Integer.parseInt(wokingdays.getText()));
            ps4.setInt(4, Integer.parseInt(days_present.getText()));
            ps4.setInt(5, newleave);
            ps4.setInt(6, Integer.parseInt(attend_id_t.getText()));
            ps4.executeUpdate();
            
            con.close();
            JOptionPane.showMessageDialog(this, "Data updated successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            attend_clean();
            
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
   
    }
    private void attend_remove()
    {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            PreparedStatement attend_pstmt = con.prepareStatement("delete from attendence where attend_id=?");
            attend_pstmt.setInt(1, Integer.parseInt( attend_id_t.getText()));                  
            int ans = attend_pstmt.executeUpdate();
            con.close();
            JOptionPane.showMessageDialog(this, "Data deleted successfully", 
                                   "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            attend_clean();
            
        }
        catch(Exception e2)
        {
            e2.printStackTrace();
        }
    }
    private void attend_show()
    {
        String[] columnNames={"Attendence ID","Employee ID","Name","Contact","Working Days","Days Present","Leave Taken"};
        DefaultTableModel attend_model=new DefaultTableModel(columnNames,0);
        attend_table.setModel(attend_model);
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "");
            String sql="select attn.attend_id,emp.emp_id,emp.emp_name,emp.emp_contact,attn.working_days,attn.days_present,attn.leave_taken from employees emp left join attendence attn on attn.emp_id=emp.emp_id";
            PreparedStatement log_pstmt = con.prepareStatement(sql);
            ResultSet rs = log_pstmt.executeQuery();
            
            while(rs.next())
            {
                Object[] row={
                    rs.getInt("attend_id"),
                    rs.getInt("emp_id"),
                    rs.getString("emp_name"),
                    rs.getString("emp_contact"),
                    rs.getInt("working_days"),
                    rs.getInt("days_present"),
                    rs.getInt("leave_taken"),
                    
                                       
                };
                attend_model.addRow(row);
            }
            con.close();

        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
    private void attend_clean()
    {
        attend_id_t.setText("");
        attend_empid.setText("");
        attend_sal.setText("");
        wokingdays.setText("");
        days_present.setText("");
        leave_taken.setText("");
    }
    public boolean full_validatattend()
    {
        String a_attendid=attend_id_t.getText();
        String a_empid=attend_empid.getText();
        String a_sal_id=attend_sal.getText();
        String a_work=wokingdays.getText();
        String a_present=days_present.getText();
        String a_leave=leave_taken.getText();
        
       
                
        int i=a_attendid.length();
        int i1=a_empid.length();
        int i2=a_sal_id.length();
        if(a_attendid.trim().isEmpty() || a_empid.trim().isEmpty() || a_sal_id.trim().isEmpty() || a_work.trim().isEmpty() || a_present.trim().isEmpty() || a_leave.trim().isEmpty())
        {
           JOptionPane.showMessageDialog(this, "Enter values in all fields", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }
        if (i==0 || i>3 || i1==0 || i1>3 || i2==0 || i2>3 ||!a_attendid.matches("\\d+") || !a_empid.matches("\\d+") || !a_sal_id.matches("\\d+"))
        {
           JOptionPane.showMessageDialog(this, "ID must be digit | max 3 digits", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        } 
        return true;
    }
    public boolean part_validatattend()
    {
        String tepm_attendid=attend_id_t.getText();
        int i=tepm_attendid.length();
        
        if(i==0 || i>3 || !tepm_attendid.matches("\\d+") )
        {
           JOptionPane.showMessageDialog(this, "ID must be digit | max 3 digits", 
                                   "ERROR", JOptionPane.ERROR_MESSAGE);
           return false;
        }

        return true;
    }
}

