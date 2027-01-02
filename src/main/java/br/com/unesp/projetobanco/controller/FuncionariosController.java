package br.com.unesp.projetobanco.controller;
//view
import br.com.unesp.projetobanco.model.banco.Banco;
import br.com.unesp.projetobanco.model.endereco.Endereco;
import br.com.unesp.projetobanco.view.PrincipalView;
import br.com.unesp.projetobanco.view.CadastrarFuncionarioView;
import br.com.unesp.projetobanco.view.PesquisarFuncionarioView;
//model
import br.com.unesp.projetobanco.model.funcionario.Funcionario;
import br.com.unesp.projetobanco.model.funcionario.DadosFuncionario;
import br.com.unesp.projetobanco.model.funcionario.FuncionarioFactory;
//java
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.io.IOException;
// Persistência
import br.com.unesp.projetobanco.persistencia.BancoPersistencia;

/**
 *
 * @author Vinicyus SOS
 */
public class FuncionariosController {
    private Banco banco;
    // Carrega funcionários já cadastrados e salva os novos, funciona como Facade, pois encapsula estas operações.
    private BancoPersistencia persistencia;
    private PrincipalView viewPrincipal;
    private ArrayList<Funcionario> funcionarios;
    private Funcionario funcionarioPesquisado;
    private FuncionarioFactory funcionarioFactory;
    //Telas de cadastro e pesquisa
    private CadastrarFuncionarioView cadastro;
    private PesquisarFuncionarioView pesquisa;
    
    //Construtor
    public FuncionariosController(PrincipalView viewPrincipal) {
        //Toma a instancia do banco, com os arraylists de contas, clientes e funcionários
        this.banco = Banco.getInstance();
        //Faz referência ao arraylist de funcionarios na classe Singleton do Banco
        funcionarios = banco.getFuncionarios();
        this.viewPrincipal = viewPrincipal;
        funcionarioPesquisado = null;
        funcionarioFactory = new FuncionarioFactory();
        this.persistencia = new BancoPersistencia();
    }
    
