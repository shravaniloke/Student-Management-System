import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Home extends JFrame
{
  Container c;
  JButton btnAdd,btnView,btnUpdate,btnDelete;
  
  Home()
{
  c=getContentPane();
  c.setLayout(new FlowLayout());
  c.setBackground(new Color(173, 216, 230)); // Light Blue

  btnAdd=new JButton("Add Student");
  btnView=new JButton("View Student");
  btnUpdate=new JButton("Update Student");
  btnDelete=new JButton("Delete Student");

  Font f=new Font("Arial",Font.BOLD,40);
  btnAdd.setFont(f);
  btnView.setFont(f);
  btnUpdate.setFont(f);
  btnDelete.setFont(f);
 
 Color btnBg = Color.WHITE;
        Color btnFg = Color.BLACK;

        btnAdd.setBackground(btnBg);
        btnAdd.setForeground(btnFg);

        btnView.setBackground(btnBg);
        btnView.setForeground(btnFg);

        btnUpdate.setBackground(btnBg);
        btnUpdate.setForeground(btnFg);

        btnDelete.setBackground(btnBg);
        btnDelete.setForeground(btnFg);


  
  c.add(btnAdd);
  c.add(btnView);
  c.add(btnUpdate);
  c.add(btnDelete);

   btnAdd.addActionListener(e -> {
            Add ad = new Add();
            dispose();
        });

        btnView.addActionListener(e -> {
            View v = new View();
            dispose();
        });

        btnUpdate.addActionListener(e -> {
            Update u = new Update();
            dispose();
        });

        btnDelete.addActionListener(e -> {
            Delete de = new Delete();
            dispose();
        });

  setTitle("S.M.S");
  setSize(500,500);
  setLocationRelativeTo(null);
  setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  setVisible(true);
 }


public static void main(String[] args) {
        new Home();
    }
}
