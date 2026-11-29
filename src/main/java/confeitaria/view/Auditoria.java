/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package confeitaria.view;

import confeitaria.controller.AuditoriaController;
import confeitaria.model.LogAuditoria;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author vector
 */
public class Auditoria extends javax.swing.JFrame 
{
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Auditoria.class.getName());
    private final AuditoriaController controller = new AuditoriaController();
    private final DefaultTableModel modelo = new DefaultTableModel(new String[]{"Data/Hora", "Usuário", "Operação", "Tabela"}, 0) 
    {
        @Override
        public boolean isCellEditable(int linha, int coluna) 
        {
            return false;
        }
    };
    private List<LogAuditoria> lista = new ArrayList<>();
    private int idSelecionado = 0;//guarda a linha clicada pra manter a cada atualização
    //Atualiza a cada 5 segundos
    private final javax.swing.Timer timer = new javax.swing.Timer(5000, e -> carregar());

    public Auditoria() 
    {
        initComponents();
        setTitle("Confeitaria AMR - Auditoria");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);//fecha só esta janela (o designer deixa EXIT_ON_CLOSE)
        setResizable(false);
        setSize(850, 750);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon(getClass().getResource("/imagens/logo_50.png")).getImage());
        txtDetalhe.setEditable(false);
        txtDetalhe.setLineWrap(true);
        txtDetalhe.setWrapStyleWord(true);
        configurarTabela();
        //O temporizador roda só enquanto esta janela estiver aberta
        addWindowListener(new WindowAdapter() 
        {
            @Override
            public void windowOpened(WindowEvent e) 
            {
                timer.start();
            }
            @Override
            public void windowClosed(WindowEvent e) 
            {
                timer.stop();
            }
        });

        carregar();
    }
    private void configurarTabela() 
    {
        tblAuditoria.setModel(modelo);//troca o modelo de exemplo do designe
        tblAuditoria.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Clickar numa linha mostra o JSON de antes e depois
        tblAuditoria.getSelectionModel().addListSelectionListener(e -> 
        {
            int linha = tblAuditoria.getSelectedRow();
            if (!e.getValueIsAdjusting() && linha >= 0 && linha < lista.size()) 
            {
                LogAuditoria l = lista.get(linha);
                idSelecionado = l.getId();
                txtDetalhe.setText("ANTES: " + (l.getDadosAntigos() == null ? "-" : l.getDadosAntigos())
                        + "\n\nDEPOIS: " + (l.getDadosNovos() == null ? "-" : l.getDadosNovos()));
            }
        });
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cmbTabela = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAuditoria = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtDetalhe = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel4.setFont(new java.awt.Font("Hack", 1, 24)); // NOI18N
        jLabel4.setText("Confeitaria AMR");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/logo_50.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Hack", 1, 15)); // NOI18N
        jLabel2.setText("Auditoria de logs:");

        cmbTabela.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tudo", "Cliente", "Produto", "Usuario", "Relatorio", "Auditoria" }));
        cmbTabela.addActionListener(this::cmbTabelaActionPerformed);

        tblAuditoria.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Data/Hora", "Usuário", "Operação", "Tabela"
            }
        ));
        jScrollPane1.setViewportView(tblAuditoria);

        txtDetalhe.setColumns(20);
        txtDetalhe.setRows(5);
        jScrollPane3.setViewportView(txtDetalhe);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(280, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addGap(304, 304, 304))
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2)
                    .addComponent(cmbTabela, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
                    .addComponent(jScrollPane3))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9)))
                .addGap(2, 2, 2)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbTabela, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(77, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbTabelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTabelaActionPerformed
    idSelecionado = 0;//mudou o filtro e esquece a linha selecionada
    carregar();
    }//GEN-LAST:event_cmbTabelaActionPerformed
    //O combo mostra "Tudo", "Cliente"...; no banco o filtro é "" ou o nome em minusculas
    private String filtroAtual() 
    {
        String item = (String) cmbTabela.getSelectedItem();
        return "Tudo".equals(item) ? "" : item.toLowerCase();
    }
    //Busca no banco fora da thread da tela, para a janela não travar a cada 5 segundos
    private void carregar() 
    {
        String filtro = filtroAtual();
        new SwingWorker<List<LogAuditoria>, Void>() 
        {
            @Override
            protected List<LogAuditoria> doInBackground() 
            {
                return controller.listar(filtro);
            }
            @Override
            protected void done() 
            {
                try 
                {
                    List<LogAuditoria> novaLista = get();
                    if (filtro.equals(filtroAtual())) 
                    {//ignora resposta de um filtro antigo
                        mostrarLista(novaLista);
                    }
                } 
                catch (Exception ex) 
                {
                    timer.stop();//não fica repetindo o erro a cada 5 segundos
                    Throwable causa = ex.getCause() != null ? ex.getCause() : ex;
                    JOptionPane.showMessageDialog(Auditoria.this, causa.getMessage(),
                            "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }
    //Redesenha a tabela e mantém a linha que estava selecionada, se ela ainda existir
    private void mostrarLista(List<LogAuditoria> novaLista) 
    {
        lista = novaLista;
        modelo.setRowCount(0);
        int linhaSelecionada = -1;
        for (int i = 0; i < lista.size(); i++) 
        {
            LogAuditoria l = lista.get(i);
            modelo.addRow(new Object[]{l.getDataHora(), l.getUsuario(), l.getOperacao(), l.getTabela()});
            if (l.getId() == idSelecionado) 
            {
                linhaSelecionada = i;
            }
        }
        if (linhaSelecionada >= 0) 
        {
            tblAuditoria.setRowSelectionInterval(linhaSelecionada, linhaSelecionada);
        } 
        else 
        {
            idSelecionado = 0;
            txtDetalhe.setText("");
        }
    }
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
        java.awt.EventQueue.invokeLater(() -> new Auditoria().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbTabela;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tblAuditoria;
    private javax.swing.JTextArea txtDetalhe;
    // End of variables declaration//GEN-END:variables
}
