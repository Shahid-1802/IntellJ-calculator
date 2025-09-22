import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class calculator  {
    JLabel label;
    JPanel displaypanel,buttonpanel;
    JButton button=new JButton();

    Color lightgray=new Color(212,212,210);
    Color darkgray=new Color(80,80,80);
    Color customblack=new Color(28,28,28);
    Color customorange=new Color(255,149,0);

    JFrame frame=new JFrame("Calculator");

    String[] buttonValues = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    String A="0";
    String operator=null;
    String B=null;

    calculator(){

        frame.setVisible(true);
        frame.setLayout(new BorderLayout());
        frame.setResizable(false);
        frame.setLocation(700,200);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(360,540);


        label=new JLabel("0");
        label.setBounds(200,100,200,40);
        label.setForeground(Color.WHITE);
        label.setBackground(customblack);
        label.setHorizontalAlignment(JLabel.RIGHT);
        label.setFont(new Font("Arial",Font.PLAIN,80));
        label.setOpaque(true);


        displaypanel=new JPanel();
        displaypanel.setLayout(new BorderLayout());
        displaypanel.add(label);
        frame.add(displaypanel,BorderLayout.NORTH);

        buttonpanel=new JPanel();
        buttonpanel.setLayout(new GridLayout(5,4));
        buttonpanel.setBackground(customblack);
        frame.add(buttonpanel);

        for (int i=0;i<buttonValues.length;i++){

            JButton button=new JButton();
            String buttonval=buttonValues[i];
            button.setFont(new Font("Arial",Font.PLAIN,30));
            button.setText(buttonval);
            button.setFocusable(false);
            button.setBorder(new LineBorder(customblack));

            if (Arrays.asList(topSymbols).contains(buttonval)){
                button.setForeground(customblack);
                button.setBackground(lightgray);

            } else if (Arrays.asList(rightSymbols).contains(buttonval)) {
                button.setBackground(customorange);
                button.setForeground(Color.WHITE);

            }else {
                button.setForeground(Color.WHITE);
                button.setBackground(darkgray);
            }

            buttonpanel.add(button);
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button=(JButton)e.getSource();
                    String buttonval=button.getText();
                    if (Arrays.asList(rightSymbols).contains(buttonval)){

                        if (buttonval=="="){
                            if (A!=null){
                                B=label.getText();
                                double numA=Double.parseDouble(A);
                                double numB=Double.parseDouble(B);

                                if (operator=="+"){
                                    label.setText(removeDecimal(numA+numB));
                                } else if (operator=="-") {
                                    label.setText(removeDecimal(numA-numB));
                                } else if (operator=="×") {
                                    label.setText(removeDecimal(numA*numB));

                                } else if (operator=="÷") {
                                    if (numB !=0) {
                                        label.setText(removeDecimal(numA / numB));
                                    }else {
                                        label.setText("Error");
                                    }

                                }
                                clearAll();


                            }

                        } else if ("+-×÷".contains(buttonval)) {
                            if (operator==null){
                                A =label.getText();
                                label.setText("0");
                                B="0";

                            }
                            operator=buttonval;

                        }

                    } else if (Arrays.asList(topSymbols).contains(buttonval)) {
                        if (buttonval=="AC"){
                            clearAll();
                            label.setText("0");
                            
                        } else if (buttonval=="+/-") {
                            Double numdisplay=Double.parseDouble(label.getText());
                            numdisplay *= -1;
                            label.setText(removeDecimal(numdisplay));
                            
                        } else if (buttonval=="%") {
                            Double numdisplay=Double.parseDouble(label.getText());
                            numdisplay /= 100;
                            label.setText(removeDecimal(numdisplay));
                        }


                    }else if (buttonval.equals("√")) {
                        double value = Double.parseDouble(label.getText());
                        if (value >= 0) {
                            label.setText(removeDecimal(Math.sqrt(value)));
                        } else {
                            label.setText("Error");
                        }
                        operator = null;}
                    else {
                        if (buttonval=="."){
                            if (!label.getText().contains(buttonval)){
                                label.setText(label.getText()+buttonval);
                            }

                        } else if ("0123456789".contains(buttonval)) {
                            if (label.getText()=="0"){
                                label.setText(buttonval);
                            }else {
                                label.setText(label.getText() + buttonval);
                            }
                            
                        }

                    }
                }


            });
        }
    }
    void clearAll(){
        A="0";
        B=null;
        operator=null;
    }

    String removeDecimal(double numdisplay){
        if (numdisplay%1==0){
            return Integer.toString((int) numdisplay);
        }
        return Double.toString(numdisplay);

    }

    public static void main(String[] args) {

        new calculator();

    }
}
