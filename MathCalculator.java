package com.mycompany.mathcalculator;


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class CalculatorApp implements ActionListener{
    
    //Data members for GUI
    JFrame frame;
    JTextField display;
    JButton[] numberButtons = new JButton[10];
    JButton[] functionButtons = new JButton[12];
    JButton addButton, subButton, mulButton, divButton;
    JButton decButton, equButton, delButton, clrButton;
    JButton expoButton, sqrtButton, facButton, modButton;
    JPanel basicPanel, advancedPanel;
    Font myFont = new Font("Comic Sans", Font.BOLD,30);
    
    //Data members for calculations
    double num1 = 0, num2 = 0, result = 0;
    char operator; //holds the operator
    
    //Constructor
    CalculatorApp() {
        //set the window settings
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(415,550);
        frame.setLayout(null);
        
        //add the display textfield to the frame
        display = new JTextField();
        display.setBounds(50,25,300,50);
        display.setFont(myFont);
        display.setEditable(false); //user can not change display
        display.setBackground(Color.LIGHT_GRAY);
        display.setCaretColor(display.getBackground()); //hides the caret
        
        //method call to add buttons to the frame
        addButtons();
        
        //set delButton and clrButton bounds
        delButton.setBounds(50,430,145,50);
        clrButton.setBounds(205,430,145,50);
        
        //create the basicPanel to hold all of the buttons
        basicPanel = new JPanel();
        basicPanel.setBounds(50,100,300,300);
        basicPanel.setLayout(new GridLayout(5,4,10,10));
        
        //create the advancedPanel to hold all of the advanced function buttons
        advancedPanel = new JPanel();
        advancedPanel.setBounds(50,352,300,65);
        
        //add buttons to the advancedPanel
        advancedPanel.add(expoButton);
        advancedPanel.add(sqrtButton);
        advancedPanel.add(facButton);
        advancedPanel.add(modButton);
        
        
        //add buttons to the basicPanel 
        basicPanel.add(numberButtons[7]);
        basicPanel.add(numberButtons[8]);
        basicPanel.add(numberButtons[9]);
        basicPanel.add(divButton);

        basicPanel.add(numberButtons[4]);
        basicPanel.add(numberButtons[5]);
        basicPanel.add(numberButtons[6]);
        basicPanel.add(mulButton);

        basicPanel.add(numberButtons[1]);
        basicPanel.add(numberButtons[2]);
        basicPanel.add(numberButtons[3]);
        basicPanel.add(subButton);

        basicPanel.add(decButton);
        basicPanel.add(numberButtons[0]);
        basicPanel.add(equButton);
        basicPanel.add(addButton);
        
        frame.add(advancedPanel);
        frame.add(basicPanel);
        frame.add(clrButton);
        frame.add(delButton);
        frame.add(display);
        
        //sets the frame to be visible to the user
        frame.setVisible(true);
    }


    //Method to allow actions to be performed when the user presses each button
    @Override
    public void actionPerformed(ActionEvent e) {
        //when the user presses any number button, the button gets added to 
        //  display
        for(int i = 0; i < 10; i++) {
            if(e.getSource() == numberButtons[i]) {
                display.setText(display.getText().concat(String.valueOf(i)));
            }
        }
        //when the user presses the decButton, a . gets added to display to
        //  create a decimal
        if(e.getSource() == decButton) {
            //only display one .
            if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        return;
        }
        //error handling when the user enters an operator before a number
        if (e.getSource() == addButton || e.getSource() == subButton ||
            e.getSource() == mulButton || e.getSource() == divButton ||
            e.getSource() == expoButton || e.getSource() == modButton) {

            String displayText = display.getText();
            if (displayText.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Enter a number first!");
                return;
            }
        }
        //when the user presses the addButton, a + gets added to display to  
        //  create an addition equation
        if(e.getSource() == addButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '+';
            display.setText("");
        }
        //when the user presses the addButton, a + gets added to display to  
        //  create an addition equation
        if(e.getSource() == subButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '-';
            display.setText("");
        }
        if(e.getSource() == mulButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '*';
            display.setText("");
        }
        if(e.getSource() == divButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '/';
            display.setText("");
        }
        if(e.getSource() == expoButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '^';
            display.setText("");
        }
        if(e.getSource() == sqrtButton) {
            String text = display.getText();
            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Enter a number first!");
                return; 
    }
    double value = Double.parseDouble(text);
    result = Math.sqrt(value);
    display.setText(String.valueOf(result));
        }
        if(e.getSource() == facButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '!';
            display.setText(display.getText().concat("!"));
        }
        if(e.getSource() == modButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '%';
            display.setText("");
        }
        if(e.getSource() == equButton) {
            switch(operator) {
                case '+':
                    num2 = Double.parseDouble(display.getText());
                    result = num1 + num2;
                    break;
                case '-':
                    num2 = Double.parseDouble(display.getText());
                    result = num1 - num2;
                    break;
                case '*':
                    num2 = Double.parseDouble(display.getText());
                    result = num1 * num2;
                    break;
                case '/':
                    num2 = Double.parseDouble(display.getText());
                    //error handling when user trys to divide by zero
                    if(operator == '/' && num2 == 0){
                        JOptionPane.showMessageDialog(frame,"Cannot divide by "
                                + "zero!");
                        return;
                    }
                    result = num1 / num2;
                    break;
                case '^':
                    num2 = Double.parseDouble(display.getText());
                    result = Math.pow(num1,num2);
                    break;
                case '!':
                    String val = display.getText().replace("!", ""); // remove !
                    int n = Integer.parseInt(val);
                    //error handling if user enters a negative number
                    if (n < 0) {
                        JOptionPane.showMessageDialog(frame, "Factorial not "
                                + "defined for negative numbers!");
                        return;
                    }
                    int fact = 1;
                    for (int i = 1; i <= n; i++)
                        fact *= i;
                    result = fact;
                    break;
                case '%':
                    num2 = Double.parseDouble(display.getText());
                    result = num1 % num2;
                    break;
            } // closes switch
            display.setText(String.valueOf(result));
            num1 = result;
        }//close if(e.getSource() == equButton)
        
        //if user presses the clrButton display becomes empty
        if(e.getSource() == clrButton)
            display.setText("");
        //if user presses the delButton one number/operator will be deleted at 
        //  a time
        if(e.getSource() == delButton) {
            String string = display.getText();
            display.setText("");
            //loop through the text in display
            for(int i = 0; i < string.length()-1; i++) 
                display.setText(display.getText()+string.charAt(i));
        }
    }

    private void addButtons() {
        //initalize functions buttons
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        expoButton = new JButton("^");
        sqrtButton = new JButton("\u221A");//unicode for square root
        modButton = new JButton("%");
        facButton = new JButton("!");
        delButton = new JButton("Delete");
        clrButton = new JButton("Clear");
        equButton = new JButton("=");
        
        //add each function button to functionButtons
        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;
        functionButtons[4] = decButton;
        functionButtons[5] = expoButton;
        functionButtons[6] = sqrtButton;
        functionButtons[7] = modButton;
        functionButtons[8] = facButton;
        functionButtons[9] = equButton;
        functionButtons[10] = delButton;
        functionButtons[11] = clrButton;
        
        //loop through functionButtons 
        for(int i = 0; i < functionButtons.length; i++) {
            //add an actionListener
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(myFont);
            functionButtons[i].setFocusable(false);
        }//end loop through functionButtons
        
        //loop through numberButtons
        for(int i = 0; i < numberButtons.length; i++) {
            //initalize each button
            numberButtons[i] = new JButton(String.valueOf(i));
            //add an actionListener
            numberButtons[i].addActionListener(this);
            //set the font
            numberButtons[i].setFont(myFont);
            numberButtons[i].setFocusable(false);
        }//end loop through numberButtons
        
        
    }//end addButtons()
    
    
    
}//end CalculatorApp() class

public class MathCalculator {

    public static void main(String[] args) {
        //creates an instance of CalculatorApp() class
        new CalculatorApp();
    }
}
