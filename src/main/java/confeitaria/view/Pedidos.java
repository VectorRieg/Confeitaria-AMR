/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package confeitaria.view;

import confeitaria.controller.PedidoController;
import confeitaria.controller.UsuarioController;
import confeitaria.model.ItemPedido;
import confeitaria.model.Pedido;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author vector
 */
public class Pedidos extends javax.swing.JFrame 
{
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Pedidos.class.getName());
    private final PedidoController controller = new PedidoController();
    private final boolean admin = UsuarioController.souAdmin();
    private final DefaultTableModel modeloPedidos = new DefaultTableModel( new String[]{"Nº", "Data/hora", "Cliente", "Status", "Pagamento", "Total (R$)"}, 0) 
    {
        @Override
        public boolean isCellEditable(int linha, int coluna) 
        {
            return false;
        }
    };
    private final DefaultTableModel modeloItens = new DefaultTableModel( new String[]{"Produto", "Qtd", "Preço", "Subtotal"}, 0) 
    {
        @Override
        public boolean isCellEditable(int linha, int coluna) 
        {
            return false;
        }
    };
    private List<Pedido> pedidos = new ArrayList<>();

    public Pedidos() 
    {
        initComponents();
        setTitle(admin ? "Confeitaria AMR - Todos os pedidos" : "Confeitaria AMR - Meus pedidos");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);   // fecha só esta janela
        setResizable(false);
        setSize(850, 750);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon(getClass().getResource("/imagens/logo_150.png")).getImage());
        //Cada perfil vê só os controles que usa
        lblStatus.setVisible(admin);
        cmbStatus.setVisible(admin);
        btnStatus.setVisible(admin);
        btnCancelar.setVisible(!admin);
        configurarTabelas();
        carregar();
    }

    private void configurarTabelas() 
    {
        tblPedidos.setModel(modeloPedidos);//troca os modelos de exemplo do designer
        tblItens.setModel(modeloItens);
        tblPedidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblItens.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Clickar num pedido mostra os itens dele
        tblPedidos.getSelectionModel().addListSelectionListener(e -> 
        {
            if (!e.getValueIsAdjusting()) 
            {
                carregarItens();
            }
        });
    }    
@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblItens = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        btnAtualizar = new javax.swing.JButton();
        cmbStatus = new javax.swing.JComboBox<>();
        btnStatus = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblItens.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblItens);

        tblPedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblPedidos);

        jLabel4.setFont(new java.awt.Font("Hack", 1, 24)); // NOI18N
        jLabel4.setText("Confeitaria AMR");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/logo_50.png"))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Hack", 1, 15)); // NOI18N
        jLabel1.setText("Pedidos");

        jLabel2.setFont(new java.awt.Font("Hack", 1, 15)); // NOI18N
        jLabel2.setText("Itens do Pedido");

        lblStatus.setText("Novo Status:");

        btnAtualizar.setText("Atualizar");
        btnAtualizar.addActionListener(this::btnAtualizarActionPerformed);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PENDENTE", "CONFIRMADO", "ENTREGUE" }));

        btnStatus.setText("Alterar Status");
        btnStatus.addActionListener(this::btnStatusActionPerformed);

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(292, 292, 292)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 25, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnAtualizar)
                            .addGap(18, 18, 18)
                            .addComponent(lblStatus)
                            .addGap(18, 18, 18)
                            .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(btnStatus)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnCancelar))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5))
                .addGap(7, 7, 7)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStatus)
                    .addComponent(btnAtualizar)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnStatus)
                    .addComponent(btnCancelar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(81, 81, 81))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
    cancelar();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed
    carregar();
    }//GEN-LAST:event_btnAtualizarActionPerformed

    private void btnStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStatusActionPerformed
    mudarStatus();
    }//GEN-LAST:event_btnStatusActionPerformed
    private void carregar() 
    {
        try
        {
            Pedido anterior = pedidoSelecionado();
            int idAnterior = anterior == null ? 0 : anterior.getId();
            pedidos = controller.listar();
            modeloPedidos.setRowCount(0);
            modeloItens.setRowCount(0);
            int linhaSelecionada = -1;
            for (int i = 0; i < pedidos.size(); i++) 
            {
                Pedido p = pedidos.get(i);
                modeloPedidos.addRow(new Object[]{p.getId(), p.getDataHora(), p.getLogin(), p.getStatus(),
                    p.getPagamento(), String.format("%.2f", p.getTotal())});
                if (p.getId() == idAnterior) 
                {
                    linhaSelecionada = i;
                }
            }
            //mantém o pedido que estava selecionado, se ele ainda existir
            if (linhaSelecionada >= 0) 
            {
                tblPedidos.setRowSelectionInterval(linhaSelecionada, linhaSelecionada);
            }
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }

    private void carregarItens() 
    {
        modeloItens.setRowCount(0);
        Pedido p = pedidoSelecionado();
        if (p == null) 
        {
            return;
        }
        try 
        {
            for (ItemPedido item : controller.itens(p.getId())) 
            {
                modeloItens.addRow(new Object[]{item.getNomeProduto(), item.getQuantidade(),
                    String.format("%.2f", item.getPrecoUnitario()), String.format("%.2f", item.getSubtotal())});
            }
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }

    private void mudarStatus() 
    {
        Pedido p = pedidoSelecionado();
        if (p == null) 
        {
            JOptionPane.showMessageDialog(this, "Selecione um pedido na tabela.");
            return;
        }
        try 
        {
            controller.mudarStatus(p.getId(), (String) cmbStatus.getSelectedItem());
            carregar();
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }

    private void cancelar() 
    {
        Pedido p = pedidoSelecionado();
        if (p == null) 
        {
            JOptionPane.showMessageDialog(this, "Selecione um pedido na tabela.");
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(this, "Cancelar o pedido nº " + p.getId() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resposta != JOptionPane.YES_OPTION) 
        {
            return;
        }
        try 
        {
            controller.cancelar(p.getId());
            carregar();
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }
    //Devolve o pedido da linha selecionada
    private Pedido pedidoSelecionado() 
    {
        int linha = tblPedidos.getSelectedRow();
        return linha >= 0 && linha < pedidos.size() ? pedidos.get(linha) : null;
    }

    private void erro(String mensagem) 
    {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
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
        java.awt.EventQueue.invokeLater(() -> new Pedidos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnStatus;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblItens;
    private javax.swing.JTable tblPedidos;
    // End of variables declaration//GEN-END:variables
}
