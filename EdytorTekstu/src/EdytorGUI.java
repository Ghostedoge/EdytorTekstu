import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

public class EdytorGUI extends javax.swing.JFrame {

    public EdytorGUI() {
        initComponents();
        inicjalizujDane();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        comboFont = new javax.swing.JComboBox<>();
        comboSize = new javax.swing.JComboBox<>();
        btnItalic = new javax.swing.JToggleButton();
        jLabel1 = new javax.swing.JLabel();
        panelKolorTekstu = new javax.swing.JPanel();
        panelKolorTla = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        checkWrap = new javax.swing.JCheckBox();
        btnKopiuj = new javax.swing.JButton();
        btnWytnij = new javax.swing.JButton();
        btnWklej = new javax.swing.JButton();
        btnBold = new javax.swing.JToggleButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        textArea = new javax.swing.JTextArea();
        labelZnakow = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        menuOtworz = new javax.swing.JMenuItem();
        menuZapisz = new javax.swing.JMenuItem();
        menuZakoncz = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));

        jPanel1.setBackground(new java.awt.Color(238, 238, 238));

        comboFont.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboFont.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboFontActionPerformed(evt);
            }
        });

        comboSize.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnItalic.setFont(new java.awt.Font("Noto Serif", 2, 12)); // NOI18N
        btnItalic.setText("I");

        jLabel1.setText("Kolor czconki:");

        panelKolorTekstu.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout panelKolorTekstuLayout = new javax.swing.GroupLayout(panelKolorTekstu);
        panelKolorTekstu.setLayout(panelKolorTekstuLayout);
        panelKolorTekstuLayout.setHorizontalGroup(
            panelKolorTekstuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 25, Short.MAX_VALUE)
        );
        panelKolorTekstuLayout.setVerticalGroup(
            panelKolorTekstuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 25, Short.MAX_VALUE)
        );

        panelKolorTla.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panelKolorTlaLayout = new javax.swing.GroupLayout(panelKolorTla);
        panelKolorTla.setLayout(panelKolorTlaLayout);
        panelKolorTlaLayout.setHorizontalGroup(
            panelKolorTlaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 25, Short.MAX_VALUE)
        );
        panelKolorTlaLayout.setVerticalGroup(
            panelKolorTlaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 25, Short.MAX_VALUE)
        );

        jLabel2.setText("Kolor tła:");

        checkWrap.setBackground(new java.awt.Color(238, 238, 238));
        checkWrap.setText("Zawijaj tekst");

        btnKopiuj.setText("Kopiuj");

        btnWytnij.setText("Wytnij");

        btnWklej.setText("Wklej");

        btnBold.setFont(new java.awt.Font("Noto Serif", 1, 12)); // NOI18N
        btnBold.setText("B");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(comboFont, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboSize, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBold)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnItalic)
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelKolorTekstu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelKolorTla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(95, 95, 95)
                .addComponent(checkWrap)
                .addGap(18, 18, 18)
                .addComponent(btnKopiuj)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnWytnij)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnWklej)
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(checkWrap)
                            .addComponent(btnKopiuj)
                            .addComponent(btnWytnij)
                            .addComponent(btnWklej))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(panelKolorTla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(comboFont, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(comboSize, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnItalic)
                                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2)
                                .addComponent(btnBold))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(panelKolorTekstu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(7, 7, 7))))
        );

        textArea.setColumns(20);
        textArea.setRows(5);
        jScrollPane1.setViewportView(textArea);

        labelZnakow.setText("Znaków: 0");

        jMenu1.setText("Plik");

        menuOtworz.setText("Otwórz");
        menuOtworz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuOtworzActionPerformed(evt);
            }
        });
        jMenu1.add(menuOtworz);

        menuZapisz.setText("Zapisz");
        jMenu1.add(menuZapisz);

        menuZakoncz.setText("Zakończ");
        jMenu1.add(menuZakoncz);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(labelZnakow)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 433, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelZnakow)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void inicjalizujDane() {
    // Czcionki systemowe
    GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
    String[] fonts = ge.getAvailableFontFamilyNames();
    comboFont.setModel(new DefaultComboBoxModel<>(fonts));

    // Rozmiary czcionek
    String[] sizes = {"8", "10", "12", "14", "16", "18", "20", "24", "28", "32"};
    comboSize.setModel(new DefaultComboBoxModel<>(sizes));
    comboSize.setSelectedItem("12");

    // Ustawienia koloru domyślnego
    panelKolorTekstu.setBackground(Color.BLACK);
    panelKolorTla.setBackground(Color.WHITE);
    textArea.setForeground(Color.BLACK);
    textArea.setBackground(Color.WHITE);

    // Checkbox zawijania
    checkWrap.setSelected(false);
    textArea.setLineWrap(false);
    textArea.setWrapStyleWord(true);

    // Dodanie akcji
    dodajAkcje();
    
    textArea.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
    public void update() {
        int liczbaZnakow = textArea.getText().length();
        labelZnakow.setText("Znaków: " + liczbaZnakow);
    }

    @Override
    public void insertUpdate(javax.swing.event.DocumentEvent e) {
        update();
    }

    @Override
    public void removeUpdate(javax.swing.event.DocumentEvent e) {
        update();
    }

    @Override
    public void changedUpdate(javax.swing.event.DocumentEvent e) {
        update();
    }
});

}
private void dodajAkcje() {

    // ====== MENU ======
    menuOtworz.addActionListener(e -> otworzPlik());
    menuZapisz.addActionListener(e -> zapiszPlik());
    menuZakoncz.addActionListener(e -> System.exit(0));

    // ====== Formatowanie ======
    comboFont.addActionListener(e -> ustawCzcionke());
    comboSize.addActionListener(e -> ustawCzcionke());
    btnBold.addActionListener(e -> ustawCzcionke());
    btnItalic.addActionListener(e -> ustawCzcionke());

    // ====== Kolory ======
    panelKolorTekstu.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent e) {
            Color nowy = JColorChooser.showDialog(null, "Wybierz kolor czcionki", panelKolorTekstu.getBackground());
            if (nowy != null) {
                panelKolorTekstu.setBackground(nowy);
                textArea.setForeground(nowy);
            }
        }
    });

    panelKolorTla.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent e) {
            Color nowy = JColorChooser.showDialog(null, "Wybierz kolor tła", panelKolorTla.getBackground());
            if (nowy != null) {
                panelKolorTla.setBackground(nowy);
                textArea.setBackground(nowy);
            }
        }
    });

    // ====== Zawijanie tekstu ======
    checkWrap.addActionListener(e -> textArea.setLineWrap(checkWrap.isSelected()));

    // ====== Kopiuj / Wytnij / Wklej ======
    btnKopiuj.addActionListener(e -> textArea.copy());
    btnWytnij.addActionListener(e -> textArea.cut());
    btnWklej.addActionListener(e -> textArea.paste());
}
private void ustawCzcionke() {
    String fontName = (String) comboFont.getSelectedItem();
    int fontSize = Integer.parseInt((String) comboSize.getSelectedItem());
    int fontStyle = Font.PLAIN;
    if (btnBold.isSelected()) fontStyle |= Font.BOLD;
    if (btnItalic.isSelected()) fontStyle |= Font.ITALIC;
    textArea.setFont(new Font(fontName, fontStyle, fontSize));
}

