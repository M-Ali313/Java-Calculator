package calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class Calculator extends JFrame {
    
    private JTextField tfDisplay;
    private JTextArea taHistory;
    private JCheckBox ch;
    
    private Font f = new Font("ari al", Font.BOLD, 20);
    
    JMenuBar menuBar;
    JMenu fileMenu, editMenu;
    JMenuItem setting, about, exit;
    JScrollPane js;
    
    private JPanel panelDisplay = new JPanel(new GridLayout(2, 1));
    private JPanel panelOperation = new JPanel(new GridLayout(5, 1));
    private JPanel panelNumbtns = new JPanel(new GridLayout(5, 3));
    
    private JButton[] btnNumbers = new JButton[15];
    private String[] numberText = {"C", "x", "P", "7", "8", "9", "4", "5", "6", "1", "2", "3", "0", ".", "+/-"};
    
    private JButton[] btnOperation = new JButton[5];
    private String[] OperationText = {"/", "*", "-", "+", "="};

    
    double firstNumber,secandNumber,result;
    String operation;
    
//    private JButton b1,b2,b3;
    public Calculator() {
        
        setupManuBar();
        setupDisplay();
        setupNumberBtns();        
        setupMainFrame();
        setupOperation();
        
    }    
    
    public void setupOperation() {
        
        for (int i = 0; i < OperationText.length - 1; i++) {
            btnOperation[i] = new JButton(OperationText[i]);
            btnOperation[i].setBackground(Color.decode("#f0f0f0"));
            btnOperation[i].setFont(new Font("arial", Font.PLAIN, 25));
            btnOperation[i].setForeground(Color.gray);
            btnOperation[i].setBorder(BorderFactory.createLineBorder(Color.decode("#e6e6e6")));
            panelOperation.add(btnOperation[i]);
            
            int index=i;
            btnOperation[i].addActionListener(new ActionListener() {
                 public void actionPerformed(ActionEvent e) {
                     operation="";
                     operation=btnOperation[index].getText();
                     firstNumber= Double.parseDouble(tfDisplay.getText());
                     
                     taHistory.append(firstNumber+ " "+ operation);
                 }
            });
        }
        
        JButton equalBtn = btnNumbers[btnOperation.length - 1];
        equalBtn = new JButton("=");
        equalBtn.setBackground(Color.decode("#1c577c"));
        equalBtn.setForeground(Color.white);
        equalBtn.setFont(new Font("arial", Font.PLAIN, 25));
        panelOperation.add(equalBtn);
        
        equalBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                secandNumber=Double.parseDouble(tfDisplay.getText());
                
                
                        
                switch(operation){
                    case "+":
                        result=firstNumber+secandNumber;
                    break;
                    case "-":
                        result=firstNumber-secandNumber;
                    break;
                    case "/":
                        result=firstNumber/secandNumber;
                    break; 
                     case "*":
                        result=firstNumber*secandNumber;
                    break;    
             }
                tfDisplay.setText(String.valueOf(result));
                taHistory.append(secandNumber+ " " + result+"\n");
             }
        });
    }
    
    public void setupNumberBtns() {
        
        for (int i = 0; i <btnNumbers.length; i++) {
            btnNumbers[i] = new JButton(numberText[i]);
            btnNumbers[i].setBackground(Color.white);
            btnNumbers[i].setBorder(BorderFactory.createLineBorder(Color.decode("#e6e6e6")));
            btnNumbers[i].setFont(f);
            panelNumbtns.add(btnNumbers[i]);
        }
        
        for (int i = 0; i <= 2; i++) {
            btnNumbers[i].setBackground(Color.decode("#f0f0f0"));
            btnNumbers[i].setFont(new Font("arial", Font.PLAIN, 25));
            btnNumbers[i].setForeground(Color.gray);
        }
        
        for (int i = 3; i < btnNumbers.length - 1; i++) {
            
            int index = i;
            btnNumbers[i].addActionListener(new ActionListener() {
                
                public void actionPerformed(ActionEvent e) {
                    double d=Double.parseDouble(tfDisplay.getText());
                    
                    if(d==0||d ==firstNumber||d==result){
                        tfDisplay.setText("");
                    }
                    tfDisplay.setText(tfDisplay.getText() + btnNumbers[index].getText());
                    
                }
            });
        }
        
        btnNumbers[0].addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                 if(!tfDisplay.equals("0")){
                   tfDisplay.setText("0");
                   taHistory.setText("");
                 }
             }
        });
        
        btnNumbers[1].addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String s=tfDisplay.getText();
                if(s.length()==1){
                    tfDisplay.setText("0");
                }
                else{
                    s=s.substring(0,s.length()-1);
                    tfDisplay.setText(s);
                }
             }
        });

        btnNumbers[2].addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double d=Double.parseDouble(tfDisplay.getText());
                tfDisplay.setText(Math.pow(d, 2)+"");
             }
        });
        
        btnNumbers[btnNumbers.length-1].addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double d=Double.parseDouble(tfDisplay.getText());
                d*=-1;
                tfDisplay.setText(d+"");
             }
        });
        
