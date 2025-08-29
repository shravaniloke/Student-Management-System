import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class View extends JFrame
{
   Container c;
   TextArea taData;
   JButton btnBack;

   View()
  {
    c=getContentPane();
    c.setLayout(new FlowLayout());
    c.setBackground(new Color(211, 211, 211)); // Light grey

  
TextArea taData = new TextArea(15, 45);  // Width decreased
taData.setEditable(false);
taData.setBackground(new Color(211, 211, 211)); // Light grey
taData.setFont(new Font("Arial", Font.PLAIN, 18));
btnBack = new JButton("Back");


   Font f=new Font("Arial",Font.PLAIN,26);
   taData.setFont(f);
   btnBack.setFont(f);
    
   Color btnBg = Color.WHITE;
   Color btnFg = Color.BLACK;

   btnBack.setBackground(btnBg);
   btnBack.setForeground(btnFg);


   c.add(taData);
   c.add(btnBack);

 JScrollPane scrollPane = new JScrollPane(
    taData,
    JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
    JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
);
  scrollPane.setPreferredSize(new Dimension(650, 400)); // use preferredSize instead of setBounds
  c.add(scrollPane, BorderLayout.CENTER);
 
  JPanel southPanel = new JPanel();
  southPanel.add(btnBack);
  c.add(southPanel, BorderLayout.SOUTH); 
        
  try
     {
     //  DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
       String url="jdbc:mysql://localhost:3306/sms_db";
       Connection con=DriverManager.getConnection(url,"root","Kitten@0203");

       String sql="select * from student";
       PreparedStatement pst=con.prepareStatement(sql);
       ResultSet rs=pst.executeQuery();
        StringBuilder info = new StringBuilder();

            while (rs.next()) {
                info.append("RNo : ").append(rs.getInt(1)).append(", Name : ").append(rs.getString(2))
                    .append(", S1 : ").append(rs.getDouble(3))
                    .append(", S2 : ").append(rs.getDouble(4))
                    .append(", S3 : ").append(rs.getDouble(5))
                    .append("\n");
            }

      taData.setText(info.toString());
      rs.close();
      con.close();
    }
       catch(SQLException e) {
         System.out.println("issue"+e);
    }
  btnBack.addActionListener(ae -> {
    Home h=new Home(); // 
    dispose();
        });
 
 setTitle("View Student");
 setSize(700,600);
 setLocationRelativeTo(null);
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 setVisible(true);
}
}  