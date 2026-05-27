package telas;

import classes.Autor;
import classes.Obra;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class TelaObras extends javax.swing.JFrame {
    final ArrayList<Obra> listaObras = TelaInicial.listaObras;
    final ArrayList<Autor> listaAutores = TelaInicial.listaAutores;

    public TelaObras() {
        initComponents();
        imprimirTodos();
        setLocationRelativeTo(null);
    }

    public void imprimirTodos() {
        taSaida.setText("Obras cadastradas:");
        for (Obra o : listaObras) {
            taSaida.append("\n\n" + o.toString());
        }
    }

    public Obra buscarPorIsbn(String isbn) {
        for (Obra o : listaObras) {
            if (o.getIsbn().equalsIgnoreCase(isbn)) {
                return o;
            }
        }
        return null;
    }

    public Autor buscarAutor(String nome, String nacionalidade) {
        for (Autor a : listaAutores) {
            if (a.getNome().equalsIgnoreCase(nome) && a.getNacionalidade().equalsIgnoreCase(nacionalidade)) {
                return a;
            }
        }
        return null;
    }

    public ArrayList<Autor> lerAutores() {
        ArrayList<Autor> autoresDaObra = new ArrayList();
        int quantidade = Integer.parseInt(JOptionPane.showInputDialog("Quantidade de autores:"));
        for (int i = 0; i < quantidade; i++) {
            String nome = JOptionPane.showInputDialog("Nome do autor " + (i + 1) + ":");
            String nacionalidade = JOptionPane.showInputDialog("Nacionalidade do autor " + (i + 1) + ":");
            Autor autor = buscarAutor(nome, nacionalidade);
            if (autor == null) {
                autor = new Autor(nome, nacionalidade);
                listaAutores.add(autor);
            }
            autoresDaObra.add(autor);
        }
        return autoresDaObra;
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
        setTitle("Cadastro de Obras");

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
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents                        

    private void btnInserirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserirActionPerformed
        try {
            String titulo = JOptionPane.showInputDialog("Titulo:");
            String isbn = JOptionPane.showInputDialog("ISBN:");
            if (buscarPorIsbn(isbn) != null) {
                JOptionPane.showMessageDialog(this, "Ja existe obra com este ISBN.");
                return;
            }
            if (titulo == null || titulo.isEmpty() || isbn == null || isbn.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Titulo e ISBN sao obrigatorios.");
                return;
            }
            int ano = Integer.parseInt(JOptionPane.showInputDialog("Ano de publicacao:"));
            String editora = JOptionPane.showInputDialog("Editora:");
            if (editora == null || editora.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Editora e obrigatoria.");
                return;
            }
            ArrayList<Autor> autores = lerAutores();
            listaObras.add(new Obra(titulo, isbn, ano, editora, autores));
            imprimirTodos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao inserir obra.");
        }
    }//GEN-LAST:event_btnInserirActionPerformed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        try {
            String isbn = JOptionPane.showInputDialog("ISBN da obra para alterar:");
            Obra o = buscarPorIsbn(isbn);
            if (o == null) {
                JOptionPane.showMessageDialog(this, "Obra nao encontrada.");
            } else {
                o.setTitulo(JOptionPane.showInputDialog("Titulo:", o.getTitulo()));
                o.setAnoPublicacao(Integer.parseInt(JOptionPane.showInputDialog("Ano:", o.getAnoPublicacao())));
                o.setEditora(JOptionPane.showInputDialog("Editora:", o.getEditora()));
                o.setAutores(lerAutores());
                imprimirTodos();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar obra.");
        }
    }//GEN-LAST:event_btnAlterarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        try {
            String isbn = JOptionPane.showInputDialog("ISBN da obra para excluir:");
            Obra o = buscarPorIsbn(isbn);
            if (o == null) {
                JOptionPane.showMessageDialog(this, "Obra nao encontrada.");
            } else {
                listaObras.remove(o);
                imprimirTodos();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir obra.");
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarActionPerformed
        imprimirTodos();
    }//GEN-LAST:event_btnListarActionPerformed

    private void btnFecharActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFecharActionPerformed
        dispose();
    }//GEN-LAST:event_btnFecharActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TelaObras().setVisible(true));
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
