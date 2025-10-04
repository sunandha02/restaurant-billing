import gui.BillingSystem;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new BillingSystem().setVisible(true);
        });
    }
}

