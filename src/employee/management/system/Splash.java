
package employee.management.system;

import javax.swing.*;//for designing the screens
import java.awt.*;

public class Splash extends JFrame {
    Splash()
    {
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/front.gif"));
        Image i2=i1.getImage().getScaledInstance(1170,650, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1170,650);

        add(image);

        setSize(1170,650);
        setLayout(null);//so that we can set layout according to us
        setVisible(true);//visibility of the frame on the screen
        //we want the frame only for 5 sec
        try{
            Thread.sleep(5000);//5000 means 5 secs
            setVisible(false);//frame closes after 5 secs
            //we want the login screen to open now
            new login();

        }catch(Exception e){
            e.printStackTrace();
        }
        setLocation(200,50);//so the frame opens at the centre of the screen

    }
    public static void main(String[] args) {
        new Splash();

    }


}
