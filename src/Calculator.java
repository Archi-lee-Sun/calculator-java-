import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;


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



    private int eval(String str) {
        char[] tokens = str.toCharArray();

        Stack<Integer> values = new Stack<>();
        Stack<Character> ops = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {
            // Skip whitespace if any
            if (tokens[i] == ' ') continue;

            // If current token is a number, parse it (handles multi-digit numbers)
            if (tokens[i] >= '0' && tokens[i] <= '9') {
                StringBuilder sb = new StringBuilder();
                while (i < tokens.length && tokens[i] >= '0' && tokens[i] <= '9') {
                    sb.append(tokens[i++]);
                }
                values.push(Integer.parseInt(sb.toString()));
                i--; // adjust index
            }
            // If current token is an operator
            else if (tokens[i] == '+' || tokens[i] == '-' || tokens[i] == '*' || tokens[i] == '/') {
                // While top of 'ops' has same or higher precedence, apply it to values
                while (!ops.empty() && hasPrecedence(tokens[i], ops.peek())) {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                ops.push(tokens[i]);
            }
        }

        // Apply remaining ops to remaining values
        while (!ops.empty()) {
            values.push(applyOp(ops.pop(), values.pop(), values.pop()));
        }

        return values.pop();
    }

    // Helper: Returns true if 'op2' has higher or same precedence than 'op1'
    private boolean hasPrecedence(char op1, char op2) {
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) return false;
        return true;
    }

    // Helper: Performs the math
    private int applyOp(char op, int b, int a) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0) throw new UnsupportedOperationException("Cannot divide by zero");
                return a / b;
        }
        return 0;
    }



    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.setVisible(true);
    }
}