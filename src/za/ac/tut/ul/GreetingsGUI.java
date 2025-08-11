/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.ul;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.TextField;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

/**
 *
 * @author 08188
 */
public class GreetingsGUI extends JFrame {

private JPanel namePNL;   
private JPanel surnamePNL;
private JPanel GreetingsTextPNL;
private JPanel DiButtonsPNL;
private JPanel NameAndSurnamePNL;
private JPanel headingPNL;
private JPanel MainPNL;



private JLabel nameLBL;
private JLabel surnameLBL;
private JLabel headingLBL;
private JLabel GreetingsLBL;
private JLabel GreetLBL;
private JLabel ClearLBL;
private JLabel ExitLBL;
private JLabel MainLBL;

private TextField nameTXT;

private TextField surnameTXT;


private JButton JGreet;
private JButton JClear;
private JButton JExit;

private JTextArea GreetArea;




    public GreetingsGUI() {
        
        setLayout(new BorderLayout());
        setTitle("Greetings UI");
        setSize(500, 500);
        setBackground(Color.yellow);
                
        
        
     namePNL = new JPanel(new FlowLayout());
     surnamePNL = new JPanel(new FlowLayout());
     
   NameAndSurnamePNL = new JPanel( new GridLayout(2,1));
   GreetingsTextPNL = new JPanel (new BorderLayout());
   
   headingPNL = new JPanel(new FlowLayout(FlowLayout.CENTER));
   headingPNL.setBorder(new BevelBorder(BevelBorder.RAISED));
   
    DiButtonsPNL = new JPanel(new FlowLayout());
    MainPNL = new JPanel(new BorderLayout());
    
    
   headingLBL = new JLabel("Greetings  App");
   nameLBL = new JLabel("Name:");
   surnameLBL = new JLabel("Surname:");
   
   
   nameTXT = new TextField(20);
   surnameTXT = new TextField(20);
   
   
   GreetArea = new JTextArea(25,40);
   GreetArea.setEditable(false);
   GreetArea.setText("Hello [name] [surname]");
   
   
   JGreet = new JButton("Greet");
   JClear = new JButton("Clear");
   JExit = new JButton("Exit");
   
   namePNL.add(nameLBL);
   namePNL.add(nameTXT);
   
   surnamePNL.add(surnameLBL);
   surnamePNL.add(surnameTXT);
   
   NameAndSurnamePNL.add(namePNL);
   NameAndSurnamePNL.add(surnamePNL);
   
   
  GreetingsTextPNL.add(GreetArea);
  GreetingsTextPNL.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1)));
  
  
  DiButtonsPNL.add(JGreet);
  DiButtonsPNL.add(JClear);
  DiButtonsPNL.add(JExit);
  
  headingPNL.add(headingLBL);
  
  MainPNL.add(NameAndSurnamePNL,BorderLayout.NORTH);
  MainPNL.add(GreetingsTextPNL,BorderLayout.CENTER);
  MainPNL.add(DiButtonsPNL,BorderLayout.SOUTH);
  
  add(headingPNL,BorderLayout.NORTH);
  add(MainPNL,BorderLayout.CENTER);
  
        setVisible(true);
  
  
  
   
  
   
   
   
   
   
   
   
        
        
        
      
    }
    
    
    
}
