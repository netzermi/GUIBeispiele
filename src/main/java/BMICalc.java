import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BMICalc extends JFrame{
    private JTextField textField1;
    private JTextField textField2;
    private JButton berechneBMIButton;
    private JPanel jPanel;

    public BMICalc(){
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(jPanel);
        setSize(400, 200);
        setVisible(true);
        berechneBMIButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String gewicht = textField1.getText();
                double geweichtZahl = Double.parseDouble(gewicht);
                System.out.println("Hallo Welt");
            }
        });
    }

    public static void main(String[] args) {
        BMICalc bmiCalc = new BMICalc();

    }

}
