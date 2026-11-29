/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package confeitaria.view;

import confeitaria.controller.PedidoController;
import confeitaria.controller.ProdutoController;
import confeitaria.model.ItemPedido;
import confeitaria.model.Produto;
import javax.swing.DefaultComboBoxModel;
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
public class Carrinho extends javax.swing.JFrame 
{
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Carrinho.class.getName());
    private final PedidoController controller = new PedidoController();
    private final ProdutoController produtoController = new ProdutoController();
    private final DefaultTableModel modeloProdutos =
            new DefaultTableModel(new String[]{"Produto", "Categoria", "Preço (R$)"}, 0) 
            {
                @Override
                public boolean isCellEditable(int linha, int coluna) 
                {
                    return false;
                }
            };
    private final DefaultTableModel modeloCarrinho =
            new DefaultTableModel(new String[]{"Produto", "Qtd", "Preço", "Subtotal"}, 0) 
            {
                @Override
                public boolean isCellEditable(int linha, int coluna) 
                {
                    return false;
                }
            };
    private List<Produto> produtos = new ArrayList<>();

    public Carrinho() 
    {
        initComponents();
        setTitle("Confeitaria AMR - Fazer pedido");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);// fecha só essa janela
        setResizable(false);
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon(getClass().getResource("/imagens/logo_150.png")).getImage());

        //Formas de pagamento vêm do controller
        cmbPagamento.setModel(new DefaultComboBoxModel<>(PedidoController.FORMAS_PAGAMENTO));
        tblProdutos.setModel(modeloProdutos);
        tblCarrinho.setModel(modeloCarrinho);
        tblProdutos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblCarrinho.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        carregarProdutos();
        atualizarCarrinho();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProdutos = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCarrinho = new javax.swing.JTable();
        spnQuantidade = new javax.swing.JSpinner();
        btnAdicionar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        btnRemover = new javax.swing.JButton();
        btnEsvaziar = new javax.swing.JButton();
        btnFinalizar = new javax.swing.JButton();
        cmbPagamento = new javax.swing.JComboBox<>();
        lblTotal = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Hack", 1, 18)); // NOI18N
        jLabel1.setText("Cardápio");

        jLabel2.setFont(new java.awt.Font("Hack", 1, 18)); // NOI18N
        jLabel2.setText("Seu Carrinho");

        jLabel4.setFont(new java.awt.Font("Hack", 1, 24)); // NOI18N
        jLabel4.setText("Confeitaria AMR");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/logo_50.png"))); // NOI18N

        tblProdutos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblProdutos);

        tblCarrinho.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblCarrinho);

        spnQuantidade.setFont(new java.awt.Font("Hack", 0, 14)); // NOI18N
        spnQuantidade.setModel(new javax.swing.SpinnerNumberModel(1, 1, 99, 1));

        btnAdicionar.setFont(new java.awt.Font("Hack", 0, 14)); // NOI18N
        btnAdicionar.setText("Adicionar ao Carrinho");
        btnAdicionar.addActionListener(this::btnAdicionarActionPerformed);

        jLabel3.setFont(new java.awt.Font("Hack", 0, 14)); // NOI18N
        jLabel3.setText("Quantidade:");

        btnRemover.setFont(new java.awt.Font("Hack", 0, 14)); // NOI18N
        btnRemover.setText("Remover Item");
        btnRemover.addActionListener(this::btnRemoverActionPerformed);

        btnEsvaziar.setFont(new java.awt.Font("Hack", 0, 14)); // NOI18N
        btnEsvaziar.setText("Esvaziar");
        btnEsvaziar.addActionListener(this::btnEsvaziarActionPerformed);

        btnFinalizar.setFont(new java.awt.Font("Hack", 0, 14)); // NOI18N
        btnFinalizar.setText("Finalizar pedido");
        btnFinalizar.addActionListener(this::btnFinalizarActionPerformed);

        cmbPagamento.setFont(new java.awt.Font("Hack", 0, 14)); // NOI18N
        cmbPagamento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Dinheiro", "Cartão", "PIX" }));
        cmbPagamento.addActionListener(this::cmbPagamentoActionPerformed);

        lblTotal.setFont(new java.awt.Font("Hack", 0, 14)); // NOI18N
        lblTotal.setText("Total: R$ 0,00");

        jLabel6.setFont(new java.awt.Font("Hack", 0, 14)); // NOI18N
        jLabel6.setText("Pagamento:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnAdicionar)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spnQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTotal)
                        .addGap(39, 39, 39)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbPagamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnFinalizar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRemover)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEsvaziar))
                    .addComponent(jLabel2)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addGap(406, 406, 406))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel5))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 376, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnRemover)
                            .addComponent(btnEsvaziar))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(spnQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdicionar)
                    .addComponent(jLabel3)
                    .addComponent(btnFinalizar)
                    .addComponent(cmbPagamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotal)
                    .addComponent(jLabel6))
                .addContainerGap(108, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarActionPerformed
    adicionar();
    }//GEN-LAST:event_btnAdicionarActionPerformed
    private void btnRemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverActionPerformed
    remover();
    }//GEN-LAST:event_btnRemoverActionPerformed
    private void btnEsvaziarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEsvaziarActionPerformed
    esvaziar();
    }//GEN-LAST:event_btnEsvaziarActionPerformed
    private void cmbPagamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPagamentoActionPerformed
    }//GEN-LAST:event_cmbPagamentoActionPerformed
    private void btnFinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarActionPerformed
    finalizar();
    }//GEN-LAST:event_btnFinalizarActionPerformed
    private void carregarProdutos() 
    {
        try 
        {
            produtos = produtoController.listar();
            modeloProdutos.setRowCount(0);
            for (Produto p : produtos) 
            {
                modeloProdutos.addRow(new Object[]{p.getNome(), p.getCategoria(), String.format("%.2f", p.getPreco())});
            }
        } catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }
    //Redesenha a tabela do carrinho e o total
    private void atualizarCarrinho() 
    {
        try 
        {
            modeloCarrinho.setRowCount(0);
            for (ItemPedido item : controller.getItens()) 
            {
                modeloCarrinho.addRow(new Object[]{item.getNomeProduto(), item.getQuantidade(),
                    String.format("%.2f", item.getPrecoUnitario()), String.format("%.2f", item.getSubtotal())});
            }
            lblTotal.setText(String.format("Total: R$ %.2f", controller.getTotal()));
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }

    private void adicionar() 
    {
        int linha = tblProdutos.getSelectedRow();
        try 
        {
            if (linha < 0) 
            {
                throw new RuntimeException("Selecione um produto no cardápio.");
            }
            controller.adicionar(produtos.get(linha), (Integer) spnQuantidade.getValue());
            spnQuantidade.setValue(1);
            atualizarCarrinho();
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }

    private void remover() 
    {
        try 
        {
            controller.remover(tblCarrinho.getSelectedRow());
            atualizarCarrinho();
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }

    private void esvaziar() 
    {
        try 
        {
            controller.esvaziar();
            atualizarCarrinho();
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }

    private void finalizar() 
    {
        try 
        {
            double total = controller.getTotal();
            int resposta = JOptionPane.showConfirmDialog(this,
                    String.format("Confirmar o pedido de R$ %.2f?", total), "Finalizar pedido",
                    JOptionPane.YES_NO_OPTION);
            if (resposta != JOptionPane.YES_OPTION) 
            {
                return;
            }
            int numero = controller.finalizar((String) cmbPagamento.getSelectedItem());
            atualizarCarrinho();
            JOptionPane.showMessageDialog(this,
                    "Pedido nº " + numero + " realizado com sucesso!\nAcompanhe em \"\".");
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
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
        java.awt.EventQueue.invokeLater(() -> new Carrinho().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnEsvaziar;
    private javax.swing.JButton btnFinalizar;
    private javax.swing.JButton btnRemover;
    private javax.swing.JComboBox<String> cmbPagamento;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JSpinner spnQuantidade;
    private javax.swing.JTable tblCarrinho;
    private javax.swing.JTable tblProdutos;
    // End of variables declaration//GEN-END:variables
}
