import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class Calculator extends JFrame implements ActionListener {

    JTextField display;

    public Calculator() {
        setTitle("MyCalculator");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 32));
        display.setBackground(Color.BLACK);
        display.setForeground(Color.YELLOW);
        display.setPreferredSize(new Dimension(0, 80));
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));

        JButton[] numBtns = new JButton[10];
        for (int i = 0; i < numBtns.length; i++) {
            numBtns[i] = createButton(String.valueOf(i), new Color(50, 50, 50));
        }

        JButton plusBtn  = createButton("+", new Color(255, 149, 0));
        JButton minusBtn = createButton("-", new Color(255, 149, 0));
        JButton multBtn  = createButton("*", new Color(255, 149, 0));
        JButton divBtn   = createButton("/", new Color(255, 149, 0));
        JButton equalBtn = createButton("=", new Color(0, 122, 255));
        JButton clearBtn = createButton("C", Color.RED);

        buttonPanel.add(numBtns[7]); buttonPanel.add(numBtns[8]); buttonPanel.add(numBtns[9]); buttonPanel.add(divBtn);
        buttonPanel.add(numBtns[4]); buttonPanel.add(numBtns[5]); buttonPanel.add(numBtns[6]); buttonPanel.add(multBtn);
        buttonPanel.add(numBtns[1]); buttonPanel.add(numBtns[2]); buttonPanel.add(numBtns[3]); buttonPanel.add(minusBtn);
        buttonPanel.add(clearBtn);   buttonPanel.add(numBtns[0]); buttonPanel.add(equalBtn);   buttonPanel.add(plusBtn);

        add(buttonPanel, BorderLayout.CENTER);
    }


    private JButton createButton(String text, Color background) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(background);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.addActionListener(this);
        return btn;
    }


    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.equals("C")) {
            display.setText("");
        } else if (cmd.equals("=")) {
            try {
                int result = eval(display.getText());
                display.setText(String.valueOf(result));
            } catch (Exception ex) {
                display.setText("Error");
            }
        } else {
            display.setText(display.getText() + cmd);
        }
    }

    private void eval(String str){

    }



    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.setVisible(true);
    }
}