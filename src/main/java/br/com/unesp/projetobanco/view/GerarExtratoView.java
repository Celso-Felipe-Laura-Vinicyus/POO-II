package br.com.unesp.projetobanco.view;

import br.com.unesp.projetobanco.controller.ExtratoController;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * author Vinicyus de S. O. Santos
 */
public class GerarExtratoView extends javax.swing.JFrame {
    
    //private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GerarExtratoView.class.getName());

    private ExtratoController controller;
    
    public GerarExtratoView(ExtratoController controller) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.controller = controller;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroupFiltro = new javax.swing.ButtonGroup();
        jLabel6 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextAreaExtrato = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jComboBoxPesquisarContas = new javax.swing.JComboBox<>();
        jRadioButtonPeriodo = new javax.swing.JRadioButton();
        jRadioButtonUltimasN = new javax.swing.JRadioButton();
        jFormattedTextFieldInicio = new javax.swing.JFormattedTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextFieldN = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jButtonGerarExtrato = new javax.swing.JButton();
        jButtonResetar = new javax.swing.JButton();
        jFormattedTextFieldFim = new javax.swing.JFormattedTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Gerar extrato");

        jTextAreaExtrato.setEditable(false);
        jTextAreaExtrato.setColumns(20);
        jTextAreaExtrato.setRows(5);
        jScrollPane1.setViewportView(jTextAreaExtrato);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Filtros");

        jLabel2.setText("Conta");

        jComboBoxPesquisarContas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxPesquisarContas.addActionListener(this::jComboBoxPesquisarContasActionPerformed);

        buttonGroupFiltro.add(jRadioButtonPeriodo);
        jRadioButtonPeriodo.setText("Período específico");
        jRadioButtonPeriodo.addActionListener(this::jRadioButtonPeriodoActionPerformed);

        buttonGroupFiltro.add(jRadioButtonUltimasN);
        jRadioButtonUltimasN.setText("Últimas N movimentações");
        jRadioButtonUltimasN.addActionListener(this::jRadioButtonUltimasNActionPerformed);

        try {
            jFormattedTextFieldInicio.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/#### ##:##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        jLabel3.setText("N =");

        jLabel4.setText("a");

        jButtonGerarExtrato.setText("OK");
        jButtonGerarExtrato.addActionListener(this::jButtonGerarExtratoActionPerformed);

        jButtonResetar.setText("Reset");
        jButtonResetar.addActionListener(this::jButtonResetarActionPerformed);

        try {
            jFormattedTextFieldFim.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/#### ##:##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addGroup(layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel1))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButtonResetar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButtonGerarExtrato, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jComboBoxPesquisarContas, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jRadioButtonUltimasN)
                                            .addComponent(jRadioButtonPeriodo))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel3)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jTextFieldN, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jFormattedTextFieldInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel4)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jFormattedTextFieldFim, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                        .addGap(0, 13, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(jLabel6)
                .addGap(13, 13, 13)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBoxPesquisarContas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonPeriodo)
                    .addComponent(jFormattedTextFieldInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(jFormattedTextFieldFim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonUltimasN)
                    .addComponent(jLabel3)
                    .addComponent(jTextFieldN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonResetar)
                    .addComponent(jButtonGerarExtrato))
                .addGap(13, 13, 13)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(13, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBoxPesquisarContasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxPesquisarContasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxPesquisarContasActionPerformed

    private void jButtonGerarExtratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonGerarExtratoActionPerformed
        controller.gerarExtrato();
    }//GEN-LAST:event_jButtonGerarExtratoActionPerformed

    private void jRadioButtonPeriodoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButtonPeriodoActionPerformed
        jFormattedTextFieldInicio.setEnabled(true);
        jFormattedTextFieldInicio.setText("");
        jFormattedTextFieldFim.setEnabled(true);
        jFormattedTextFieldFim.setText("");
        jLabel4.setEnabled(true);
        
        jTextFieldN.setEnabled(false);
        jTextFieldN.setText("");
        jLabel3.setEnabled(false);
    }//GEN-LAST:event_jRadioButtonPeriodoActionPerformed

    private void jRadioButtonUltimasNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButtonUltimasNActionPerformed
        jFormattedTextFieldInicio.setEnabled(false);
        jFormattedTextFieldInicio.setText("");
        jFormattedTextFieldFim.setEnabled(false);
        jFormattedTextFieldFim.setText("");
        jLabel4.setEnabled(false);
        
        jTextFieldN.setEnabled(true);
        jTextFieldN.setText("");
        jLabel3.setEnabled(true);
    }//GEN-LAST:event_jRadioButtonUltimasNActionPerformed

    private void jButtonResetarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonResetarActionPerformed
        resetar();
    }//GEN-LAST:event_jButtonResetarActionPerformed

    public void resetar(){
        buttonGroupFiltro.clearSelection();
        jTextFieldN.setEnabled(false);
        jTextFieldN.setText("");
        jLabel3.setEnabled(false);
        jFormattedTextFieldInicio.setEnabled(false);
        jFormattedTextFieldInicio.setText("");
        jFormattedTextFieldFim.setEnabled(false);
        jFormattedTextFieldFim.setText("");
        jLabel4.setEnabled(false);
        jComboBoxPesquisarContas.setSelectedIndex(0);  
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroupFiltro;
    private javax.swing.JButton jButtonGerarExtrato;
    private javax.swing.JButton jButtonResetar;
    private javax.swing.JComboBox<String> jComboBoxPesquisarContas;
    private javax.swing.JFormattedTextField jFormattedTextFieldFim;
    private javax.swing.JFormattedTextField jFormattedTextFieldInicio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JRadioButton jRadioButtonPeriodo;
    private javax.swing.JRadioButton jRadioButtonUltimasN;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextArea jTextAreaExtrato;
    private javax.swing.JTextField jTextFieldN;
    // End of variables declaration//GEN-END:variables

    public ButtonGroup getButtonGroupFiltro() {
        return buttonGroupFiltro;
    }

    public JComboBox<String> getjComboBoxPesquisarContas() {
        return jComboBoxPesquisarContas;
    }

    public JFormattedTextField getjFormattedTextFieldFim() {
        return jFormattedTextFieldFim;
    }

    public JFormattedTextField getjFormattedTextFieldInicio() {
        return jFormattedTextFieldInicio;
    }

    public JRadioButton getjRadioButtonPeriodo() {
        return jRadioButtonPeriodo;
    }

    public JRadioButton getjRadioButtonUltimasN() {
        return jRadioButtonUltimasN;
    }

    public JTextField getjTextFieldN() {
        return jTextFieldN;
    }

    public JTextArea getjTextAreaExtrato() {
        return jTextAreaExtrato;
    }



}