    //Cria tela de cadastro
    public void cadastrarFuncionario(){
        if (this.cadastro != null) {
            this.cadastro.dispose();
        }
        this.cadastro = new CadastrarFuncionarioView();
        //Botão de cadastrar
        cadastro.getjButtonCadastrarFuncionario().addActionListener(l -> {
            try{
                //Extraindo dados da view
                String nome = cadastro.getjTextFieldNome().getText();
                String cpf = cadastro.getjTextFieldCpf().getText();
                Double salario = Double.parseDouble(cadastro.getjTextFieldSalario().getText());
                String rua = cadastro.getjTextFieldRua().getText();
                int numero = Integer.parseInt(cadastro.getjTextFieldNumero().getText());
                String bairro = cadastro.getjTextFieldBairro().getText();
                String cidade = cadastro.getjTextFieldCidade().getText();
                String estado = cadastro.getjTextFieldEstado().getText();
                String cep = cadastro.getjTextFieldCep().getText();
                String telResidencial = cadastro.getjTextFieldTelefone().getText();
                //Verificando nome
                if (nome.isBlank()){
                    throw new IllegalStateException("O campo de nome não foi preenchido");
                }
                //Criando endereço
                Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep, telResidencial);           
                //Dados do funcionário
                DadosFuncionario dados = new DadosFuncionario();
                dados.setNome(nome);
                dados.setSalario(salario);
                dados.setCpf(cpf);
                dados.setEndereco(endereco);              
                Funcionario funcionario;
                //Gerente
                if (cadastro.getjRadioButtonGerente().isSelected()) {
                    dados.setAgencia(cadastro.getjTextFieldAgencia().getText());
                    dados.setBonus(Double.parseDouble(cadastro.getjTextFieldBonus().getText()));
                    funcionario = funcionarioFactory.criar("GERENTE", dados);
                //Técnico bancário
                } else if (cadastro.getjRadioButtonTecnico().isSelected()) {
                    dados.setSetor(cadastro.getjTextFieldSetor().getText());
                    dados.setHorasExtras(Double.parseDouble(cadastro.getjTextFieldHorasExtras().getText()));
                    funcionario = funcionarioFactory.criar("TECNICO_BANCARIO", dados);
                //Diretor
                } else if (cadastro.getjRadioButtonDiretor().isSelected()) {
                    dados.setArea(cadastro.getjTextFieldArea().getText());
                    funcionario = funcionarioFactory.criar("DIRETOR", dados);
                //Funcionário genérico
                } else { 
                    funcionario = funcionarioFactory.criar(null, dados);
                }
                funcionarios.add(funcionario);
                salvarDadosFuncionarios(); // Atualiza o .csv de funcionários, assim que um novo funcionário é cadastrado
                cadastro.reset();
                JOptionPane.showMessageDialog(cadastro, "Funcionário cadastrado com sucesso!", "Funcionário cadastrado", JOptionPane.INFORMATION_MESSAGE);
            }catch (NumberFormatException e){
                JOptionPane.showMessageDialog(cadastro, "Alguns campos só aceitam valores númericos válidos!", "Erro ao cadastrar", JOptionPane.ERROR_MESSAGE);
            }catch(IllegalStateException i){
                JOptionPane.showMessageDialog(cadastro, i.getMessage(), "Erro ao cadastrar", JOptionPane.ERROR_MESSAGE);
            }
        });
        cadastro.setVisible(true);
    }
    
    //Cria tela de pesquisa, que exibe informações do usuário
    public void pesquisarFuncionario(){
        if (this.pesquisa != null) {
            this.pesquisa.dispose();
        }
        this.pesquisa = new PesquisarFuncionarioView();
        atualizarCombobox();
        //Botão de pesquisar funcionário
        pesquisa.getjButtonPesquisarFuncionario().addActionListener(l -> {
            if (pesquisa.getjComboBoxFuncionarios().getSelectedIndex() == 0){
                JOptionPane.showMessageDialog(pesquisa, "Nenhum funcionário selecioando!", "Erro ao pesquisar", JOptionPane.ERROR_MESSAGE);           
            }else{          
                String descricao = pesquisa.getjComboBoxFuncionarios().getSelectedItem().toString();
                for (Funcionario f : funcionarios){
                    if (descricao.equals(f.descricao())){
                        funcionarioPesquisado = f;
                    }
                }
                //Exibe dados do funcionário
                pesquisa.getjTextAreaInfoFuncionario().setText(funcionarioPesquisado.exibirDados());
                JOptionPane.showMessageDialog(pesquisa, "Funcionário pesquisado!", "Funcionário pesquisado", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        pesquisa.setVisible(true);
    }
  
    //Atualiza combobox de funcionarios
    public void atualizarCombobox(){
        pesquisa.getjComboBoxFuncionarios().removeAllItems();
        pesquisa.getjComboBoxFuncionarios().addItem("Formato: Nome - CPF - Salario");
        for (Funcionario f : funcionarios){
           pesquisa.getjComboBoxFuncionarios().addItem(f.descricao());
        }
    }
    
    //Exibe informações de todos os funcionários
    public void exibirFuncionarios(){
        viewPrincipal.getjTextAreaInfoFuncionarios().setText("");
        int i = 1;
        for (Funcionario f : funcionarios){
           viewPrincipal.getjTextAreaInfoFuncionarios().append("FUNCIONÁRIO " + i + "----------------------------------\n");
           viewPrincipal.getjTextAreaInfoFuncionarios().append(f.exibirDados() + "\n\n");
           i++;
        }
    }
    /** Utiliza a lista de funcionários do arquivo ("funcionarios.csv"),
     * caso ocorra uma falha, exibida uma mensagem de erro.
     */
    private void salvarDadosFuncionarios() {
    try {
        persistencia.salvarFuncionarios();
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(cadastro,
                "Erro ao salvar funcionários no CSV: " + ex.getMessage(),
                "Erro de Persistência",
                JOptionPane.ERROR_MESSAGE);
    }
    }  
}