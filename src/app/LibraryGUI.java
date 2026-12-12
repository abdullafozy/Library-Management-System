/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package app;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class LibraryGUI extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger
            = java.util.logging.Logger.getLogger(LibraryGUI.class.getName());

    // Header Components
    private JLabel titleLabel;
    private JPanel headerPanel;

    // Main Content Panels
    private JPanel contentPanel;
    private JPanel leftPanel;
    private JPanel formPanel;
    private JPanel listPanel;

    // Book Form Labels
    private JLabel idLabel;
    private JLabel titleFieldLabel;
    private JLabel authorLabel;
    private JLabel isbnLabel;

    // Book Form TextFields
    private JTextField idField;
    private JTextField titleField;
    private JTextField authorField;
    private JTextField isbnField;

    // Button
    private JButton addBookButton;

    public LibraryGUI() {
        initComponents();

        // JFrame Settings
        getContentPane().setLayout(new BorderLayout());
        setTitle("Library Management System");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create Panels
        headerPanel = new JPanel();
        headerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        contentPanel = new JPanel(new BorderLayout(15, 15));
        contentPanel.setBorder(new EmptyBorder(10, 15, 15, 15));

        leftPanel = new JPanel(new BorderLayout());
        formPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        formPanel.setBorder(new EmptyBorder(5, 5, 5, 5));

        listPanel = new JPanel(new BorderLayout());

        // Header
        titleLabel = new JLabel("Library Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerPanel.add(titleLabel);

        // Add Panels to JFrame
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);

        // Add Left & Right Panels
        leftPanel.add(formPanel, BorderLayout.NORTH);
        contentPanel.add(leftPanel, BorderLayout.WEST);
        contentPanel.add(listPanel, BorderLayout.CENTER);

        // Create Labels
        idLabel = new JLabel("Book ID:");
        titleFieldLabel = new JLabel("Title:");
        authorLabel = new JLabel("Author:");
        isbnLabel = new JLabel("ISBN:");

        // Create TextFields with reasonable width
        idField = new JTextField(15);
        titleField = new JTextField(15);
        authorField = new JTextField(15);
        isbnField = new JTextField(15);

        // Create Button
        addBookButton = new JButton("Add Book");

        // Add Components to Form Panel
        formPanel.add(idLabel);
        formPanel.add(idField);

        formPanel.add(titleFieldLabel);
        formPanel.add(titleField);

        formPanel.add(authorLabel);
        formPanel.add(authorField);

        formPanel.add(isbnLabel);
        formPanel.add(isbnField);

        formPanel.add(new JLabel(""));
        formPanel.add(addBookButton);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    

                           

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info
                    : javax.swing.UIManager.getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException
                | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(
                () -> new LibraryGUI().setVisible(true)
        );
    }

                       
}

        

        
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

