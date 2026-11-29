/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package confeitaria.view;

import confeitaria.controller.ProdutoController;
import confeitaria.controller.UsuarioController;
import confeitaria.model.Produto;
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
public class Produtos extends javax.swing.JFrame 
{ 
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Produtos.class.getName());
    private final ProdutoController controller = new ProdutoController();
    private final DefaultTableModel modelo = new DefaultTableModel(new String[]{"Produto", "Categoria", "Preço (R$)"}, 0) 
    {
        @Override
        public boolean isCellEditable(int linha, int coluna) 
        {
            return false;
        }
    };
    private List<Produto> lista = new ArrayList<>();
    private Produto selecionado = new Produto();//id 0 = produto novo

    public Produtos() 
    {
        initComponents();
        setTitle("Confeitaria AMR - Cardápio");
        setResizable(false);
        setSize(850, 750);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon(getClass().getResource("/imagens/logo_50.png")).getImage());
        //admin abre esta tela por cima da tela de clientes
        //cliente só tem essa tela
        setDefaultCloseOperation(UsuarioController.souAdmin() ? DISPOSE_ON_CLOSE : EXIT_ON_CLOSE);
        //Só o administrador pode alterar o cardapio
        boolean admin = UsuarioController.souAdmin();
        btnNovo.setVisible(admin);
        btnSalvar.setVisible(admin);
        btnExcluir.setVisible(admin);
        txtNome.setVisible(admin);
        txtCategoria.setVisible(admin);
        txtPreco.setVisible(admin);
        LabelNome.setVisible(admin);
        LabelCategoria.setVisible(admin);
        LabelPreco.setVisible(admin);
        configurarTabela();
        carregar();
    }
    private void configurarTabela() 
    {
        tblProdutos.setModel(modelo);//troca o modelo de exemplo do designer
        tblProdutos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Clickar numa linha preenche o cadastro
        tblProdutos.getSelectionModel().addListSelectionListener(e -> 
        {
            int linha = tblProdutos.getSelectedRow();
            if (!e.getValueIsAdjusting() && linha >= 0) 
            {
                selecionado = lista.get(linha);
                txtNome.setText(selecionado.getNome());
                txtCategoria.setText(selecionado.getCategoria());
                txtPreco.setText(String.format("%.2f", selecionado.getPreco()));
            }
        });
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblProdutos = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        LabelNome = new javax.swing.JLabel();
        LabelCategoria = new javax.swing.JLabel();
        LabelPreco = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtCategoria = new javax.swing.JTextField();
        txtPreco = new javax.swing.JTextField();
        btnNovo = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnCarrinho = new javax.swing.JButton();
        btnPedidos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblProdutos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Produto", "Categoria", "Preço (R$)"
            }
        ));
        jScrollPane1.setViewportView(tblProdutos);

        jLabel4.setFont(new java.awt.Font("Hack", 1, 24)); // NOI18N
        jLabel4.setText("Confeitaria AMR");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/logo_50.png"))); // NOI18N

        LabelNome.setFont(new java.awt.Font("Hack", 1, 15)); // NOI18N
        LabelNome.setText("Nome");

        LabelCategoria.setFont(new java.awt.Font("Hack", 1, 15)); // NOI18N
        LabelCategoria.setText("Categoria");

        LabelPreco.setFont(new java.awt.Font("Hack", 1, 15)); // NOI18N
        LabelPreco.setText("Preço");

        txtNome.addActionListener(this::txtNomeActionPerformed);

        txtCategoria.addActionListener(this::txtCategoriaActionPerformed);

        btnNovo.setText("Novo");
        btnNovo.setToolTipText("");
        btnNovo.addActionListener(this::btnNovoActionPerformed);

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(this::btnExcluirActionPerformed);

        btnCarrinho.setText("Carrinho");
        btnCarrinho.addActionListener(this::btnCarrinhoActionPerformed);

        btnPedidos.setText("Pedidos");
        btnPedidos.addActionListener(this::btnPedidosActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(292, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addGap(288, 288, 288))
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnPedidos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCarrinho))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(LabelNome))
                                    .addGap(25, 25, 25)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(LabelCategoria)))
                                .addComponent(btnNovo))
                            .addGap(25, 25, 25)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(btnSalvar)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnExcluir))
                                .addComponent(LabelPreco)
                                .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel5))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCarrinho)
                    .addComponent(btnPedidos))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelNome)
                    .addComponent(LabelCategoria)
                    .addComponent(LabelPreco))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNovo)
                    .addComponent(btnSalvar)
                    .addComponent(btnExcluir))
                .addContainerGap(117, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeActionPerformed
    txtCategoria.requestFocus();
    }//GEN-LAST:event_txtNomeActionPerformed
    private void txtCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCategoriaActionPerformed
    txtPreco.requestFocus();
    }//GEN-LAST:event_txtCategoriaActionPerformed
    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
    novo();
    }//GEN-LAST:event_btnNovoActionPerformed
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
    salvar();
    }//GEN-LAST:event_btnSalvarActionPerformed
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
    excluir();
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnCarrinhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCarrinhoActionPerformed
    new Carrinho().setVisible(true);
    }//GEN-LAST:event_btnCarrinhoActionPerformed

    private void btnPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPedidosActionPerformed
    new Pedidos().setVisible(true);
    }//GEN-LAST:event_btnPedidosActionPerformed
    private void carregar() 
    {
        try 
        {
            lista = controller.listar();
            modelo.setRowCount(0);
            for (Produto p : lista) 
            {
                modelo.addRow(new Object[]{p.getNome(), p.getCategoria(), String.format("%.2f", p.getPreco())});
            }
        } 
        catch (RuntimeException ex) 
        {
            erro(ex.getMessage());
        }
    }
    private void novo() 
    {
        selecionado = new Produto();
        tblProdutos.clearSelection();
        txtNome.setText("");
        txtCategoria.setText("");
        txtPreco.setText("");
    }
    private void salvar() 
    {
        try 
        {
            selecionado.setNome(txtNome.getText());
            selecionado.setCategoria(txtCategoria.getText());
            //aceita "12,50" e "12.50"
            selecionado.setPreco(Double.parseDouble(txtPreco.getText().trim().replace(',', '.')));
            controller.salvar(selecionado);
            novo();
            carregar();
        } 
        catch (NumberFormatException ex) 
        {
            erro("Preço inválido. Exemplo: 12,50");
        } 
        catch (RuntimeException ex) 
        {
        erro(ex.getMessage());
        }
    }
    private void excluir() 
    {
        if (selecionado.getId() == 0) 
        {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.");
            return;
        }
        try 
        {
            controller.excluir(selecionado.getId());
            novo();
            carregar();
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
        java.awt.EventQueue.invokeLater(() -> new Produtos().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LabelCategoria;
    private javax.swing.JLabel LabelNome;
    private javax.swing.JLabel LabelPreco;
    private javax.swing.JButton btnCarrinho;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPedidos;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblProdutos;
    private javax.swing.JTextField txtCategoria;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPreco;
    // End of variables declaration//GEN-END:variables
}