private void otworzPlik() {
    JFileChooser fc = new JFileChooser();
    if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
        File plik = fc.getSelectedFile();
        try (BufferedReader br = new BufferedReader(new FileReader(plik))) {
            textArea.read(br, null);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Błąd przy otwieraniu pliku", "Błąd", JOptionPane.ERROR_MESSAGE);
        }
    }
}

private void zapiszPlik() {
    JFileChooser fc = new JFileChooser();
    if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
        File plik = fc.getSelectedFile();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(plik))) {
            textArea.write(bw);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Błąd przy zapisie pliku", "Błąd", JOptionPane.ERROR_MESSAGE);
        }
    }
}


    private void menuOtworzActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuOtworzActionPerformed

    }//GEN-LAST:event_menuOtworzActionPerformed

    private void comboFontActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboFontActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboFontActionPerformed

    /**
     * @param args the command line arguments
     */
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(EdytorGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EdytorGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EdytorGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EdytorGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EdytorGUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton btnBold;
    private javax.swing.JToggleButton btnItalic;
    private javax.swing.JButton btnKopiuj;
    private javax.swing.JButton btnWklej;
    private javax.swing.JButton btnWytnij;
    private javax.swing.JCheckBox checkWrap;
    private javax.swing.JComboBox<String> comboFont;
    private javax.swing.JComboBox<String> comboSize;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelZnakow;
    private javax.swing.JMenuItem menuOtworz;
    private javax.swing.JMenuItem menuZakoncz;
    private javax.swing.JMenuItem menuZapisz;
    private javax.swing.JPanel panelKolorTekstu;
    private javax.swing.JPanel panelKolorTla;
    private javax.swing.JTextArea textArea;
    // End of variables declaration//GEN-END:variables
}
