package view;

import java.io.FileReader;
import java.util.List;
import javax.swing.JOptionPane;
import service.CantoNoroeste;
import java.util.ArrayList;
import problema.pkgdo.transporte.model.Destino;
import problema.pkgdo.transporte.model.Origem;
import problema.pkgdo.transporte.model.Passo;
import problema.pkgdo.transporte.model.ProblemaTransporte;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author gelis
 */
public class TelaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPrincipal.class.getName());
    private CantoNoroeste cn;
    private int linhaAtual = -1;
    private int colunaAtual = -1;
    private int[] ofertaInicial;
    private int[] demandaInicial;
    private int numOrigens;
    private int numDestinos;

    private List<Passo> passos;
    private int indice = 0;
    private Object[][] dados;
    /**
     * Creates new form TelaPrincipal
     */
    public TelaPrincipal() {
        initComponents();
        jTable2.setRowSelectionAllowed(false);
        jTable2.setColumnSelectionAllowed(false);
        jTable2.setCellSelectionEnabled(false);
        ((javax.swing.table.DefaultTableCellRenderer) jTable2.getDefaultRenderer(Object.class))
    .setHorizontalAlignment(javax.swing.JLabel.CENTER);
        jTable2.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(
        javax.swing.JTable table, Object value,
        boolean isSelected, boolean hasFocus, int row, int column) {
        java.awt.Component c = super.getTableCellRendererComponent(
            table, value, isSelected, hasFocus, row, column);
        
      
        if (row == linhaAtual && column == colunaAtual) {
            c.setBackground(java.awt.Color.YELLOW);
        } else {
           
            if (column == 1) c.setBackground(new java.awt.Color(255, 220, 220));
            else if (column == 2) c.setBackground(new java.awt.Color(220, 255, 220));
            else if (column == 3) c.setBackground(new java.awt.Color(220, 220, 255));
            else c.setBackground(java.awt.Color.WHITE);
        }

        return c;
    }
});
        jTable2.setRowHeight(30);
        jTable2.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
        BtnProx.setBackground(new java.awt.Color(100, 149, 237));
        BtnProx.setPreferredSize(new java.awt.Dimension(120, 40));
        BtnVoltar.setPreferredSize(new java.awt.Dimension(120, 40));
        BtnProx.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
        BtnVoltar.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
        BtnProx.setFocusPainted(false);
        BtnVoltar.setFocusPainted(false);
        BtnProx.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 20, 10, 20));
        BtnVoltar.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 20, 10, 20));
        jTable2.setShowGrid(true);
        jTable2.setGridColor(java.awt.Color.BLACK);
        lerCSV();
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
        mostrarCustoSelecionado();
    }
});
    }
    
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BtnProx = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        BtnVoltar = new javax.swing.JButton();
        lblCusto = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        BtnProx.setText("Próximo");
        BtnProx.addActionListener(this::BtnProxActionPerformed);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(jTable2);

        BtnVoltar.setText("Voltar");
        BtnVoltar.addActionListener(this::BtnVoltarActionPerformed);

        lblCusto.setText("Custo: 0");

        lblInfo.setText("Clique em uma célula para ver o custo");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(145, 145, 145)
                .addComponent(BtnVoltar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BtnProx)
                .addGap(148, 148, 148))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 603, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(274, 274, 274)
                                .addComponent(lblCusto))
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(lblInfo)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnProx))
                .addGap(21, 21, 21)
                .addComponent(lblInfo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addComponent(lblCusto)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnProxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnProxActionPerformed
        // TODO add your handling code her:
      if (indice < passos.size()) {
          
        Passo p = passos.get(indice);
        dados[p.getI()][p.getJ() + 1] = p.getValor();
        linhaAtual = p.getI();
        colunaAtual = p.getJ() + 1;
        indice++;
    
    atualizarOfertas();

    atualizarTabela();
    lblCusto.setText("Custo: " + calcularCustoTotal());

} else {
    JOptionPane.showMessageDialog(this, "Fim da solução!");
}
    }//GEN-LAST:event_BtnProxActionPerformed

    private void BtnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVoltarActionPerformed
       
        if (indice > 0) {

        indice--;

       
        for (int i = 0; i < numOrigens; i++) {
        for (int j = 1; j <= numDestinos; j++) {
            dados[i][j] = "";
        }
    }


        for (int k = 0; k < indice; k++) {
            Passo p = passos.get(k);
            dados[p.getI()][p.getJ() + 1] = p.getValor();
        }

       
        if (indice > 0) {
            Passo ultimo = passos.get(indice - 1);
            linhaAtual = ultimo.getI();
            colunaAtual = ultimo.getJ() + 1;
        } else {
            linhaAtual = -1;
            colunaAtual = -1;
        }

       
        atualizarOfertas();

        
       atualizarTabela();

        
        lblCusto.setText("Custo: " + calcularCustoTotal());

    } else {
        JOptionPane.showMessageDialog(this, "Já está no início!");
    }
    }//GEN-LAST:event_BtnVoltarActionPerformed

    /**
     * @param args the command line arguments
     */
    private int calcularCustoTotal() {
    int total = 0;
    int[][] custos = cn.getProblema().getCustos();

    for (int k = 0; k < indice; k++) {
        Passo p = passos.get(k);
        total += p.getValor() * custos[p.getI()][p.getJ()];
    }

    return total;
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
        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
    private void atualizarOfertas() {
         for (int i = 0; i < numOrigens; i++) {
        int oferta = ofertaInicial[i];

        for (int k = 0; k < indice; k++) {
            Passo p = passos.get(k);
            if (p.getI() == i) {
                oferta -= p.getValor();
            }
        }

        dados[i][numDestinos + 1] = oferta;
    }
    }
    private void lerCSV() {
       try (java.io.BufferedReader br = new java.io.BufferedReader(
            new FileReader(System.getProperty("user.dir") + "/dados.csv"))) {

        List<String[]> linhas = new ArrayList<>();
        String linha;

        while ((linha = br.readLine()) != null) {
            linhas.add(linha.split(";"));
        }

        numOrigens = linhas.size() - 2;
        numDestinos = linhas.get(0).length - 2;

        int[][] custos = new int[numOrigens][numDestinos];
        ofertaInicial = new int[numOrigens];
        demandaInicial = new int[numDestinos];

        for (int i = 0; i < numOrigens; i++) {
            String[] partes = linhas.get(i + 1);

            for (int j = 0; j < numDestinos; j++) {
                custos[i][j] = Integer.parseInt(partes[j + 1].trim());
            }

            ofertaInicial[i] = Integer.parseInt(partes[numDestinos + 1].trim());
        }

        String[] partesDemanda = linhas.get(numOrigens + 1);

        for (int j = 0; j < numDestinos; j++) {
            demandaInicial[j] = Integer.parseInt(partesDemanda[j + 1].trim());
        }

        aplicarDados(custos, ofertaInicial, demandaInicial);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Erro ao ler CSV!");
        e.printStackTrace();
    }
     
    }

    private void aplicarDados(int[][] custos, int[] oferta, int[] demanda) {
      
    dados = new Object[numOrigens + 1][numDestinos + 2];

    for (int i = 0; i < numOrigens; i++) {
        dados[i][0] = "Fábrica " + (i + 1);
        for (int j = 0; j < numDestinos; j++) {
            dados[i][j + 1] = "";
        }
        dados[i][numDestinos + 1] = oferta[i];
    }

    dados[numOrigens][0] = "Demanda";
    for (int j = 0; j < numDestinos; j++) {
        dados[numOrigens][j + 1] = demanda[j];
    }
    dados[numOrigens][numDestinos + 1] = ""; 

    
    String[] colunas = new String[numDestinos + 2];
    colunas[0] = "";
    for (int j = 0; j < numDestinos; j++) colunas[j + 1] = "Distribuidor " + (j + 1);
    colunas[numDestinos + 1] = "Oferta";

    jTable2.setModel(new javax.swing.table.DefaultTableModel(dados, colunas));

   
    Origem[] origens = new Origem[numOrigens];
    for (int i = 0; i < numOrigens; i++) origens[i] = new Origem("F" + (i + 1), oferta[i]);
    
    Destino[] destinos = new Destino[numDestinos];
    for (int j = 0; j < numDestinos; j++) destinos[j] = new Destino("D" + (j + 1), demanda[j]);

    ProblemaTransporte p = new ProblemaTransporte(custos, origens, destinos);
    cn = new CantoNoroeste(p);
    cn.calcular();
    passos = cn.getPassos();
    indice = 0;
     
}
    private void atualizarProblemaComTabela() {
    try {
        int[][] custos = cn.getProblema().getCustos();

       
        for (int i = 0; i < numOrigens; i++) {
            for (int j = 0; j < numDestinos; j++) {

                String valor = jTable2.getValueAt(i, j + 1).toString().trim();

                if (valor.isEmpty()) {
                    throw new Exception("Campo vazio");
                }

                custos[i][j] = Integer.parseInt(valor);
            }

            String ofertaStr = jTable2.getValueAt(i, numDestinos + 1).toString().trim();

            if (ofertaStr.isEmpty()) {
                throw new Exception("Oferta vazia");
            }

            cn.getProblema().getOrigens()[i].setOferta(
                Integer.parseInt(ofertaStr)
            );
        }

       
        for (int j = 0; j < numDestinos; j++) {

            String demandaStr = jTable2.getValueAt(numOrigens, j + 1).toString().trim();

            if (demandaStr.isEmpty()) {
                throw new Exception("Demanda vazia");
            }

            cn.getProblema().getDestinos()[j].setDemanda(
                Integer.parseInt(demandaStr)
            );
        }

        cn.calcular();
        passos = cn.getPassos();
        indice = 0;
        ofertaInicial = new int[numOrigens];

        for (int i = 0; i < numOrigens; i++) {
            ofertaInicial[i] = cn.getProblema().getOrigens()[i].getOferta();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Preencha TODOS os campos com números!");
    }
}
private void atualizarTabela() {
    String[] colunas = new String[numDestinos + 2];
    colunas[0] = "";

    for (int j = 0; j < numDestinos; j++) {
        colunas[j + 1] = "Distribuidor " + (j + 1);
    }

    colunas[numDestinos + 1] = "Oferta";

    jTable2.setModel(new javax.swing.table.DefaultTableModel(dados, colunas));
    
}
private void mostrarCustoSelecionado() {
    int row = jTable2.getSelectedRow();
    int col = jTable2.getSelectedColumn();

    if (row >= 0 && row < numOrigens && col > 0 && col <= numDestinos) {

        int custo = cn.getProblema().getCustos()[row][col - 1];

        lblInfo.setText(
            "Custo (F" + (row + 1) + " → D" + col + "): " + custo
        );

    } else {
        lblInfo.setText("Selecione uma célula válida");
    }
}    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnProx;
    private javax.swing.JButton BtnVoltar;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblCusto;
    private javax.swing.JLabel lblInfo;
    // End of variables declaration//GEN-END:variables

}