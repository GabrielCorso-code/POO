package telas;

import classes.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class TelaInicial extends javax.swing.JFrame {
    public static final ArrayList<Bibliotecario> listaBibliotecarios = new ArrayList();
    public static final ArrayList<Obra> listaObras = new ArrayList();
    public static final ArrayList<Autor> listaAutores = new ArrayList();

    public TelaInicial() {
        initComponents();
        inserirDiretoNoCodigo();
    }

    public void inserirDiretoNoCodigo() {
        if (!listaBibliotecarios.isEmpty() || !listaObras.isEmpty()) {
            return;
        }

        ArrayList<String> telefones = new ArrayList();
        telefones.add("(44) 99999-1111");
        listaBibliotecarios.add(new Bibliotecario(1, "Ana Maria Souza", telefones, "CRB-1234", "Acervo geral"));

        ArrayList<Autor> autores = new ArrayList();
        Autor autor = new Autor("Machado de Assis", "Brasileira");
        listaAutores.add(autor);
        autores.add(autor);
        listaObras.add(new Obra("Dom Casmurro", "9788535910663", 1899, "Editora Exemplo", autores));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        btnBibliotecarios = new javax.swing.JButton();
        btnObras = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        lblTitulo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Biblioteca Comunitaria");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTitulo.setText("Sistema de Biblioteca Comunitaria");

        btnBibliotecarios.setText("Gerenciar Bibliotecarios");
        btnBibliotecarios.addActionListener(this::btnBibliotecariosActionPerformed);

        btnObras.setText("Gerenciar Obras");
        btnObras.addActionListener(this::btnObrasActionPerformed);

        btnSair.setText("Sair");
        btnSair.addActionListener(this::btnSairActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblTitulo)
                    .addComponent(btnBibliotecarios, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                    .addComponent(btnObras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblTitulo)
                .addGap(30, 30, 30)
                .addComponent(btnBibliotecarios)
                .addGap(18, 18, 18)
                .addComponent(btnObras)
                .addGap(18, 18, 18)
                .addComponent(btnSair)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents                        

    private void btnBibliotecariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBibliotecariosActionPerformed
        new TelaBibliotecarios().setVisible(true);
    }//GEN-LAST:event_btnBibliotecariosActionPerformed

    private void btnObrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnObrasActionPerformed
        new TelaObras().setVisible(true);
    }//GEN-LAST:event_btnObrasActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSairActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TelaInicial().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBibliotecarios;
    private javax.swing.JButton btnObras;
    private javax.swing.JButton btnSair;
    private javax.swing.JLabel lblTitulo;
    // End of variables declaration//GEN-END:variables                   
}
