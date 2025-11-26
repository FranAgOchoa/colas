/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pilasfrancisco;
import java.util.LinkedList; 
import java.util.Queue;
import javax.swing.JLabel; 
import javax.swing.JOptionPane;

public class PilasInteractivo extends javax.swing.JFrame {

    private final Queue<String> cola; 
    private final int LIMITE = 4;
    String valor; 
    

    private void actualizarCola() {
        
        JLabel[] slots = {E1, E2, E3, E4}; 

        for (JLabel slot : slots) {
            slot.setVisible(false);
            slot.setText("");
        }

        int i = 0;
        for (String elemento : cola) {
            if (i < LIMITE) {
                JLabel currentSlot = slots[LIMITE - 1 - i]; 
                
                currentSlot.setText(elemento);
                currentSlot.setVisible(true);
            }
            i++;
        } 
}
    
    public PilasInteractivo() {
        initComponents();
        cola = new LinkedList<>(); 
        
        E4.setVisible(false);
        E3.setVisible(false);
        E2.setVisible(false);
        E1.setVisible(false);
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelFondo = new javax.swing.JPanel();
        LblPilas = new javax.swing.JLabel();
        E4 = new javax.swing.JLabel();
        E2 = new javax.swing.JLabel();
        E3 = new javax.swing.JLabel();
        E1 = new javax.swing.JLabel();
        BotonEliminar = new javax.swing.JButton();
        BotonAñadir = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PanelFondo.setBackground(new java.awt.Color(204, 204, 204));

        LblPilas.setFont(new java.awt.Font("Stylus BT", 2, 18)); // NOI18N
        LblPilas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblPilas.setText("Colas");

        E4.setBackground(new java.awt.Color(153, 153, 255));
        E4.setForeground(new java.awt.Color(255, 0, 153));
        E4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        E4.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        E2.setBackground(new java.awt.Color(255, 51, 51));
        E2.setForeground(new java.awt.Color(204, 0, 204));
        E2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        E2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        E3.setBackground(new java.awt.Color(255, 153, 255));
        E3.setForeground(new java.awt.Color(153, 204, 255));
        E3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        E3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        E1.setBackground(new java.awt.Color(0, 153, 51));
        E1.setForeground(new java.awt.Color(0, 102, 102));
        E1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        E1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        BotonEliminar.setFont(new java.awt.Font("Segoe UI Historic", 2, 12)); // NOI18N
        BotonEliminar.setIcon(new javax.swing.ImageIcon("C:\\Users\\franc\\Desktop\\resta.png")); // NOI18N
        BotonEliminar.setText("Eliminar Elemento");
        BotonEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonEliminarActionPerformed(evt);
            }
        });

        BotonAñadir.setFont(new java.awt.Font("Segoe UI Historic", 2, 12)); // NOI18N
        BotonAñadir.setIcon(new javax.swing.ImageIcon("C:\\Users\\franc\\Desktop\\suna.png")); // NOI18N
        BotonAñadir.setText("Añadir Elemento");
        BotonAñadir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonAñadirActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pilasfrancisco/stacj.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jLabel1.setPreferredSize(new java.awt.Dimension(50, 50));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pilasfrancisco/stacj.png"))); // NOI18N
        jLabel2.setText("jLabel1");
        jLabel2.setPreferredSize(new java.awt.Dimension(50, 50));

        javax.swing.GroupLayout PanelFondoLayout = new javax.swing.GroupLayout(PanelFondo);
        PanelFondo.setLayout(PanelFondoLayout);
        PanelFondoLayout.setHorizontalGroup(
            PanelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFondoLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LblPilas, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(146, 146, 146)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(80, 80, 80))
            .addGroup(PanelFondoLayout.createSequentialGroup()
                .addGroup(PanelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelFondoLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(E1, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(E2, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(E3, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(E4, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PanelFondoLayout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addComponent(BotonEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(BotonAñadir)))
                .addContainerGap(55, Short.MAX_VALUE))
        );
        PanelFondoLayout.setVerticalGroup(
            PanelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(PanelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblPilas, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addGroup(PanelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonEliminar)
                    .addComponent(BotonAñadir))
                .addGap(46, 46, 46)
                .addGroup(PanelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(E1, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(E3, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(E2, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(E4, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(37, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelFondo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelFondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BotonAñadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonAñadirActionPerformed
       
        if (cola.size() == LIMITE) { 
            JOptionPane.showMessageDialog(this,
                                          "Cola llena, OVERFLOW", "Alcanzó el límite de elementos",JOptionPane.ERROR_MESSAGE);
        } else {
            valor = JOptionPane.showInputDialog(this, "Introduce un elemento para la cola");
            if (valor == null || valor.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,"No has introducido ningún valor","No se actualizará la cola", JOptionPane.INFORMATION_MESSAGE);
            } else {
                cola.offer(valor); 
                actualizarCola(); 
            }        
        }
    
    }//GEN-LAST:event_BotonAñadirActionPerformed

    private void BotonEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonEliminarActionPerformed

        if (cola.isEmpty()) { 
            JOptionPane.showMessageDialog(this,
                                          "Cola vacía, UNDERFLOW",
                                          "No hay elementos para eliminar en la cola",
                                          JOptionPane.ERROR_MESSAGE);
        } else {
            String valorEliminado = cola.poll(); 
            
            actualizarCola(); 
            
            JOptionPane.showMessageDialog(this,
                                          "Elemento eliminado (FIFO): " + valorEliminado,
                                          "Operación exitosa",
                                          JOptionPane.INFORMATION_MESSAGE);
        }
    
    }//GEN-LAST:event_BotonEliminarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
            java.util.logging.Logger.getLogger(PilasInteractivo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PilasInteractivo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PilasInteractivo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PilasInteractivo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PilasInteractivo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonAñadir;
    private javax.swing.JButton BotonEliminar;
    private javax.swing.JLabel E1;
    private javax.swing.JLabel E2;
    private javax.swing.JLabel E3;
    private javax.swing.JLabel E4;
    private javax.swing.JLabel LblPilas;
    private javax.swing.JPanel PanelFondo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
