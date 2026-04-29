package main;

import gui.LoginForm;
import gui.SplashScreen;

public class main {

<<<<<<< HEAD
    public static void main(String[] args) {
        new LoginForm().setVisible(true);
        
=======
    public static void main(String[] args) throws Exception {
        java.awt.EventQueue.invokeLater(() -> {
            new SplashScreen().setVisible(true);
        });
>>>>>>> 7ae0c2548d634cf209249db8af47a1b78e4060d1
    }
}
