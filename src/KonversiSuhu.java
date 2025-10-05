public class KonversiSuhu extends javax.swing.JFrame {
    public KonversiSuhu() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        angka = new javax.swing.JTextField();
        kel = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        Hasil = new javax.swing.JLabel();
        fah = new javax.swing.JButton();
        rea = new javax.swing.JButton();
        keluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("APLIKASI KONVERSI SUHU");

        jLabel2.setText("Masukkan Suhu (C)");

        angka.setText("Dalam Celsius");
        angka.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                angkaFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                angkaFocusLost(evt);
            }
        });

        kel.setText("Kelvin");
        kel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kelActionPerformed(evt);
            }
        });

        jLabel3.setText("Hasil Konversi     :  ");

        Hasil.setText("....");

        fah.setText("Fahrenheit");
        fah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fahActionPerformed(evt);
            }
        });

        rea.setText("Reamor");
        rea.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reaActionPerformed(evt);
            }
        });

        keluar.setText("Keluar");
        keluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                keluarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(132, 132, 132)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(angka, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Hasil)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(kel)
                                .addGap(18, 18, 18)
                                .addComponent(fah)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rea)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(keluar)))))
                .addContainerGap(38, Short.MAX_VALUE))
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(Hasil))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kel)
                    .addComponent(fah)
                    .addComponent(rea)
                    .addComponent(keluar))
                .addContainerGap(151, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void kelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kelActionPerformed
        try {
            double celsius = Double.parseDouble(angka.getText());
            double kelvin = celsius + 273.15;
            Hasil.setText(String.format("%.2f Kelvin", kelvin));
        } catch (NumberFormatException e) {
            Hasil.setText("Input tidak valid!");
        }
    }//GEN-LAST:event_kelActionPerformed

    private void fahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fahActionPerformed
        try {
            double celsius = Double.parseDouble(angka.getText());
            double fahrenheit = (celsius * 9/5) + 32;
            Hasil.setText(String.format("%.2f Fahrenheit", fahrenheit));
        } catch (NumberFormatException e) {
            Hasil.setText("Input tidak valid!");
        }
    }//GEN-LAST:event_fahActionPerformed

    private void reaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reaActionPerformed
        try {
            double celsius = Double.parseDouble(angka.getText());
            double reamur = celsius * 4/5;
            Hasil.setText(String.format("%.2f Reamur", reamur));
        } catch (NumberFormatException e) {
            Hasil.setText("Input tidak valid!");
        }
    }//GEN-LAST:event_reaActionPerformed

    private void keluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_keluarActionPerformed
        System.exit(0);
    }//GEN-LAST:event_keluarActionPerformed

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
    private javax.swing.JButton fah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JButton kel;
    private javax.swing.JButton keluar;
    private javax.swing.JButton rea;
    // End of variables declaration//GEN-END:variables
}
