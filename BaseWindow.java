package break_through;
import java.awt.Toolkit;
import  java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import static javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE;


public class BaseWindow extends JFrame{
    
    public BaseWindow()
    {
        
        setTitle("Break-Through");
        setSize(500,500);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter()
        {
                    @Override 
                    public void windowClosing(WindowEvent e)
                    {
                        showExitConfirmation();
                    }
                    
         });
    }   
                
        private void showExitConfirmation()
        {
                 int n = JOptionPane.showConfirmDialog(this,"Do you really wanna leave?","Really?",JOptionPane.YES_NO_OPTION);
                 if (n == JOptionPane.YES_OPTION)
                    {
                        doUponExit();
                    }
                }
                
                protected void doUponExit()
                {
                    this.dispose();
                }
                
        
    }
    

