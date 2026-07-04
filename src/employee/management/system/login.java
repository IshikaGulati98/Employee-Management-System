package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;

public class login extends JFrame implements ActionListener {

    JTextField tusername;
    JPasswordField tpassword;
    //we will need two buttons back and login
    JButton login,back;
    login()
    {
        setLayout(null);
        //JLable is used to make text get visible on the frame
        JLabel  username = new JLabel("Username");
        username.setBounds(40,20,100,30);
        add(username);
        tusername=new JTextField();
        tusername.setBounds(150,20,150,30);
        add(tusername);

        JLabel  Password = new JLabel("Password");
        Password.setBounds(40,70,100,30);
        add(Password);
        tpassword=new JPasswordField();
        tpassword.setBounds(150,70,150,30);
        add(tpassword);
        //adding login button
        login=new JButton("Login");
        login.setBounds(150,140,150,30);
        login.setBackground(Color.black);//the defauld color of the button is sky blue or mettallic
        login.setForeground(Color.white);//the color of the text
        add(login);
        login.addActionListener(this);
        //adding back button
        back=new JButton("Back");
        back.setBounds(150,180,150,30);
        back.setBackground(Color.black);//the defauld color of the button is sky blue or mettallic
        back.setForeground(Color.white);//the color of the text
        add(back);
        back.addActionListener(this);
        //adding icons
        ImageIcon i11=new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i22=i11.getImage().getScaledInstance(600,400,Image.SCALE_DEFAULT);
        ImageIcon i33=new ImageIcon(i22);
        JLabel imgg=new JLabel(i33);
        imgg.setBounds(350,10,600,400);
        add(imgg);

        //adding background image
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image i2=i1.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel img=new JLabel(i3);
        img.setBounds(0,0,600,300);
        add(img);
        setSize(600,300);
        setLocation(450,200);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==login){
            //check if the id and password is correctly entered or not
            try{
                String username=tusername.getText();//extracts username and password
                String password=tpassword.getText();
                conn conn=new conn();//object of the connection class
                //checks if username and password exists in the database
                String query="select * from login where username='"+username+"' and password='"+password+"'";
                ResultSet resultSet=conn.statement.executeQuery(query);//if data is correct it get stores in the resultset
                if(resultSet.next())
                { setVisible(false);
                    new Main_class();}

                else
                    JOptionPane.showMessageDialog(this,"Incorrect username or password");
                //if the id password is wrong
            }
            catch(Exception ex){
                ex.printStackTrace();
            }

        }
        else//back button
        //the project closes when back is clicked
        System.exit(90);
    }
    public static void main(String[] args) {
        new login();

    }
}
