/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package confeitaria.view;

import confeitaria.controller.RelatorioController;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.Map;
import javax.swing.JPanel;
import javax.swing.SwingWorker;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
/**
 *
 * @author vector
 */
public class Graficos extends javax.swing.JFrame 
{ 
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Graficos.class.getName());
    private final RelatorioController controller = new RelatorioController();
    private final javax.swing.Timer timer = new javax.swing.Timer(5000, e -> atualizar());

    public Graficos() 
    {
        initComponents();
        setTitle("Confeitaria AMR - Gráficos");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);//fecha a janela
        setResizable(false);
        setSize(850, 750);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon(getClass().getResource("/imagens/logo_50.png")).getImage());
        Dimension tamanho = new Dimension(400, 400);
        for (JPanel painel : new JPanel[]{pnlPizza, pnlColunas}) 
        {
            painel.setLayout(new BorderLayout());
            painel.setPreferredSize(tamanho);
            painel.setMinimumSize(tamanho);
            painel.setMaximumSize(tamanho);
        }
        //o temporizador roda só enquanto esta janela estiver aberta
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
        atualizar();//primeira carga imediata; as próximas vêm do temporizador
    }
    //Busca os dados fora da thread da tela e redesenha os dois gráficos
    private void atualizar() 
    {
        new SwingWorker<List<Map<String, Integer>>, Void>() 
        {
            @Override
            protected List<Map<String, Integer>> doInBackground() 
            {
                //só conta pedidos com status ENTREGUE
                return List.of(controller.vendidosPorCategoria(), controller.vendidosPorProduto());
            }
            @Override
            protected void done() 
            {
                try 
                {
                    List<Map<String, Integer>> dados = get();
                    mostrar(pnlPizza, criarPizza("Unidades vendidas por categoria", dados.get(0)));
                    mostrar(pnlColunas, criarColunas("Top 5 produtos mais vendidos", "Produto", "Unidades", dados.get(1)));
                } 
                catch (Exception ex) 
                {
                    timer.stop();//não repete o erro a cada 5 segundos
                    Throwable causa = ex.getCause() != null ? ex.getCause() : ex;
                    JOptionPane.showMessageDialog(Graficos.this, causa.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    } 
    //Troca o gráfico que está no painel pelo novo
    private void mostrar(JPanel painel, ChartPanel grafico) 
    {
        painel.removeAll();
        painel.add(grafico, BorderLayout.CENTER);
        painel.revalidate();
        painel.repaint();
    }
    //Gráfico de pizza a partir de um Map "nome -> quantidade"
    private ChartPanel criarPizza(String titulo, Map<String, Integer> dados) 
    {
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        for (Map.Entry<String, Integer> linha : dados.entrySet()) 
        {
            dataset.setValue(linha.getKey(), linha.getValue());
        }
        JFreeChart grafico = ChartFactory.createPieChart(titulo, dataset, true, true, false);
        //0 = nome, 1 = quantidade e 2 = porcentagem
        PiePlot<?> pizza = (PiePlot<?>) grafico.getPlot();
        pizza.setLabelGenerator(new StandardPieSectionLabelGenerator("{0}: {1} ({2})"));
        ChartPanel chartPanel = new ChartPanel(grafico);
        chartPanel.setPreferredSize(new Dimension(400, 400));
        return chartPanel;
    }
    //Grafico de colunas a partir de um Map "nome -> quantidade"
    private ChartPanel criarColunas(String titulo, String eixoX, String eixoY, Map<String, Integer> dados) 
    {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<String, Integer> linha : dados.entrySet()) 
        {
            //setValue(valor, série, categoria): uma série só, cada coluna é uma categoria
            dataset.setValue(linha.getValue(), eixoY, linha.getKey());
        }
        JFreeChart grafico = ChartFactory.createBarChart(titulo, eixoX, eixoY, dataset,
                PlotOrientation.VERTICAL, false, true, false);//VERTICAL = colunas, sem legenda
        //Eixo Y só com numeros inteiros
        CategoryPlot plot = grafico.getCategoryPlot();
        ((NumberAxis) plot.getRangeAxis()).setStandardTickUnits(NumberAxis.createIntegerTickUnits());
        ChartPanel chartPanel = new ChartPanel(grafico);
        chartPanel.setPreferredSize(new Dimension(400, 400));
        return chartPanel;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        pnlPizza = new javax.swing.JPanel();
        pnlColunas = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel4.setFont(new java.awt.Font("Hack", 1, 24)); // NOI18N
        jLabel4.setText("Confeitaria AMR");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/logo_50.png"))); // NOI18N

        pnlPizza.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout pnlPizzaLayout = new javax.swing.GroupLayout(pnlPizza);
        pnlPizza.setLayout(pnlPizzaLayout);
        pnlPizzaLayout.setHorizontalGroup(
            pnlPizzaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 412, Short.MAX_VALUE)
        );
        pnlPizzaLayout.setVerticalGroup(
            pnlPizzaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 398, Short.MAX_VALUE)
        );

        pnlColunas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout pnlColunasLayout = new javax.swing.GroupLayout(pnlColunas);
        pnlColunas.setLayout(pnlColunasLayout);
        pnlColunasLayout.setHorizontalGroup(
            pnlColunasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 398, Short.MAX_VALUE)
        );
        pnlColunasLayout.setVerticalGroup(
            pnlColunasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 398, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(292, 292, 292)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(294, 294, 294))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(pnlPizza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pnlColunas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5))
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlColunas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlPizza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(250, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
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
        java.awt.EventQueue.invokeLater(() -> new Graficos().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel pnlColunas;
    private javax.swing.JPanel pnlPizza;
    // End of variables declaration//GEN-END:variables
}
