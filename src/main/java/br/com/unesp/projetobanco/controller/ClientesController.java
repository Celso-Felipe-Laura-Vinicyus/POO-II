package br.com.unesp.projetobanco.controller;
//java
import br.com.unesp.projetobanco.model.banco.Banco;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.io.IOException;
//view
import br.com.unesp.projetobanco.view.CadastrarClienteView;
import br.com.unesp.projetobanco.view.PesquisarClienteView;
import br.com.unesp.projetobanco.view.PrincipalView;
//import br.com.unesp.projetobanco.view.AtualizarContaView;
//model
import br.com.unesp.projetobanco.model.cliente.Cliente;
import br.com.unesp.projetobanco.model.cliente.ClienteFactory;
import br.com.unesp.projetobanco.model.endereco.Endereco;
import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.conta.ContaCorrente;
import br.com.unesp.projetobanco.model.conta.ContaPoupanca;
import br.com.unesp.projetobanco.model.operacoes.Emprestimo;
import br.com.unesp.projetobanco.model.operacoes.Boleto;
import br.com.unesp.projetobanco.model.operacoes.CartaoCredito;
import br.com.unesp.projetobanco.model.operacoes.ContratacaoEmprestimo;
import br.com.unesp.projetobanco.model.operacoes.Deposito;
import br.com.unesp.projetobanco.model.operacoes.Operacao;
import br.com.unesp.projetobanco.model.operacoes.OperacaoFacade;
import br.com.unesp.projetobanco.model.operacoes.Pix;
import br.com.unesp.projetobanco.model.operacoes.Saque;
import br.com.unesp.projetobanco.model.operacoes.SimulacaoEmprestimo;
import br.com.unesp.projetobanco.model.operacoes.Transferencia;
// Persistência
import br.com.unesp.projetobanco.persistencia.BancoPersistencia;

public class ClientesController {
    private Banco banco;
    // Assim como em FuncionariosController, é uma persistência Facade, pois encapsula carregamento e salvamento nos arquivos .csv.
    private BancoPersistencia persistencia;
    private ArrayList<Cliente> clientes; 
    private ArrayList<Conta> contas;
    private int numeroConta; //aumenta a cada cliente cadastrado
    private Conta contaPesquisada; //Conta que sera exibida e na qual serão executadas as operações e a atualização
    private Cliente clientePesquisado; //Quando cliente não tiver conta, contaPesquisada = null
    private ClienteFactory clienteFactory;
    private OperacaoFacade operacaoFacade;
    //Telas de cadastro e pesquisa
    private CadastrarClienteView cadastro;
    private PesquisarClienteView pesquisa;
    
