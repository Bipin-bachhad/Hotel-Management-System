
package hotel.manegment.system;

import javax.swing.*;
import java.sql.*;
import Project.Select;


public class Login_Page extends javax.swing.JFrame {

    public Login_Page() {
        initComponents();
      
    }
   
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        NameF = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        okButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();
        PasswordF = new javax.swing.JPasswordField();
        jLabel6 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        show = new javax.swing.JLabel();
        hide = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 0, 51));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setForeground(new java.awt.Color(0, 204, 51));
        setLocation(new java.awt.Point(0, 0));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(1350, 760));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Book Antiqua", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("User Name");
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 230, 128, 40));

        NameF.setBackground(new java.awt.Color(153, 235, 158));
        NameF.setFont(new java.awt.Font("Book Antiqua", 1, 18)); // NOI18N
        NameF.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        NameF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NameFActionPerformed(evt);
            }
        });
        jPanel4.add(NameF, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 230, 210, 38));

        jLabel3.setFont(new java.awt.Font("Book Antiqua", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Password ");
        jPanel4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 310, 130, 33));

        okButton.setBackground(new java.awt.Color(0, 153, 0));
        okButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        okButton.setText("LOGIN");
        okButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        okButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                okButtonActionPerformed(evt);
            }
        });
        okButton.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                okButtonKeyPressed(evt);
            }
        });
        jPanel4.add(okButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 400, 120, 50));
        getRootPane().setDefaultButton(okButton);

        cancelButton.setBackground(new java.awt.Color(204, 0, 0));
        cancelButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        cancelButton.setText("Clear ");
        cancelButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cancelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });
        cancelButton.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cancelButtonKeyPressed(evt);
            }
        });
        jPanel4.add(cancelButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 400, 110, 50));

        PasswordF.setBackground(new java.awt.Color(153, 235, 158));
        PasswordF.setFont(new java.awt.Font("Book Antiqua", 1, 18)); // NOI18N
        PasswordF.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        PasswordF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PasswordFActionPerformed(evt);
            }
        });
        jPanel4.add(PasswordF, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 310, 170, 40));

        jLabel6.setBackground(new java.awt.Color(153, 255, 153));
        jLabel6.setFont(new java.awt.Font("Book Antiqua", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 204));
        jLabel6.setText("LOGIN");
        jPanel4.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, 100, 60));

        jPanel3.setBackground(java.awt.Color.lightGray);
        jPanel3.setPreferredSize(new java.awt.Dimension(5, 470));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel4.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 100, -1, 470));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setName(""); // NOI18N
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/photos/hotel-reception.jpg"))); // NOI18N
        jLabel4.setPreferredSize(new java.awt.Dimension(470, 430));
        jLabel4.setVerifyInputWhenFocusTarget(false);
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 520, 410));

        jPanel4.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 100, 520, 410));

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        show.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/eye open (2).jpg"))); // NOI18N
        show.setToolTipText("Show Password");
        show.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        show.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        show.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                showMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                showMousePressed(evt);
            }
        });
        jPanel2.add(show, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 40));

        hide.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/eye close (1).jpg"))); // NOI18N
        hide.setToolTipText("Hide Password");
        hide.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        hide.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        hide.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                hideMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                hideMousePressed(evt);
            }
        });
        jPanel2.add(hide, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 40));

        jPanel4.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 310, 40, 40));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/close.png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1220, 10, 40, 40));

        jLabel5.setFont(new java.awt.Font("Book Antiqua", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(204, 0, 0));
        jLabel5.setText("Don't have account /Sign up");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 490, 330, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, 1344, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void PasswordFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PasswordFActionPerformed
  int check = 0;
        String userName = NameF.getText();
        String password = PasswordF.getText();
        if (userName.equals("") || password.equals("")) {
            JOptionPane.showMessageDialog(null, "Every Field is Required");
        } else if (userName.equals("Bipin Don") && password.equals("Pandu")) {
            check = 1;
            setVisible(false);
            new AdminHomePage().setVisible(true);
        } else {
            ResultSet rs = Select.getData("select *from users where userName='" + userName + "' and password='" + password + "'");
            try {
                if (rs.next()) {
                    check = 1;
                    if (rs.getString(5).equals("false")) {
                 
                        new Home_Page().setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Wait for admin Approvel");

                    }
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }

        }
        if (check == 0) {
            JOptionPane.showMessageDialog(null, "Incorrect User Name OR Password");
        }
                
    }//GEN-LAST:event_PasswordFActionPerformed

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelButtonActionPerformed
        NameF.setText("");
        PasswordF.setText("");
    }//GEN-LAST:event_cancelButtonActionPerformed

    private void okButtonKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_okButtonKeyPressed
//     
    }//GEN-LAST:event_okButtonKeyPressed

    private void okButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_okButtonActionPerformed

        int check = 0;
        String userName = NameF.getText();
        String password = PasswordF.getText();
        if (userName.equals("") || password.equals("")) {
            JOptionPane.showMessageDialog(null, "Every Field is Required");
        } else if (userName.equals("Bipin Don") && password.equals("Pandu")) {
            check = 1;
            setVisible(false);
            new AdminHomePage().setVisible(true);
        } else {
            ResultSet rs = Select.getData("select *from users where userName='" + userName + "' and password='" + password + "'");
            try {
                if (rs.next()) {
                    check = 1;
                    if (rs.getString(5).equals("false")) {
                       
                       Home_Page hm=new Home_Page();
                       hm.userName=NameF.getText();
                       hm.setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Wait for admin Approvel");

                    }
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }

        }
        if (check == 0) {
            JOptionPane.showMessageDialog(null, "Incorrect User Name OR Password");
        }
        

    }//GEN-LAST:event_okButtonActionPerformed

    private void NameFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NameFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NameFActionPerformed

    private void cancelButtonKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cancelButtonKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_cancelButtonKeyPressed

    private void showMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_showMousePressed


    }//GEN-LAST:event_showMousePressed

    private void hideMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hideMousePressed


    }//GEN-LAST:event_hideMousePressed

    private void showMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_showMouseClicked

        if (evt.getSource() == show) {

            if (PasswordF.getEchoChar() == '*') {
                PasswordF.setEchoChar((char) 0);
//                show.setText("Hide");
                show.hide();
            } else {
                PasswordF.setEchoChar('*');
//                show.setText("Show");

            }

        }


    }//GEN-LAST:event_showMouseClicked

    private void hideMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hideMouseClicked
        if (evt.getSource() == hide) {

            if (PasswordF.getEchoChar() == '*') {
                PasswordF.setEchoChar((char) 0);
//                show.setText("Hide");
            } else {
                PasswordF.setEchoChar('*');
//                show.setText("Show");
                show.show();

            }

        }
    }//GEN-LAST:event_hideMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        int a = JOptionPane.showConfirmDialog(null, "Do you really want to Close Application", "Select", JOptionPane.YES_NO_OPTION);
        if (a == 0) {
            System.exit(0);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        // TODO add your handling code here:
        SignUpPage su = new SignUpPage();
        su.setVisible(true);
        dispose();

    }//GEN-LAST:event_jLabel5MouseClicked

    public static void main(String args[]) {

        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Login_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Login_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Login_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login_Page().setVisible(true);

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField NameF;
    private javax.swing.JPasswordField PasswordF;
    private javax.swing.JButton cancelButton;
    private javax.swing.JLabel hide;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JButton okButton;
    private javax.swing.JLabel show;
    // End of variables declaration//GEN-END:variables

   
}
