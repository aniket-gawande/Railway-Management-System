import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class AddTrain {

    public AddTrain(JFrame oldFrame, Database database) {


        JFrame frame = new JFrame("Add Train");
        frame.setSize(750, 350);
        frame.getContentPane().setLayout(new BorderLayout());
        frame.setLocationRelativeTo(oldFrame);
        frame.getContentPane().setBackground(Color.decode("#EBFFD8"));
        
        JPanel panel = new JPanel(new GridLayout(4, 2, 20, 20));
        panel.setBackground(null);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        panel.add(JLabel("ID :"));

        JTextField id = JTextField(String.valueOf(TrainsDatabase.getNextID(database)));
        panel.add(id);
        
        panel.add(JLabel("Capacity :"));

        JTextField capacity = JTextField();
        panel.add(capacity);

        

        panel.add(JLabel("Description : "));
        JTextField description = JTextField();
        panel.add(description);

        
        JButton cancel = JButton("Cancel");
        panel.add(cancel);

        JButton submit = JButton("Submit");
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Train t = new Train();
                t.setId(Integer.parseInt(id.getText()));
                t.setCapacity(Integer.parseInt(capacity.getText()));
                t.setDescription(description.getText());
                try{
                    TrainsDatabase.AddTrain(t,database);
                    JOptionPane.showConfirmDialog(frame, "Train added successfully!");
                    frame.dispose();
                } catch (SQLException el) {
                    JOptionPane.showConfirmDialog(frame, "Operation Failed!");
                   
                }
            }
        });
        panel.add(submit);

        frame.getContentPane().add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    privata JLabel JLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.decode("#012030"));
        label.setFont(new Font(null, Font.BOLD, 20));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        return label;
    }
    

    private JTextField JTextField(String text) {
        JTextField textField = new JTextField();
        textField.setForeground(Color.decode("#012030"));
        textField.setFont(new Font(null, Font.BOLD, 20));
        textField.setHorizontalAlignment(SwingConstants.CENTER);
        return textField;
    }

    private JButton JButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(Color.decode("#45C400"));
        btn.setForeground(Color.white);
        btn.setFont(new Font(null, Font.BOLD, 22));
        return btn;
    }
    
}
