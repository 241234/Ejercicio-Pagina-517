/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.ejerciciopagina517;
    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
public class VentanaAgregarEmpleado extends javax.swing.JFrame {
    private ListaEmpleados lista;
   
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaAgregarEmpleado.class.getName());

    public VentanaAgregarEmpleado(ListaEmpleados lista) {
        initComponents();
        this.lista = lista;
        setTitle("Agregar Empleado");
        setLocationRelativeTo(null);
        setResizable(false);
        masculino = new JRadioButton("Masculino", true);
        femenino = new JRadioButton("Femenino");
        femenino = new JRadioButton("Femenino");
        grupoGénero.add(masculino);
        grupoGénero.add(femenino);
        SpinnerNumberModel modeloSpinner = new SpinnerNumberModel(); 
        modeloSpinner.setMinimum(1);
        modeloSpinner.setMaximum(31);
        modeloSpinner.setValue(30);
        campoNúmeroDías.setModel(modeloSpinner);
    }

    private VentanaAgregarEmpleado() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void limpiarCampos() {
        campoNombre.setText("");
        campoApellidos.setText("");
        campoSalarioDía.setText("");
        campoNúmeroDías.setValue(0);
        campoOtrosIngresos.setText("");
        campoAportesSalud.setText("");
        campoPensiones.setText("");
    }
    private void añadirEmpleado() {
        TipoCargo tipoC;
        String itemSeleccionado = (String) campoCargo.
        getSelectedItem();
        
        if (itemSeleccionado == "Directivo") {
            tipoC = TipoCargo.DIRECTIVO;
        } else if (itemSeleccionado == "Estratégico") {
            tipoC = TipoCargo.ESTRATÉGICO;
        } else {
            tipoC = TipoCargo.OPERATIVO;
        }
        
        TipoGénero tipoG;
        if (masculino.isSelected()) {
            tipoG = TipoGénero.MASCULINO;
        } else {
            tipoG = TipoGénero.FEMENINO;
        }
        
        try {
            String valor1 = campoNombre.getText();
            String valor2 = campoApellidos.getText();
            
            double valor3 = Double.parseDouble(campoSalarioDía.getText());
            int valor4 = (int) campoNúmeroDías.getValue();
            
            double valor5 = Double.parseDouble(campoOtrosIngresos.getText());
            double valor6 = Double.parseDouble(campoAportesSalud.getText());
            double valor7 = Double.parseDouble(campoPensiones.getText());
            
            Empleado e = new Empleado(valor1, valor2, tipoC, tipoG, valor3, valor4, valor5, valor6, valor7);
            lista.agregarEmpleado(e);
            
            JOptionPane.showMessageDialog(this,"El empleado ha sido agregado","Mensaje", JOptionPane.INFORMATION_MESSAGE,null);
            
            limpiarCampos();
        } catch (Exception e) { 
        JOptionPane.showMessageDialog(null,"Campo nulo o error en formato de numero", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
 
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grupoGénero = new javax.swing.ButtonGroup();
        nombre = new javax.swing.JLabel();
        apellidos = new javax.swing.JLabel();
        cargo = new javax.swing.JLabel();
        genero = new javax.swing.JLabel();
        campoNombre = new javax.swing.JTextField();
        campoApellidos = new javax.swing.JTextField();
        campoCargo = new javax.swing.JComboBox<>();
        masculino = new javax.swing.JRadioButton();
        femenino = new javax.swing.JRadioButton();
        salarioDía = new javax.swing.JLabel();
        númeroDías = new javax.swing.JLabel();
        otrosIngresos = new javax.swing.JLabel();
        aportesSalud = new javax.swing.JLabel();
        pensiones = new javax.swing.JLabel();
        campoSalarioDía = new javax.swing.JTextField();
        campoOtrosIngresos = new javax.swing.JTextField();
        campoAportesSalud = new javax.swing.JTextField();
        campoPensiones = new javax.swing.JTextField();
        campoNúmeroDías = new javax.swing.JSpinner();
        agregar = new javax.swing.JButton();
        limpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Agregar Empleado");
        setResizable(false);

        nombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        nombre.setText("Nombre:");

        apellidos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        apellidos.setText("Apellidos:");

        cargo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cargo.setText("Cargo:");

        genero.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        genero.setText("Género:");

        campoCargo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Directivo", "Estratégico", "Operativo" }));

        grupoGénero.add(masculino);
        masculino.setText("Masculino");

        grupoGénero.add(femenino);
        femenino.setText("Femenino");

        salarioDía.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        salarioDía.setText("Salario por día:");

        númeroDías.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        númeroDías.setText("Días trabajados al mes:");

        otrosIngresos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        otrosIngresos.setText("Otros ingresos:");

        aportesSalud.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        aportesSalud.setText("Pagos por salud:");

        pensiones.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pensiones.setText("Aportes pensiones:");

        agregar.setText("Agregar");
        agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregarActionPerformed(evt);
            }
        });

        limpiar.setText("Borrar");
        limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                limpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(agregar, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(limpiar, javax.swing.GroupLayout.DEFAULT_SIZE, 162, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(apellidos)
                                .addComponent(cargo, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(nombre, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(genero)
                            .addComponent(salarioDía)
                            .addComponent(otrosIngresos)
                            .addComponent(aportesSalud)
                            .addComponent(pensiones)
                            .addComponent(númeroDías))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(femenino)
                                .addComponent(masculino)
                                .addComponent(campoNombre)
                                .addComponent(campoApellidos)
                                .addComponent(campoCargo, 0, 188, Short.MAX_VALUE)
                                .addComponent(campoSalarioDía)
                                .addComponent(campoOtrosIngresos)
                                .addComponent(campoAportesSalud)
                                .addComponent(campoPensiones))
                            .addComponent(campoNúmeroDías, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(47, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(nombre)
                                            .addComponent(campoNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addComponent(apellidos))
                                    .addComponent(campoApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(cargo))
                            .addComponent(campoCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(genero)
                            .addComponent(masculino))
                        .addGap(18, 18, 18)
                        .addComponent(femenino)
                        .addGap(38, 38, 38)
                        .addComponent(campoSalarioDía, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(1, 1, 1))
                    .addComponent(salarioDía))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(campoNúmeroDías, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(númeroDías))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(otrosIngresos)
                        .addGap(18, 18, 18)
                        .addComponent(aportesSalud))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(campoOtrosIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(campoAportesSalud, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pensiones)
                    .addComponent(campoPensiones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(agregar)
                    .addComponent(limpiar))
                .addContainerGap(46, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarActionPerformed
       añadirEmpleado();
    }//GEN-LAST:event_agregarActionPerformed

    private void limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_limpiarActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaAgregarEmpleado().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton agregar;
    private javax.swing.JLabel apellidos;
    private javax.swing.JLabel aportesSalud;
    private javax.swing.JTextField campoApellidos;
    private javax.swing.JTextField campoAportesSalud;
    private javax.swing.JComboBox<String> campoCargo;
    private javax.swing.JTextField campoNombre;
    private javax.swing.JSpinner campoNúmeroDías;
    private javax.swing.JTextField campoOtrosIngresos;
    private javax.swing.JTextField campoPensiones;
    private javax.swing.JTextField campoSalarioDía;
    private javax.swing.JLabel cargo;
    private javax.swing.JRadioButton femenino;
    private javax.swing.JLabel genero;
    private javax.swing.ButtonGroup grupoGénero;
    private javax.swing.JButton limpiar;
    private javax.swing.JRadioButton masculino;
    private javax.swing.JLabel nombre;
    private javax.swing.JLabel númeroDías;
    private javax.swing.JLabel otrosIngresos;
    private javax.swing.JLabel pensiones;
    private javax.swing.JLabel salarioDía;
    // End of variables declaration//GEN-END:variables
}
