package com.mycompany.locadorayan.view;

import com.mycompany.locadorayan.model.Aluguel;
import com.mycompany.locadorayan.model.Cliente;
import com.mycompany.locadorayan.model.Veiculo;
import com.mycompany.locadorayan.service.AluguelService;
import com.mycompany.locadorayan.service.ClienteService;
import com.mycompany.locadorayan.service.VeiculoService;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class TelaAlugueis extends javax.swing.JFrame {

    // Serviços
    private final AluguelService aluguelService = new AluguelService();
    private final ClienteService clienteService = new ClienteService();
    private final VeiculoService veiculoService = new VeiculoService();
    
    private Long idSelecionado = null;
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Componentes da tela
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<Cliente> cboCliente;
    private javax.swing.JComboBox<String> cboStatus;
    private javax.swing.JComboBox<Veiculo> cboVeiculo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaAlugueis;
    private javax.swing.JTextField txtDataFim;
    private javax.swing.JTextField txtDataInicio;
    private javax.swing.JTextField txtKmFinal;
    private javax.swing.JTextField txtKmInicial;

    public TelaAlugueis() {
        initComponents();
        tabelaAlugueis.setAutoCreateRowSorter(true);// Cria a tela
        carregarCombos(); // Preenche as listas
        atualizarTabela(); // Preenche a tabela
    }
    
    private void carregarCombos() {
        try {
            cboCliente.removeAllItems();
            cboVeiculo.removeAllItems();
            
            for (Cliente c : clienteService.listarTodos()) {
                cboCliente.addItem(c);
            }
            
            for (Veiculo v : veiculoService.listarTodos()) {
                cboVeiculo.addItem(v);
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar combos: " + e.getMessage());
        }
    }

    private void atualizarTabela() {
        DefaultTableModel modelo = (DefaultTableModel) tabelaAlugueis.getModel();
        modelo.setRowCount(0);
        modelo.setColumnCount(0);
        
        modelo.addColumn("ID");
        modelo.addColumn("Cliente");
        modelo.addColumn("Veículo");
        modelo.addColumn("Início");
        modelo.addColumn("Fim");
        modelo.addColumn("Status");

        for (Aluguel a : aluguelService.listarTodos()) {
            modelo.addRow(new Object[]{
                a.getId(),
                a.getCliente().getNome(),
                a.getVeiculo().getModelo(),
                a.getDataInicio().format(fmt),
                a.getDataFim().format(fmt),
                a.getStatus()
            });
        }
    }
                        
    private void initComponents() {

        // Inicialização Manual dos Componentes
        cboCliente = new javax.swing.JComboBox<>();
        cboVeiculo = new javax.swing.JComboBox<>();
        cboStatus = new javax.swing.JComboBox<>();
        
        txtDataInicio = new javax.swing.JTextField();
        txtDataFim = new javax.swing.JTextField();
        txtKmInicial = new javax.swing.JTextField();
        txtKmFinal = new javax.swing.JTextField();
        
        btnSalvar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaAlugueis = new javax.swing.JTable();
        
        // Labels
        javax.swing.JLabel lblCliente = new javax.swing.JLabel("Cliente:");
        javax.swing.JLabel lblVeiculo = new javax.swing.JLabel("Veículo:");
        javax.swing.JLabel lblInicio = new javax.swing.JLabel("Início (dd/mm/aaaa):");
        javax.swing.JLabel lblFim = new javax.swing.JLabel("Fim (dd/mm/aaaa):");
        javax.swing.JLabel lblStatus = new javax.swing.JLabel("Status:");
        javax.swing.JLabel lblKmIni = new javax.swing.JLabel("Km Inicial:");
        javax.swing.JLabel lblKmFim = new javax.swing.JLabel("Km Final:");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestão de Aluguéis");

        cboStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ABERTO", "FECHADO", "CANCELADO" }));

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(evt -> btnSalvarActionPerformed());

        btnExcluir.setText("Limpar Campos");
        btnExcluir.addActionListener(evt -> btnExcluirActionPerformed());

        tabelaAlugueis.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {}
        ));
        tabelaAlugueis.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelaAlugueisMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelaAlugueis);

        // Layout Manual
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCliente)
                            .addComponent(cboCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblVeiculo)
                            .addComponent(cboVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblStatus)
                            .addComponent(cboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblInicio)
                            .addComponent(txtDataInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFim)
                            .addComponent(txtDataFim, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblKmIni)
                            .addComponent(txtKmInicial, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblKmFim)
                            .addComponent(txtKmFinal, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnExcluir)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCliente).addComponent(lblVeiculo).addComponent(lblStatus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblInicio).addComponent(lblFim).addComponent(lblKmIni).addComponent(lblKmFim))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDataInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDataFim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKmInicial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKmFinal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvar).addComponent(btnExcluir))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }                       

    private void btnSalvarActionPerformed() {                                          
        try {
            Aluguel a = new Aluguel();
            a.setId(idSelecionado);
            
            a.setCliente((Cliente) cboCliente.getSelectedItem());
            a.setVeiculo((Veiculo) cboVeiculo.getSelectedItem());
            
            a.setDataInicio(LocalDate.parse(txtDataInicio.getText(), fmt));
            a.setDataFim(LocalDate.parse(txtDataFim.getText(), fmt));
            
            a.setStatus((String) cboStatus.getSelectedItem());
            
            String kmIni = txtKmInicial.getText().trim().isEmpty() ? "0" : txtKmInicial.getText();
            String kmFim = txtKmFinal.getText().trim().isEmpty() ? "0" : txtKmFinal.getText();
            a.setQuilometragemInicial(Integer.parseInt(kmIni));
            a.setQuilometragemFinal(Integer.parseInt(kmFim));

            aluguelService.salvar(a);
            JOptionPane.showMessageDialog(this, "Aluguel salvo com sucesso!");
            
            limparTela();
            atualizarTabela();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: Verifique datas (dd/MM/yyyy) e campos vazios.\n" + e.getMessage());
            e.printStackTrace();
        }
    }                                         

    private void btnExcluirActionPerformed() { 
        limparTela();
    }
    
    private void limparTela() {
        idSelecionado = null;
        txtDataInicio.setText(""); 
        txtDataFim.setText("");
        txtKmInicial.setText(""); 
        txtKmFinal.setText("");
        if(cboCliente.getItemCount() > 0) cboCliente.setSelectedIndex(0);
        if(cboVeiculo.getItemCount() > 0) cboVeiculo.setSelectedIndex(0);
    }

    private void tabelaAlugueisMouseClicked(java.awt.event.MouseEvent evt) {                                            
        int linha = tabelaAlugueis.getSelectedRow();
        if (linha != -1) {
            idSelecionado = (Long) tabelaAlugueis.getValueAt(linha, 0);
            
            try {
                String status = tabelaAlugueis.getValueAt(linha, 5).toString();
                cboStatus.setSelectedItem(status);
                
                txtDataInicio.setText(tabelaAlugueis.getValueAt(linha, 3).toString());
                txtDataFim.setText(tabelaAlugueis.getValueAt(linha, 4).toString());
                
            } catch(Exception e) {
                System.out.println("Erro ao selecionar: " + e.getMessage());
            }
        }
    }                                           

    public static void main(String args[]) {
        try {
           com.formdev.flatlaf.FlatLightLaf.setup();
        } catch(Exception ex) {}
        java.awt.EventQueue.invokeLater(() -> new TelaAlugueis().setVisible(true));
    }                  
}