package br.com.unesp.projetobanco.controller;

import br.com.unesp.projetobanco.model.banco.Banco;
import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.historico.RegistroLog;
import br.com.unesp.projetobanco.view.GerarExtratoView;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


/**
 *
 * author Vinicyus de S. O. Santos
 */
public class ExtratoController {
    private Banco banco;
    private ArrayList<Conta> contas;
    private GerarExtratoView view;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"); //Para exibir as datas

    public ExtratoController() {
        //Toma a instancia do banco, com os arraylists de contas, clientes e funcionários
        this.banco = Banco.getInstance();
        //Faz referência ao arraylist de contas na classe Singleton do Banco
        this.contas = banco.getContas();
    }
    
    
    
   
    public void criarTela(){
        if (this.view != null) {
            this.view.dispose();
        }
        this.view = new GerarExtratoView(this);
        view.resetar();
        atualizaCombobox();
        view.setVisible(true);
    }
    
    
    
    
    //Preenche combobox de pesquisar contas
    public void atualizaCombobox(){
        view.getjComboBoxPesquisarContas().removeAllItems();
        view.getjComboBoxPesquisarContas().addItem("Formato: (Número da conta) - (Nome do cliente)");
        for (Conta conta : contas){
            view.getjComboBoxPesquisarContas().addItem(conta.getNumero() + " - " + conta.getTitular().getNome());
        }
    }
    
    
    
    
    public void gerarExtrato(){       
        if (view.getjComboBoxPesquisarContas().getSelectedIndex() == 0){
            JOptionPane.showMessageDialog(view, "Nenhuma conta selecionada!", "Erro ao gerar extrato", JOptionPane.ERROR_MESSAGE);
            return;
        }
        //Encontra conta selecionada no filtro
        Conta conta = null;       
        String contaSelecionada = view.getjComboBoxPesquisarContas().getSelectedItem().toString();
        String[] partes = contaSelecionada.split(" - ");
        int numConta = Integer.parseInt(partes[0]);
        for (Conta c : contas){
            if (c.getNumero() == numConta){
                conta = c;
                break;
            }
        }        
        //Verifica filtro por período
        if (view.getjRadioButtonPeriodo().isSelected()){ 
            try {
                String textoInicio = view.getjFormattedTextFieldInicio().getText().trim();
                String textoFim = view.getjFormattedTextFieldFim().getText().trim();
                LocalDateTime inicio = LocalDateTime.parse(textoInicio, formatter);
                LocalDateTime fim = LocalDateTime.parse(textoFim, formatter).withSecond(59).withNano(999_999_999);
                if (inicio.isAfter(fim)) {
                    JOptionPane.showMessageDialog(view, "A data/hora inicial não pode ser maior que a final!", "Período inválido", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                //Preenche text area com extrato
                view.getjTextAreaExtrato().setText(gerarExtratoPeriodo(inicio, fim, conta));

            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(view, "Preencha as datas corretamente no formato dd/MM/aaaa HH:mm!", "Data/hora inválida", JOptionPane.ERROR_MESSAGE);
            }
        //Verificar filtro por últimas n movimentações    
        }else if(view.getjRadioButtonUltimasN().isSelected()){
            try {
                String textoN = view.getjTextFieldN().getText().trim();
                if (textoN.isBlank()){
                    JOptionPane.showMessageDialog(view, "O valor de N não foi informado!", "Erro ao gerar extrato", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int n = Integer.parseInt(textoN);
                if (n <= 0){
                    JOptionPane.showMessageDialog(view, "O valor de N deve ser maior que zero!", "Erro ao gerar extrato", JOptionPane.ERROR_MESSAGE);
                }else{
                    view.getjTextAreaExtrato().setText(gerarExtratoUltimasN(n, conta));
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(view, "O valor de N deve ser um número inteiro válido!", "Erro ao gerar extrato", JOptionPane.ERROR_MESSAGE);
            }
        }else{
            JOptionPane.showMessageDialog(view, "Nenhum filtro selecionado!", "Erro ao gerar extrato", JOptionPane.ERROR_MESSAGE);
        }     
    }
    
    //Gera extrato para período específico
    public String gerarExtratoPeriodo(LocalDateTime inicio, LocalDateTime fim, Conta conta){
        String extrato = "EXTRATO BANCÁRIO DO PERÍODO DE " + inicio.format(formatter) + " A " + fim.format(formatter);
        extrato += "\nConta " + conta.getNumero() + ". Titular: " + conta.getTitular().getNome() + "\n";
        boolean encontrou = false;
        for (RegistroLog registro : conta.getHistorico()) {
            LocalDateTime data = registro.getDataHora();
            if (!data.isBefore(inicio) && !data.isAfter(fim)) {
                extrato += "\n----------------------------------------\n" + registro.exibirDados();
                encontrou = true;
            }
        }
        if (!encontrou) {
            extrato += "Nenhuma movimentação encontrada neste período.\n";
        }
        return extrato;
    }
    
    //Gera extrato para últimas n movimentações
    public String gerarExtratoUltimasN(int n, Conta conta){
        String extrato = "EXTRATO BANCÁRIO DAS ÚLTIMAS " + n + " MOVIMENTAÇÕES";
        extrato += "\nConta " + conta.getNumero() + ". Titular: " + conta.getTitular().getNome() + "\n";
        boolean encontrou = false;
        for (int i = conta.getHistorico().size() - 1; i >= 0 && n > 0; i--){    
            extrato += "\n----------------------------------------\n" + conta.getHistorico().get(i).exibirDados();
            encontrou = true;
            n--;
        }
        if (!encontrou) {
            extrato += "Nenhuma movimentação encontrada na conta.\n";
        }
        return extrato;
    }
    
}
