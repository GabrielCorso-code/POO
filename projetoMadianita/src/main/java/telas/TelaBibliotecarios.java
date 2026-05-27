package telas;

import classes.Bibliotecario;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class TelaBibliotecarios extends javax.swing.JFrame {
    final ArrayList<Bibliotecario> listaBibliotecarios = TelaInicial.listaBibliotecarios;

    public TelaBibliotecarios() {
        initComponents();
        imprimirTodos();
        setLocationRelativeTo(null);
    }

    public void imprimirTodos() {
        taSaida.setText("Bibliotecarios cadastrados:");
        for (Bibliotecario b : listaBibliotecarios) {
            taSaida.append("\n\n" + b.toString());
        }
    }

    public Bibliotecario buscarPorCodigo(int codigo) {
        for (Bibliotecario b : listaBibliotecarios) {
            if (b.getCodigoInterno() == codigo) {
                return b;
            }
        }
        return null;
    }

    public ArrayList<String> lerTelefones() {
        ArrayList<String> telefones = new ArrayList();
        int quantidade = Integer.parseInt(JOptionPane.showInputDialog("Quantidade de telefones:"));
        for (int i = 0; i < quantidade; i++) {
            telefones.add(JOptionPane.showInputDialog("Telefone " + (i + 1) + ":"));
        }
        return telefones;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        btnInserir = new javax.swing.JButton();
        btnAlterar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        btnFechar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        taSaida = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Bibliotecarios");

        btnInserir.setText("Inserir");
        btnInserir.addActionListener(this::btnInserirActionPerformed);
        btnAlterar.setText("Alterar");
        btnAlterar.addActionListener(this::btnAlterarActionPerformed);
        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(this::btnExcluirActionPerformed);
        btnListar.setText("Listar");
        btnListar.addActionListener(this::btnListarActionPerformed);
        btnFechar.setText("Fechar");
        btnFechar.addActionListener(this::btnFecharActionPerformed);

        taSaida.setColumns(20);
        taSaida.setRows(5);
        jScrollPane1.setViewportView(taSaida);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnInserir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAlterar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnExcluir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnListar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnFechar)
                        .addGap(0, 70, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnInserir)
                    .addComponent(btnAlterar)
                    .addComponent(btnExcluir)
                    .addComponent(btnListar)
                    .addComponent(btnFechar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents                        

    private void btnInserirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserirActionPerformed
        try {
            int codigo = Integer.parseInt(JOptionPane.showInputDialog("Codigo interno:"));
            String nome = JOptionPane.showInputDialog("Nome completo:");
            if (buscarPorCodigo(codigo) != null) {
                JOptionPane.showMessageDialog(this, "Ja existe bibliotecario com este codigo.");
                return;
            }
            if (nome == null || nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome completo e obrigatorio.");
                return;
            }
            ArrayList<String> telefones = lerTelefones();
            String crb = JOptionPane.showInputDialog("CRB:");
            String area = JOptionPane.showInputDialog("Area de atuacao:");
            if (crb == null || crb.isEmpty() || area == null || area.isEmpty()) {
                JOptionPane.showMessageDialog(this, "CRB e area de atuacao sao obrigatorios.");
                return;
            }
            listaBibliotecarios.add(new Bibliotecario(codigo, nome, telefones, crb, area));
            imprimirTodos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao inserir bibliotecario.");
        }
    }//GEN-LAST:event_btnInserirActionPerformed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        try {
            int codigo = Integer.parseInt(JOptionPane.showInputDialog("Codigo do bibliotecario para alterar:"));
            Bibliotecario b = buscarPorCodigo(codigo);
            if (b == null) {
                JOptionPane.showMessageDialog(this, "Bibliotecario nao encontrado.");
            } else {
                b.setNomeCompleto(JOptionPane.showInputDialog("Nome completo:", b.getNomeCompleto()));
                b.setTelefones(lerTelefones());
                b.setCrb(JOptionPane.showInputDialog("CRB:", b.getCrb()));
                b.setAreaAtuacao(JOptionPane.showInputDialog("Area de atuacao:", b.getAreaAtuacao()));
                imprimirTodos();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar bibliotecario.");
        }
    }//GEN-LAST:event_btnAlterarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        try {
            int codigo = Integer.parseInt(JOptionPane.showInputDialog("Codigo do bibliotecario para excluir:"));
            Bibliotecario b = buscarPorCodigo(codigo);
            if (b == null) {
                JOptionPane.showMessageDialog(this, "Bibliotecario nao encontrado.");
            } else {
                listaBibliotecarios.remove(b);
                imprimirTodos();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir bibliotecario.");
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarActionPerformed
        imprimirTodos();
    }//GEN-LAST:event_btnListarActionPerformed

    private void btnFecharActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFecharActionPerformed
        dispose();
    }//GEN-LAST:event_btnFecharActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TelaBibliotecarios().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnFechar;
    private javax.swing.JButton btnInserir;
    private javax.swing.JButton btnListar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea taSaida;
    // End of variables declaration//GEN-END:variables                   
}
