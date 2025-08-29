import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class Update extends JFrame
{
  Container c;
  JLabel labRno,labName,labs1,labs2,labs3;
  JTextField txtRno,txtName,txts1,txts2,txts3;
  JButton btnSave,btnBack;
  
  Update()
 {
   c=getContentPane();
   c.setLayout(new FlowLayout());
   c.setBackground(new Color(255, 182, 193)); // Light pink

   labRno=new JLabel("Enter Rno:");
   txtRno=new JTextField(15);
   labName=new JLabel("Enter Name:");
   txtName=new JTextField(15);
   labs1=new JLabel("Enter Sub1 Marks:");
   txts1=new JTextField(15);
   labs2=new JLabel("Enter Sub2 Marks:");
   txts2=new JTextField(15);
   labs3=new JLabel("Enter Sub3 Marks:");
   txts3=new JTextField(15);
   btnSave=new JButton("Save");
   btnBack=new JButton("Back");

   Font f=new Font("Arail",Font.BOLD,40);
   labRno.setFont(f);
   txtRno.setFont(f);
   labName.setFont(f);
   txtName.setFont(f);
   labs1.setFont(f);
   txts1.setFont(f);
   labs2.setFont(f); 
   txts2.setFont(f);
   labs3.setFont(f);
   txts3.setFont(f);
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
   c.add(labName);
   c.add(txtName);
   c.add(labs1);
   c.add(txts1);
   c.add(labs2);
   c.add(txts2);
   c.add(labs3);
   c.add(txts3);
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

       String sql = "UPDATE student SET name=?, s1=?, s2=?, s3=? WHERE rno=?";
       PreparedStatement pst = con.prepareStatement(sql);
       int rno=Integer.parseInt(txtRno.getText());
       String name=txtName.getText();
       int s1=Integer.parseInt(txts1.getText());
       int s2=Integer.parseInt(txts2.getText());
       int s3=Integer.parseInt(txts3.getText());
        pst.setString(1, name);
        pst.setInt(2, s1);
        pst.setInt(3, s2);
        pst.setInt(4, s3);
        pst.setInt(5, rno);
        pst.executeUpdate();
       JOptionPane.showMessageDialog(c,"record updated");
       txtRno.setText("");
       txtName.setText("");
       txts1.setText("");
       txts2.setText("");
       txts3.setText("");
       txtRno.requestFocus();
       con.close();
     }
       catch(SQLException e) {
        JOptionPane.showMessageDialog(c,"issue"+e);
    }
 };
 btnSave.addActionListener(b);
 
 setTitle("Update Student");
 setSize(600,800);
 setLocationRelativeTo(null);
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 setVisible(true);
}
}


       
  

       



 