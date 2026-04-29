package main;

import gui.LoginForm;
import gui.SplashScreen;

public class main {

    public static void main(String[] args) throws Exception {
        java.awt.EventQueue.invokeLater(() -> {
            new SplashScreen().setVisible(true);
        });
    }
}
