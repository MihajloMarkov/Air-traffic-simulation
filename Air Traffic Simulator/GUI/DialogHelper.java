package GUI;

import java.awt.*;

public class DialogHelper {
	
    public static void showError(Frame parent, String message) {
        Dialog dialog = new Dialog(parent, "Error", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.add(new Label(message), BorderLayout.CENTER);
        Button okButton = new Button("OK");
        okButton.addActionListener(e -> dialog.dispose());
        dialog.add(okButton, BorderLayout.SOUTH);
        dialog.setSize(500, 100);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }
    
    public static void showInfo(Frame parent, String message) {
        Dialog dialog = new Dialog(parent, "Information", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.add(new Label(message), BorderLayout.CENTER);
        Button okButton = new Button("OK");
        okButton.addActionListener(e -> dialog.dispose());
        dialog.add(okButton, BorderLayout.SOUTH);
        dialog.setSize(500, 100);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }
}