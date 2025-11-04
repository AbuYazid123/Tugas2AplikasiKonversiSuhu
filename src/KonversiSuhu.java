public class KonversiSuhu extends javax.swing.JFrame {
    public KonversiSuhu() {
        initComponents();
        
        angka.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            char c = evt.getKeyChar();
            if (!Character.isDigit(c) && c != '.' && c != '-') {
                evt.consume(); // blokir karakter non-numerik
            }
        }
    });
        
    angka.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
    public void insertUpdate(javax.swing.event.DocumentEvent e) { konversiOtomatis(); }
    public void removeUpdate(javax.swing.event.DocumentEvent e) { konversiOtomatis(); }
    public void changedUpdate(javax.swing.event.DocumentEvent e) { konversiOtomatis(); }
});
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        groupKonversi = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        angka = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        Hasil = new javax.swing.JLabel();
        konversi = new javax.swing.JButton();
        keluar = new javax.swing.JButton();
        cToF = new javax.swing.JRadioButton();
        cToK = new javax.swing.JRadioButton();
        cToR = new javax.swing.JRadioButton();

        groupKonversi.add(cToF);
        groupKonversi.add(cToK);
        groupKonversi.add(cToR);
        cToF.setSelected(true);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel1.setText("APLIKASI KONVERSI SUHU");

        jLabel2.setText("Masukkan Suhu");

        angka.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                angkaFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                angkaFocusLost(evt);
            }
        });

        jLabel3.setText("Hasil Konversi     :  ");

        Hasil.setText("....");

        konversi.setText("Konversi");
        konversi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                konversiActionPerformed(evt);
            }
        });

        keluar.setText("Keluar");
        keluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                keluarActionPerformed(evt);
            }
        });

        cToF.setText("Celsius -> Fahrenheit");

        cToK.setText(" Celcius -> Kelvin");

        cToR.setText("Celcius -> Reamor");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(35, 35, 35)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(angka, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cToF)
                                    .addComponent(cToK)
                                    .addComponent(cToR)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(konversi)
                                        .addGap(18, 18, 18)
                                        .addComponent(keluar))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(Hasil))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(90, 90, 90)
                        .addComponent(jLabel1)))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(angka, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(cToF)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cToK)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cToR)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(konversi)
                    .addComponent(keluar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(Hasil))
                .addGap(67, 67, 67))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void konversiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_konversiActionPerformed
        try {
        double celsius = Double.parseDouble(angka.getText());
        double hasil = 0;
        String satuan = "";

        if (cToF.isSelected()) {
            hasil = (celsius * 9 / 5) + 32;
            satuan = "Fahrenheit";
        } else if (cToK.isSelected()) {
            hasil = celsius + 273.15;
            satuan = "Kelvin";
        } else if (cToR.isSelected()) {
            hasil = celsius * 4 / 5;
            satuan = "Reamur";
        }

        Hasil.setText(String.format("%.2f %s", hasil, satuan));
    } catch (NumberFormatException e) {
        Hasil.setText("Input tidak valid!");
    }
    }//GEN-LAST:event_konversiActionPerformed

    private void keluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_keluarActionPerformed
        System.exit(0);
    }//GEN-LAST:event_keluarActionPerformed

    private void konversiOtomatis() {
    try {
        if (angka.getText().isEmpty()) {
            Hasil.setText("...");
            return;
        }

        double celsius = Double.parseDouble(angka.getText());
        double hasil = 0;
        String satuan = "";

        if (cToF.isSelected()) {
            hasil = (celsius * 9 / 5) + 32;
            satuan = "Fahrenheit";
        } else if (cToK.isSelected()) {
            hasil = celsius + 273.15;
            satuan = "Kelvin";
        } else if (cToR.isSelected()) {
            hasil = celsius * 4 / 5;
            satuan = "Reamur";
        }

        Hasil.setText(String.format("%.2f %s", hasil, satuan));
    } catch (NumberFormatException e) {
        Hasil.setText("Input tidak valid!");
    }
}
    private void angkaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_angkaFocusGained
        if (angka.getText().equals("Dalam Celsius")) {
        angka.setText("");
        }
    }//GEN-LAST:event_angkaFocusGained

    private void angkaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_angkaFocusLost
        if (angka.getText().equals("")) {
        angka.setText("Dalam Celsius");
        }
    }//GEN-LAST:event_angkaFocusLost

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new KonversiSuhu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Hasil;
    private javax.swing.JTextField angka;
    private javax.swing.JRadioButton cToF;
    private javax.swing.JRadioButton cToK;
    private javax.swing.JRadioButton cToR;
    private javax.swing.ButtonGroup groupKonversi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JButton keluar;
    private javax.swing.JButton konversi;
    // End of variables declaration//GEN-END:variables
}