//      b1=new JButton("1");  
//      b2=new JButton("2");
//      b3=new JButton("3");
//      
//      panelNumbtns.add(b1);
//      panelNumbtns.add(b2);
//      panelNumbtns.add(b3);
//
//        b1.addActionListener(new ActionListener() {
//           public void actionPerformed(ActionEvent e) {
//            String s=tfDisplay.getText();
//            tfDisplay.setText(s+b1.getText());   
//           }
//      });
//      
//        b2.addActionListener(new ActionListener() {
//           public void actionPerformed(ActionEvent e) {
//            String s=tfDisplay.getText();
//            tfDisplay.setText(s+b2.getText());   
//           }
//      });
//        b3.addActionListener(new ActionListener() {
//           public void actionPerformed(ActionEvent e) {
//            String s=tfDisplay.getText();
//            tfDisplay.setText(s+b3.getText());   
//           }
//      });
//      
    }
    
    private void setupManuBar() {
        
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        
        fileMenu = new JMenu("File");
        editMenu = new JMenu("Edit");
        
        ch = new JCheckBox("Show History");
        
        setting = new JMenu("Setting");
        about = new JMenu("About");
        exit = new JMenu("Exit");
        
        editMenu.add(ch);
        fileMenu.add(about);
        fileMenu.add(exit);
        
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        
        menuBar.setBackground(Color.decode("#e6e6e6"));
        menuBar.setBorder(BorderFactory.createLineBorder(Color.decode("#e6e6e6")));
        
        taHistory = new JTextArea(3, 3);
        js = new JScrollPane(taHistory);
        panelDisplay.add(js);
        taHistory.setEditable(false);
        taHistory.setBackground(Color.decode("#e6e6e6"));
        taHistory.setBorder(BorderFactory.createLineBorder(Color.decode("#e6e6e6")));
        js.setBorder(BorderFactory.createLineBorder(Color.decode("#e6e6e6")));
        panelDisplay.setBackground(Color.decode("#e6e6e6"));
        js.setVisible(false);
        
        ch.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (ch.isSelected()) {
                    js.setVisible(true);
                } else {
                    js.setVisible(false);
                }
            }
        });
        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        about.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AboutFrame();
            }
        });
        
    }
    
    private void setupDisplay() {
        
        tfDisplay = new JTextField("0", 9);
        tfDisplay.setHorizontalAlignment(JTextField.RIGHT);
        tfDisplay.setBackground(Color.decode("#e6e6e6"));
        tfDisplay.setBorder(BorderFactory.createLineBorder(Color.decode("#e6e6e6")));
        tfDisplay.setEditable(false);
        tfDisplay.setFont(new Font("arial", Font.BOLD, 30));
        
        panelDisplay.add(tfDisplay);
        
    }
    
    private void setupMainFrame() {
        
        setLayout(new BorderLayout());
        setTitle("Calcultar");
        add(panelNumbtns, BorderLayout.CENTER);
        add(panelDisplay, BorderLayout.NORTH);
        add(panelOperation, BorderLayout.EAST);
        
        setSize(340, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        setLocationRelativeTo(null);
        
        setVisible(true);
        setResizable(false);
        
    }
    
    class AboutFrame extends JFrame {

        AboutFrame() {
            ImageIcon imge = new ImageIcon(getClass().getResource("/calculator/photo.jpg"));
            JLabel jl = new JLabel(imge);
            add(jl);
            
            setSize(250, 200);
            setTitle("About");
            setResizable(false);
            setLocationRelativeTo(null);
            setVisible(true);
        }
    }
    
    public static void main(String[] args) {
        
        new Calculator();
    }
    
}
