/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author root
 */

public class Que_2 {

    public static void main(String[] args) {
        /* Set the Nimbus look and feel for a modern look */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Que_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the Address Book UI */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // This line opens your GUI
                new Que2_UI().setVisible(true);
            }
        });
    }
}