    //Construtor
    public ClientesController() {  
        //Toma a instancia do banco, com os arraylists de contas, clientes e funcionários
        this.banco = Banco.getInstance();
        //Faz referência aos arraylists da classe Singleton do Banco
        this.clientes = banco.getClientes();
        this.contas = banco.getContas();
        
        this.persistencia = new BancoPersistencia();
        // Inicializa a operação que atribui o ID novas conta criadas.
        this.numeroConta = calcularProximoNumeroConta();
        contaPesquisada = null; //Cliente sem conta
        clienteFactory = new ClienteFactory();
        operacaoFacade = new OperacaoFacade();
    }
    
    
    
    
    
    
    //Cria tela de cadastro e adiciona funções ao botão de cadastrar
    public void cadastrarCliente(){
        if (this.cadastro != null) {
            this.cadastro.dispose();
        }
        this.cadastro = new CadastrarClienteView(this);      
        //botão de cadastrar
        cadastro.getjButtonCadastrarCliente().addActionListener(e -> {
            Cliente cliente = criarCliente();
            if (cliente != null) { //Se cliente foi criado, ele é adicionado na lista
                //Caso conta seja criada junto com o cadastro do cliente
                try{
                    if (cadastro.getjRadioButtonContaCorrente().isSelected()){
                        Conta conta = new ContaCorrente(numeroConta, cliente, 
                                Double.parseDouble(cadastro.getjTextFieldLimite().getText())
                        );
                        numeroConta++;
                        contas.add(conta);
                    }else if (cadastro.getjRadioButtonContaPoupanca().isSelected()){
                        Conta conta = new ContaPoupanca(numeroConta, cliente);
                        numeroConta++;
                        contas.add(conta);
                    }
                }catch (NumberFormatException i){
                    JOptionPane.showMessageDialog(cadastro, "O campo 'Limite' deve conter apenas valores numéricos válidos!", "Erro ao cadastrar", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                clientes.add(cliente);
                // Salva imediatamente as alterações feitas em "clientes.csv" e "contas.csv".
                // Este método se repete em: criar conta, realizarTransacao, realizarPagamento, simularEmprestimo e realizarEmprestimo.
                salvarDadosClientes();
            }else return;
            JOptionPane.showMessageDialog(
                cadastro, "Cliente cadastrado com sucesso!", "Cliente cadastrado", JOptionPane.INFORMATION_MESSAGE
            );              
        });  
        cadastro.setVisible(true);
    }
    
    //Retorna cliente com base nas informações inseridas na tela de cadastro
    public Cliente criarCliente(){
        //Caso nenhum tipo de cliente (PF ou PJ) esteja selecionado
        if (!cadastro.getjRadioButtonClientePf().isSelected() && !cadastro.getjRadioButtonClientePj().isSelected()) {
            JOptionPane.showMessageDialog(cadastro, "Tipo de cliente não selecionado", "Erro ao cadastrar", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        try{
            //Extraindo dados preenchidos na view
            String rua = cadastro.getjTextFieldRua().getText();
            int numero = Integer.parseInt(cadastro.getjTextFieldNumero().getText());
            String bairro = cadastro.getjTextFieldBairro().getText();
            String cidade = cadastro.getjTextFieldCidade().getText();
            String estado = "SP"; // Depois troque por: cadastro.getjTextFieldEstado().getText()
            String cep = cadastro.getjTextFieldCep().getText();
            String telResidencial = "4002-8922"; // Depois troque por: cadastro.getjTextFieldTelefoneResidencial().getText()
            String telefone = cadastro.getjTextFieldTelefone().getText();
            String email = cadastro.getjTextFieldEmail().getText();
            String nome = cadastro.getjTextFieldNomeCliente().getText();
            String cpfCnpj = cadastro.getjTextFieldCpfCliente().getText();
            String tipoCliente;
            String emissorPreferencia;
            //Verificar nome
            if (nome.isBlank()){
                throw new IllegalStateException("O campo de nome não foi preenchido");
            }
            //Tipo de cliente
            if (cadastro.getjRadioButtonClientePf().isSelected()){
                tipoCliente = "PESSOA_FISICA";
            }else{
                tipoCliente = "PESSOA_JURIDICA";
            }
            //Notificação
            if (cadastro.getjRadioButtonNotificarEmail().isSelected()){
                emissorPreferencia = "EMAIL";
            }else if(cadastro.getjRadioButtonNotificarSms().isSelected()){
                emissorPreferencia = "SMS";
            }else if(cadastro.getjRadioButtonNotificarWhatsapp().isSelected()) {
                emissorPreferencia = "WHATSAPP";
            }else{
                throw new IllegalStateException("Canal de comunicação não selecionado");
            }
            //Criando endereço
            Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep, telResidencial);
            //Criando cliente (físico ou jurídico, decidido na fábrica)
            Cliente cliente = clienteFactory.criar(tipoCliente, telefone, email, endereco, emissorPreferencia, nome, cpfCnpj);
            return cliente;
        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(cadastro, "O campo 'Número' deve conter apenas valores numéricos válidos!", "Erro ao cadastrar", JOptionPane.ERROR_MESSAGE);
            return null;
        }catch(IllegalStateException i){
            JOptionPane.showMessageDialog(cadastro, i.getMessage(), "Erro ao cadastrar", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    
    
    
    
    
    //Cria tela de pesquisa e adiciona funções para os botões na tela
    public void pesquisarCliente(){
        if (this.pesquisa != null) {
            this.pesquisa.dispose();
        }
        this.pesquisa = new PesquisarClienteView(this);
        contaPesquisada = null;
        clientePesquisado = null;
        atualizaCombobox(); //Preenchendo comboboxes      
        //botão de pesquisar cliente
        pesquisa.getjButtonPesquisarCliente().addActionListener(e -> {
            //Verifica se não tem nenhum cliente selecionado
            if (pesquisa.getjComboBoxPesquisarClientes().getSelectedIndex() == 0){
                JOptionPane.showMessageDialog(pesquisa, "Nenhum cliente selecionado!", "Erro ao pesquisar", JOptionPane.ERROR_MESSAGE);
                return;
            }
            //Exibe informações do cliente
            String clienteSelecionado = pesquisa.getjComboBoxPesquisarClientes().getSelectedItem().toString();
            String[] partes = clienteSelecionado.split(" - ");
            String numConta = partes[0];
            String nome = partes[1];
            if (numConta.equals("Sem conta")) {
                contaPesquisada = null;
                clientePesquisado = pesquisarClienteNome(nome); // Se cliente não tiver uma conta, busca por nome
                //exibirInfoCliente(pesquisa, nome); 
            } else {
                contaPesquisada = pesquisarContaNumero(Integer.parseInt(numConta));
                clientePesquisado = contaPesquisada.getTitular();
                //exibirInfoCliente(pesquisa, Integer.parseInt(numConta)); // Se Cliente tiver uma conta, busca pelo número da conta     
            }
            exibirInfoCliente();
            if (contaPesquisada == null){ //sem conta
                JOptionPane.showMessageDialog(
                        pesquisa, 
                        "Cliente " + clientePesquisado.getNome() + ", sem conta, selecionado ", 
                        "Cliente selecionado",
                        JOptionPane.INFORMATION_MESSAGE);                
            }else{ //com conta
                JOptionPane.showMessageDialog(
                        pesquisa, 
                        "Cliente " + clientePesquisado.getNome() + ", e conta " + contaPesquisada.getNumero() + " selecionados",
                        "Conta e cliente selecionados", 
                        JOptionPane.INFORMATION_MESSAGE);
            }
            atualizaComboboxTransferencia();
        }); 
        
        //Botão de criar conta
        pesquisa.getjButtonCriarConta().addActionListener(e -> {
            if (clientePesquisado == null){
                JOptionPane.showMessageDialog(pesquisa, "Nenhum cliente selecionado", "Erro ao criar conta", JOptionPane.ERROR_MESSAGE);
            }else{
                try{
                    if (pesquisa.getjRadioButtonContaCorrente().isSelected()){
                        Double limite = Double.parseDouble(pesquisa.getjTextFieldLimite().getText());
                        Conta conta = new ContaCorrente(numeroConta, clientePesquisado, limite);
                        numeroConta++;
                        contas.add(conta);
                        salvarDadosClientes();
                        //exibirInfoCliente(pesquisa, conta.getNumero());
                        contaPesquisada = conta;
                        clientePesquisado = conta.getTitular();
                        atualizaCombobox();
                        exibirInfoCliente();
                        JOptionPane.showMessageDialog(
                                pesquisa, 
                                "Conta criada com sucesso! \nConta " + conta.getNumero() + " selecionada",
                                "Conta criada", 
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }else if (pesquisa.getjRadioButtonContaPoupanca().isSelected()){
                        Conta conta = new ContaPoupanca(numeroConta, clientePesquisado);
                        numeroConta++;
                        contas.add(conta);
                        //exibirInfoCliente(pesquisa, conta.getNumero());
                        contaPesquisada = conta;
                        clientePesquisado = conta.getTitular();
                        atualizaCombobox();
                        exibirInfoCliente();
                        JOptionPane.showMessageDialog(
                                pesquisa, 
                                "Conta criada com sucesso! \nConta " + conta.getNumero() + " selecionada",
                                "Conta criada", 
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }else{
                        JOptionPane.showMessageDialog(pesquisa, "Nenhum tipo de conta selecionado", "Erro ao criar conta", JOptionPane.ERROR_MESSAGE);
                    }
                }catch (NumberFormatException i){
                    JOptionPane.showMessageDialog(pesquisa, "O campo 'Limite' deve conter apenas valores numéricos válidos!", "Erro ao criar conta", JOptionPane.ERROR_MESSAGE);
                }
            }
            atualizaComboboxTransferencia();
        });
        
        //Botão de realizar transação
        pesquisa.getjButtonRealizarTransacao().addActionListener(e -> realizarTransacao());
        //Botão de realizar Pagamento
        pesquisa.getjButtonRealizarPagamento().addActionListener(e -> realizarPagamento());
        //Botão de simular empréstimo
        pesquisa.getjButtonSimularEmprestimo().addActionListener(e -> simularEmprestimo());
        //Botão de ralizar empréstimo
        pesquisa.getjButtonRealizarEmprestimo().addActionListener(e -> realizarEmprestimo());
        
        pesquisa.setVisible(true);
    }
    
    //Preenche combobox de pesquisar cliente
    public void atualizaCombobox(){
        //Limpa comboxe e adiciona o item neutro
        pesquisa.getjComboBoxPesquisarClientes().removeAllItems();
        pesquisa.getjComboBoxPesquisarClientes().addItem("Formato: (Número da conta) - (Nome do cliente)");
        for (Cliente cliente : clientes){
            Boolean temConta = false;
            for (Conta conta : contas){
                //Clientes que tem pelo menos uma conta
                if (conta.getTitular() == cliente){
                   pesquisa.getjComboBoxPesquisarClientes().addItem(conta.getNumero() + " - " + cliente.getNome());
                   temConta = true;
                }
            }
            //Clientes que não tem nenhuma conta
            if (!temConta) {
                pesquisa.getjComboBoxPesquisarClientes().addItem("Sem conta - " + cliente.getNome());
            }
        }
        atualizaComboboxTransferencia();
    }
    
    //Encontrar cliente sem conta do combobox
    public Cliente pesquisarClienteNome(String nome){
        for (Cliente cliente : clientes){
            if (cliente.getNome().equals(nome)){
                return cliente;
            }
        }
        return null;
    }
    
    //Encontrar conta no combobox
    public Conta pesquisarContaNumero(int numero){
        for (Conta conta : contas){
            if (conta.getNumero() == numero){
                return conta;
            }
        }
        return null;
    }
    
    //Exibir informações do cliente e de todas as suas contas
    public void exibirInfoCliente(){
        if (contaPesquisada == null){ //sem conta
            //Exibe cliente sem conta
            pesquisa.getjTextAreaInfoCliente().setText("");
            pesquisa.getjTextAreaInfoCliente().append("DADOS DO CLIENTE------------------\n");
            pesquisa.getjTextAreaInfoCliente().append(clientePesquisado.exibirDados());
            //Deixa vazia área de exibir conta selecionada (pois cliente não tem conta)
            pesquisa.getjTextAreaInfoConta().setText("");
        }else{ //com conta
            //Exibe cliente com a conta pesquisada e qualquer outra que a ele pertence
            pesquisa.getjTextAreaInfoCliente().setText("");
            pesquisa.getjTextAreaInfoCliente().append("DADOS DO CLIENTE------------------\n");
            pesquisa.getjTextAreaInfoCliente().append(clientePesquisado.exibirDados());
            pesquisa.getjTextAreaInfoCliente().append("\n\nDADOS DA CONTA (PESQUISADA)------------------\n");
            pesquisa.getjTextAreaInfoCliente().append(contaPesquisada.exibirDadosConta());
            //Procura por outras conta do cliente e imprime
            for (Conta conta: contas){
                if (conta.getTitular() == clientePesquisado && conta != contaPesquisada){
                    pesquisa.getjTextAreaInfoCliente().append("\n\nOUTRA CONTA DO CLIENTE------------------\n");
                    pesquisa.getjTextAreaInfoCliente().append(conta.exibirDadosConta());
                }
            }
            //Preenche tambem área de exibir conta selecionada separada
            pesquisa.getjTextAreaInfoConta().setText("");
            pesquisa.getjTextAreaInfoConta().append("DADOS DA CONTA (PESQUISADA)\n");
            pesquisa.getjTextAreaInfoConta().append(contaPesquisada.exibirDadosConta());
        }
      
    }
    
    //Verifica se uma conta foi selecionada, para exibir paineis de transação/pagamento/empréstimo
    public boolean verificarConta(){
        if (contaPesquisada == null){
            JOptionPane.showMessageDialog(pesquisa, "Cliente sem conta ou nenhuma conta selecionada!", "Erro ao realizar operação", JOptionPane.ERROR_MESSAGE);
            return false;
        }else{
            return true;
        }
    }
    
    void realizarTransacao(){ 
        try{
            Double valor = Double.parseDouble(pesquisa.getjTextFieldValorTransacao().getText());
            Operacao operacao = null;
            //Transferência
            if (pesquisa.getjRadioButtonTransferencia().isSelected()){ 
                //Verifica se não tem nenhum cliente selecionado
                if (pesquisa.getjComboBoxPesquisarClientesTransferencia().getSelectedIndex() == 0){
                    JOptionPane.showMessageDialog(pesquisa, "Nenhuma conta foi selecionada para realizar a transferência!", "Erro ao realizar transferência", JOptionPane.ERROR_MESSAGE);
                }else{
                    String contaSelecionada = pesquisa.getjComboBoxPesquisarClientesTransferencia().getSelectedItem().toString();
                    String[] partes = contaSelecionada.split(" - ");
                    int numConta = Integer.parseInt(partes[0]);
                    Conta contaDestino = pesquisarContaNumero(numConta);
                    operacao = new Transferencia(contaPesquisada, contaDestino, valor);
                }
                atualizaComboboxTransferencia();
            //Depósito
            } else if (pesquisa.getjRadioButtonDeposito().isSelected()){ 
                operacao = new Deposito(contaPesquisada, valor);                   
            //Saque
            } else if (pesquisa.getjRadioButtonSaque().isSelected()){ 
                operacao = new Saque(contaPesquisada, valor);           
            }else {
                 JOptionPane.showMessageDialog(pesquisa, "Nenhum tipo de transação selecionada!", "Erro ao realizar transação", JOptionPane.ERROR_MESSAGE);
            }  
            //Realizando operação
            String notificacao = operacaoFacade.processarOperacao(contaPesquisada, operacao);
            salvarDadosClientes();
            //Atualizando exibição
            exibirInfoCliente();
            JOptionPane.showMessageDialog(pesquisa, "Operação realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            //Enviando notificação
            if (notificacao != null){
                JOptionPane.showMessageDialog(pesquisa, notificacao, "Notificação enviada", JOptionPane.INFORMATION_MESSAGE);
            } 
        }catch (NumberFormatException i){
            JOptionPane.showMessageDialog(pesquisa, "O campo 'Valor' deve conter apenas valores numéricos válidos!", "Erro ao realizar transação", JOptionPane.ERROR_MESSAGE);
        }catch (IllegalArgumentException | IllegalStateException o){
            JOptionPane.showMessageDialog(pesquisa, o.getMessage(), "Operação não realizada", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //Preenche combobox de pesquisar conta para realizar transferência
    public void atualizaComboboxTransferencia(){
        //Limpa comboxe e adiciona o item neutro
        pesquisa.getjComboBoxPesquisarClientesTransferencia().removeAllItems();
        pesquisa.getjComboBoxPesquisarClientesTransferencia().addItem("Formato: (Número da conta) - (Nome do cliente)");
        //Para esse combobox, não importa os clientes sem conta, pois não é possível transferir para um cliente sem conta 
        for (Conta conta : contas){
            if (conta != contaPesquisada){
                pesquisa.getjComboBoxPesquisarClientesTransferencia().addItem(conta.getNumero() + " - " + conta.getTitular().getNome());
            }
        }
    }
    
    void realizarPagamento(){ 
        try{
            Double valor = Double.parseDouble(pesquisa.getjTextFieldValorPagamento().getText());
            Operacao operacao = null;
            //Pix
            if (pesquisa.getjRadioButtonPix().isSelected()){ 
                String chavePix = pesquisa.getjTextFieldChavePix().getText();
                operacao = new Pix(contaPesquisada, valor, chavePix);
            //Cartão de crédito
            } else if (pesquisa.getjRadioButtonCartao().isSelected()){ 
                String numeroCartao = pesquisa.getjTextFieldNumeroCartao().getText();
                int parcelas = Integer.parseInt(pesquisa.getjComboBoxParcelas().getSelectedItem().toString());
                operacao = new CartaoCredito(contaPesquisada, valor, numeroCartao, parcelas);                   
            //Boleto
            } else if (pesquisa.getjRadioButtonBoleto().isSelected()){ 
                String codigoBarras = pesquisa.getjTextFieldCodigoBarras().getText();
                operacao = new Boleto(contaPesquisada, valor, codigoBarras);           
            }else {
                 JOptionPane.showMessageDialog(pesquisa, "Nenhum tipo de transação selecionada!", "Erro ao realizar transação", JOptionPane.ERROR_MESSAGE);
            }            
            //Realizando operação
            String notificacao = operacaoFacade.processarOperacao(contaPesquisada, operacao);
            salvarDadosClientes();
            //Atualizando exibição
            exibirInfoCliente();
            JOptionPane.showMessageDialog(pesquisa, "Operação realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            //Enviando notificação
            if (notificacao != null){
                JOptionPane.showMessageDialog(pesquisa, notificacao, "Notificação enviada", JOptionPane.INFORMATION_MESSAGE);
            }
        }catch (NumberFormatException i){
            JOptionPane.showMessageDialog(pesquisa, "O campo 'Valor' deve conter apenas valores numéricos válidos!", "Erro ao realizar transação", JOptionPane.ERROR_MESSAGE);
        }catch (IllegalArgumentException | IllegalStateException o){
            JOptionPane.showMessageDialog(pesquisa, o.getMessage(), "Operação não realizada", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    void simularEmprestimo(){
        try{
            Double valor = Double.parseDouble(pesquisa.getjTextFieldValorEmprestimo().getText());
            int parcelas = Integer.parseInt(pesquisa.getjTextFieldParcelasEmprestimo().getText());
            Double taxa = Double.parseDouble(pesquisa.getjTextFieldTaxaEmprestimo().getText());
            
            Emprestimo emprestimo = new Emprestimo(valor, taxa/100, parcelas);
            SimulacaoEmprestimo simulacao = new SimulacaoEmprestimo(contaPesquisada, emprestimo);
            //Realizando operação
            operacaoFacade.processarOperacao(contaPesquisada, simulacao);
            salvarDadosClientes();
            JOptionPane.showMessageDialog(pesquisa, "Operação realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            //Exibindo simulação realizada
            JOptionPane.showMessageDialog(pesquisa, simulacao.exibirSimulacao(), "Simulação de empréstimo realizada", JOptionPane.INFORMATION_MESSAGE);
        }catch (NumberFormatException i){
            JOptionPane.showMessageDialog(pesquisa, "O campo 'Valor' deve conter apenas valores numéricos válidos!", "Erro ao realizar transação", JOptionPane.ERROR_MESSAGE);
        }catch (IllegalArgumentException | IllegalStateException o){
            JOptionPane.showMessageDialog(pesquisa, o.getMessage(), "Operação não realizada", JOptionPane.ERROR_MESSAGE);
        }   
    }
    
    void realizarEmprestimo(){
        try{
            Double valor = Double.parseDouble(pesquisa.getjTextFieldValorEmprestimo().getText());
            int parcelas = Integer.parseInt(pesquisa.getjTextFieldParcelasEmprestimo().getText());
            Double taxa = Double.parseDouble(pesquisa.getjTextFieldTaxaEmprestimo().getText());
            
            Emprestimo emprestimo = new Emprestimo(valor, taxa/100, parcelas);
            Operacao operacao = new ContratacaoEmprestimo(contaPesquisada, emprestimo);
            //Realizando operação
            String notificacao = operacaoFacade.processarOperacao(contaPesquisada, operacao);
            salvarDadosClientes();
            //Atualizando exibição
            exibirInfoCliente();
            JOptionPane.showMessageDialog(pesquisa, "Operação realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            //Enviando notificação
            if (notificacao != null){
                JOptionPane.showMessageDialog(pesquisa, notificacao, "Notificação enviada", JOptionPane.INFORMATION_MESSAGE);
            } 
        }catch (NumberFormatException i){
            JOptionPane.showMessageDialog(pesquisa, "O campo 'Valor' deve conter apenas valores numéricos válidos!", "Erro ao realizar transação", JOptionPane.ERROR_MESSAGE);
        }catch (IllegalArgumentException | IllegalStateException o){
            JOptionPane.showMessageDialog(pesquisa, o.getMessage(), "Operação não realizada", JOptionPane.ERROR_MESSAGE);
        }   
    }
  
    
    
    
    
  
    //Imprime dados de todos os clientes (e suas contas) no campo de texto na pagina principal
    public void exibirInfoTodosClientes(PrincipalView principal){
        principal.getjTextAreaInformacoesTodosClientes().setText("");
        for (Cliente cliente : clientes) {
            principal.getjTextAreaInformacoesTodosClientes().append("DADOS DO CLIENTE---------------------------\n");
            principal.getjTextAreaInformacoesTodosClientes().append(cliente.exibirDados());
            //Procura por alguma conta do cliente e imprime
            for (Conta conta: contas){
                if (conta.getTitular() == cliente){
                    principal.getjTextAreaInformacoesTodosClientes().append("\nCONTA DO CLIENTE---------------------------\n");
                    principal.getjTextAreaInformacoesTodosClientes().append(conta.exibirDadosConta());
                }
            }
            principal.getjTextAreaInformacoesTodosClientes().append("\n\n\n");
        }
    }
    
    /** Evita duplicar o ID (número) das contas após reiniciar o sistema,
     * pegando como base o maior número das contas já criadas.
     * @return ID para a nova conta criada.
     */
    private int calcularProximoNumeroConta() {
        int maior = 0;
        for (Conta c : contas) {
            if (c.getNumero() > maior) {
                maior = c.getNumero();
            }
        }
        return maior + 1;
    }

    /** Semalhante a "salvarDadosFuncionario", dessa vez, sendo responsável por 
     * armazenar as informações de cliente e contas em seus respectivos aruqivos .csv.
     * Exibe uma mensagem de erro caso o salvamento não ocorra devidamente.
     */
    private void salvarDadosClientes() {
        try {
            persistencia.salvarClientesEContas();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                "Erro ao salvar dados nos arquivos CSV: " + ex.getMessage(),
                "Erro de Persistência",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
