import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class Delete extends JFrame
{
   Container c;
   JLabel labRno;
   JTextField txtRno;
   JButton btnSave,btnBack;
 
 Delete()
{
  c=getContentPane();
  c.setLayout(new FlowLayout());
 c.setBackground(new Color(204, 255, 204)); // Light green


  labRno=new JLabel("Enter Rno:");
  txtRno=new JTextField(15);
  btnSave=new JButton("Save");
  btnBack=new JButton("Back");

  Font f=new Font("Arial",Font.BOLD,40);
  labRno.setFont(f);
  txtRno.setFont(f);
  btnSave.setFont(f);
  btnBack.setFont(f);

  Color btnBg = Color.WHITE;
  Color btnFg = Color.BLACK;

btnSave.setBackground(btnBg);
btnSave.setForeground(btnFg);
btnBack.setBackground(btnBg);
btnBack.setForeground(btnFg);
  
  c.add(labRno);
  c.add(txtRno);
  c.add(btnSave);
  c.add(btnBack);
 
  ActionListener a=(ae)->{
    Home h=new Home();
    dispose();
 };
  btnBack.addActionListener(a);

 ActionListener b=(ae)->{
    try 
   {
      // DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
       String url="jdbc:mysql://localhost:3306/sms_db";
       Connection con=DriverManager.getConnection(url,"root","Kitten@0203");

       String sql="delete from student where rno=?";
       PreparedStatement pst=con.prepareStatement(sql);
       int rno=Integer.parseInt(txtRno.getText());
       pst.setInt(1,rno);
       int r=pst.executeUpdate();
       JOptionPane.showMessageDialog(c,"record deleted");
       txtRno.setText("");
        txtRno.requestFocus();
       con.close();
     }
      catch(SQLException e) {
         JOptionPane.showMessageDialog(c,"issue"+e);
   } 
 };
 btnSave.addActionListener(b);

setTitle("Delete Student");
 setSize(600,450);
 setLocationRelativeTo(null);
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 setVisible(true);
}
}  

  
  
  