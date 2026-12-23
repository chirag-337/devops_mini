import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::open);
    }
    static void open() {
        Desk d = new Desk();
        JFrame frame = new JFrame(Desk.TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JComboBox<String> train = new JComboBox<>(new String[]{"101","102"});
        JTextField input = new JTextField(15);
        JTextArea output = new JTextArea("Choose a service and an action.",10,54);
        output.setEditable(false);
        JPanel fields = new JPanel();
        fields.add(new JLabel("Train"));
        fields.add(train);
        fields.add(new JLabel("Name or ticket number"));
        fields.add(input);
        JPanel buttons = new JPanel(new GridLayout(0,3,6,6));
        // Only load modules present in this release.
        for (String label : new String[]{"Trains","Seats","Booking","Passengers","Cancel","Validation"}) {
            try {
                Action action = (Action) Class.forName(label).getDeclaredConstructor().newInstance();
                JButton button = new JButton(label);
                button.addActionListener(e -> output.setText(action.run(d,
                    (String) train.getSelectedItem(), input.getText().strip())));
                buttons.add(button);
            } catch (ClassNotFoundException missing) {
                continue;
            } catch (ReflectiveOperationException error) {
                throw new IllegalStateException(error);
            }
        }
        frame.add(fields, BorderLayout.NORTH);
        frame.add(new JScrollPane(output), BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
