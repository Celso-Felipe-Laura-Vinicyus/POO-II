package br.com.unesp.projetobanco.view;

import br.com.unesp.projetobanco.controller.ClientesController;
import br.com.unesp.projetobanco.controller.ExtratoController;
import br.com.unesp.projetobanco.controller.FuncionariosController;
import javax.swing.JButton;
import javax.swing.JTextArea;

/**
 *
 * author Vinicyus SOS
 */
public class PrincipalView extends javax.swing.JFrame {
    
    //private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PrincipalView.class.getName());
    
    private ClientesController clientesController;
    private FuncionariosController funcionariosController;
    private ExtratoController extratoController;

    public PrincipalView(){
        initComponents();
        this.setLocationRelativeTo(null);
        
        clientesController = new ClientesController();
        funcionariosController = new FuncionariosController(this);
        extratoController = new ExtratoController();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroupAcaoCliente = new javax.swing.ButtonGroup();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanelCliente = new javax.swing.JPanel();
        jButtonExibirInfoTodosClientes = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextAreaInformacoesTodosClientes = new javax.swing.JTextArea();
        jButtonCadastrarClienteTela = new javax.swing.JButton();
        jButtonPesquisarClienteTela = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanelFuncionarios = new javax.swing.JPanel();
        jButtonCadastrarFuncionario = new javax.swing.JButton();
        jButtonPesquisarFuncionario = new javax.swing.JButton();
        jButtonExibirFuncionarios = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextAreaInfoFuncionarios = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButtonExibirInfoTodosClientes.setText("Exibir informações de todos os clientes");
        jButtonExibirInfoTodosClientes.addActionListener(this::jButtonExibirInfoTodosClientesActionPerformed);

        jTextAreaInformacoesTodosClientes.setEditable(false);
        jTextAreaInformacoesTodosClientes.setColumns(15);
        jTextAreaInformacoesTodosClientes.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextAreaInformacoesTodosClientes.setRows(5);
        jTextAreaInformacoesTodosClientes.setMargin(new java.awt.Insets(4, 8, 4, 8));
        jScrollPane1.setViewportView(jTextAreaInformacoesTodosClientes);

        jButtonCadastrarClienteTela.setText("Cadastrar cliente");
        jButtonCadastrarClienteTela.addActionListener(this::jButtonCadastrarClienteTelaActionPerformed);

        jButtonPesquisarClienteTela.setText("Pesquisar Cliente");
        jButtonPesquisarClienteTela.addActionListener(this::jButtonPesquisarClienteTelaActionPerformed);

        jButton1.setText("Gerar extrato");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanelClienteLayout = new javax.swing.GroupLayout(jPanelCliente);
        jPanelCliente.setLayout(jPanelClienteLayout);
        jPanelClienteLayout.setHorizontalGroup(
            jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelClienteLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButtonCadastrarClienteTela, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jButtonPesquisarClienteTela, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanelClienteLayout.createSequentialGroup()
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(13, 13, 13)
                            .addComponent(jButtonExibirInfoTodosClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(13, 13, 13))
        );
        jPanelClienteLayout.setVerticalGroup(
            jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelClienteLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonCadastrarClienteTela)
                    .addComponent(jButtonPesquisarClienteTela))
                .addGap(13, 13, 13)
                .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButtonExibirInfoTodosClientes))
                .addGap(13, 13, 13)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13))
        );

        jTabbedPane1.addTab("Clientes", jPanelCliente);

        jButtonCadastrarFuncionario.setText("Cadastrar Funcionário");
        jButtonCadastrarFuncionario.addActionListener(this::jButtonCadastrarFuncionarioActionPerformed);

        jButtonPesquisarFuncionario.setText("Pesquisar funcionário");
        jButtonPesquisarFuncionario.addActionListener(this::jButtonPesquisarFuncionarioActionPerformed);

        jButtonExibirFuncionarios.setText("Exibir informações de todos os funcionários");
        jButtonExibirFuncionarios.addActionListener(this::jButtonExibirFuncionariosActionPerformed);

        jTextAreaInfoFuncionarios.setEditable(false);
        jTextAreaInfoFuncionarios.setColumns(20);
        jTextAreaInfoFuncionarios.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextAreaInfoFuncionarios.setRows(5);
        jTextAreaInfoFuncionarios.setMargin(new java.awt.Insets(4, 8, 4, 8));
        jScrollPane2.setViewportView(jTextAreaInfoFuncionarios);

        javax.swing.GroupLayout jPanelFuncionariosLayout = new javax.swing.GroupLayout(jPanelFuncionarios);
        jPanelFuncionarios.setLayout(jPanelFuncionariosLayout);
        jPanelFuncionariosLayout.setHorizontalGroup(
            jPanelFuncionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelFuncionariosLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanelFuncionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButtonExibirFuncionarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanelFuncionariosLayout.createSequentialGroup()
                        .addComponent(jButtonCadastrarFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonPesquisarFuncionario, javax.swing.GroupLayout.DEFAULT_SIZE, 233, Short.MAX_VALUE))
                    .addComponent(jScrollPane2))
                .addGap(13, 13, 13))
        );
        jPanelFuncionariosLayout.setVerticalGroup(
            jPanelFuncionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFuncionariosLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanelFuncionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonCadastrarFuncionario)
                    .addComponent(jButtonPesquisarFuncionario))
                .addGap(13, 13, 13)
                .addComponent(jButtonExibirFuncionarios)
                .addGap(13, 13, 13)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 393, Short.MAX_VALUE)
                .addGap(13, 13, 13))
        );

        jTabbedPane1.addTab("Funcionários", jPanelFuncionarios);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 513, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonCadastrarClienteTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCadastrarClienteTelaActionPerformed
        //chama método no controller para criar tela de cadastro de cliente
        clientesController.cadastrarCliente();
    }//GEN-LAST:event_jButtonCadastrarClienteTelaActionPerformed

    private void jButtonPesquisarClienteTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPesquisarClienteTelaActionPerformed
        //chama método no controller para criar tela de pesquisa de cliente
        clientesController.pesquisarCliente();
    }//GEN-LAST:event_jButtonPesquisarClienteTelaActionPerformed

    private void jButtonExibirInfoTodosClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonExibirInfoTodosClientesActionPerformed
        clientesController.exibirInfoTodosClientes(this);
    }//GEN-LAST:event_jButtonExibirInfoTodosClientesActionPerformed

    private void jButtonCadastrarFuncionarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCadastrarFuncionarioActionPerformed
        funcionariosController.cadastrarFuncionario();
    }//GEN-LAST:event_jButtonCadastrarFuncionarioActionPerformed

    private void jButtonPesquisarFuncionarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPesquisarFuncionarioActionPerformed
        funcionariosController.pesquisarFuncionario();
    }//GEN-LAST:event_jButtonPesquisarFuncionarioActionPerformed

    private void jButtonExibirFuncionariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonExibirFuncionariosActionPerformed
        funcionariosController.exibirFuncionarios();
    }//GEN-LAST:event_jButtonExibirFuncionariosActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        //chama método no controller para criar tela de gerar extrato
        extratoController.criarTela();
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroupAcaoCliente;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButtonCadastrarClienteTela;
    private javax.swing.JButton jButtonCadastrarFuncionario;
    private javax.swing.JButton jButtonExibirFuncionarios;
    private javax.swing.JButton jButtonExibirInfoTodosClientes;
    private javax.swing.JButton jButtonPesquisarClienteTela;
    private javax.swing.JButton jButtonPesquisarFuncionario;
    private javax.swing.JPanel jPanelCliente;
    private javax.swing.JPanel jPanelFuncionarios;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextArea jTextAreaInfoFuncionarios;
    private javax.swing.JTextArea jTextAreaInformacoesTodosClientes;
    // End of variables declaration//GEN-END:variables

    
    
    
    
    //Getters
    public JButton getjButtonExibirInfoTodosClientes() {
        return jButtonExibirInfoTodosClientes;
    }

    public JTextArea getjTextAreaInformacoesTodosClientes() {
        return jTextAreaInformacoesTodosClientes;
    }

    public JButton getjButtonExibirFuncionarios() {
        return jButtonExibirFuncionarios;
    }

    public JTextArea getjTextAreaInfoFuncionarios() {
        return jTextAreaInfoFuncionarios;
    }
    
    
    
    
    
    

}
