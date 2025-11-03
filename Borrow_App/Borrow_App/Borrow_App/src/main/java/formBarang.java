
import java.awt.HeadlessException;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */

/**
 *
 * @author max
 */
public class formBarang extends javax.swing.JPanel {

    private Connection connection;
    private DefaultTableModel model;
    
    String kodeBarang;
    
    public formBarang() throws SQLException {
        this.connection = connector.getConnection();
        initComponents();
        kosong();
        aktif();
        datatable();
        setAutoIdBarang();
    }

    private void refreshTable() {
    try {
        String query = "SELECT Kode_Barang, Nama_Barang, Merk, Stock,Tanggal FROM Barang";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery();

        model.setRowCount(0);
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
        
        // Isi tblBarang dengan data dari database
        while (resultSet.next()) {
            String kbarang = resultSet.getString("KodeBarang");
            String nbarang = resultSet.getString("NamaBarang");
            String sbarang = resultSet.getString("Merk");
            String mbarang = resultSet.getString("Stock");
            String tbarang = resultSet.getString("Tanggal");

        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
    }
}

private void setAutoIdBarang() {
    try {
        String query = "SELECT MAX(CAST(SUBSTR(Kode_Barang, 3) AS UNSIGNED)) FROM Barang";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(query);
        
        if (resultSet.next()) {
            int maxId = resultSet.getInt(1);
            kodeBarang = String.format("BR%02d", maxId + 1);
        } else {
            kodeBarang = "BR01";
        }

        // Set nilai idBarang ke JTextField
        kbarang.setText(kodeBarang);
        kbarang.setEnabled(false); // Membuat JTextField tidak dapat diedit
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
    }
}

    protected void aktif() {
        kbarang.requestFocus();
    }

    private void kosong() {
        setAutoIdBarang();
        kbarang.setText("");
        nbarang.setText("");
        sbarang.setText("");
        mbarang.setText("");
        tbarang.setDate(null);
    }

    private void datatable() throws SQLException {
        setAutoIdBarang();
        String[] Baris = {"No", "Kode Barang", "Nama Barang", "Merk", "Stock", "Tanggal"};
        model = new DefaultTableModel(null, Baris);
        String cariItem = cari.getText();

        try {
            String sql = "SELECT * FROM barang WHERE Nama_Barang LIKE '%" + cariItem + "%'";
            java.sql.Statement stat = connection.createStatement();
            ResultSet hasil = stat.executeQuery(sql);
            
            int no = 1;  // Inisialisasi nomor urut
            
            while (hasil.next()) {
            String kodeBarang= hasil.getString(1);
            String namaBarang = hasil.getString(2);
            String Merk = hasil.getString(3);
            String Stock = hasil.getString(4);
            String Tanggal = hasil.getString(5);

            model.addRow(new Object[]{no, kodeBarang, namaBarang, Merk, Stock, Tanggal});
             no++;
            
            
            }
            tableBarang.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error retrieving data: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        kbarang = new javax.swing.JTextField();
        nbarang = new javax.swing.JTextField();
        mbarang = new javax.swing.JTextField();
        sbarang = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableBarang = new javax.swing.JTable();
        cari = new javax.swing.JTextField();
        SAVE = new javax.swing.JButton();
        UPDATE = new javax.swing.JButton();
        DELETE = new javax.swing.JButton();
        SEARCH = new javax.swing.JButton();
        tbarang = new com.toedter.calendar.JDateChooser();

        setBackground(new java.awt.Color(36, 50, 75));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Kode Barang");

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Nama Barang");

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Merk");

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Stock");

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Tanggal");

        kbarang.setBackground(new java.awt.Color(53, 69, 98));
        kbarang.setForeground(new java.awt.Color(255, 255, 255));

        nbarang.setBackground(new java.awt.Color(53, 69, 98));
        nbarang.setForeground(new java.awt.Color(255, 255, 255));

        mbarang.setBackground(new java.awt.Color(53, 69, 98));
        mbarang.setForeground(new java.awt.Color(255, 255, 255));

        sbarang.setBackground(new java.awt.Color(53, 69, 98));
        sbarang.setForeground(new java.awt.Color(255, 255, 255));

        tableBarang.setBackground(new java.awt.Color(53, 69, 98));
        tableBarang.setForeground(new java.awt.Color(255, 255, 255));
        tableBarang.setModel(new javax.swing.table.DefaultTableModel(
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
        tableBarang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableBarangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableBarang);

        cari.setBackground(new java.awt.Color(53, 69, 98));
        cari.setFont(new java.awt.Font("Poppins", 0, 13)); // NOI18N
        cari.setForeground(new java.awt.Color(255, 255, 255));
        cari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cariKeyPressed(evt);
            }
        });

        SAVE.setBackground(new java.awt.Color(20, 94, 232));
        SAVE.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        SAVE.setForeground(new java.awt.Color(255, 255, 255));
        SAVE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Save.png"))); // NOI18N
        SAVE.setText("Save");
        SAVE.setMargin(new java.awt.Insets(0, 0, 0, 0));
        SAVE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SAVEActionPerformed(evt);
            }
        });

        UPDATE.setBackground(new java.awt.Color(20, 94, 232));
        UPDATE.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        UPDATE.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/edit.png"))); // NOI18N
        UPDATE.setMargin(new java.awt.Insets(0, 0, 0, 0));
        UPDATE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATEActionPerformed(evt);
            }
        });

        DELETE.setBackground(new java.awt.Color(20, 94, 232));
        DELETE.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        DELETE.setForeground(new java.awt.Color(255, 255, 255));
        DELETE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/delete.png"))); // NOI18N
        DELETE.setMargin(new java.awt.Insets(0, 0, 0, 0));
        DELETE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETEActionPerformed(evt);
            }
        });

        SEARCH.setBackground(new java.awt.Color(20, 94, 232));
        SEARCH.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        SEARCH.setForeground(new java.awt.Color(255, 255, 255));
        SEARCH.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/search.png"))); // NOI18N
        SEARCH.setText("Search");
        SEARCH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCHActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 924, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(UPDATE, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(DELETE, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cari)
                                .addGap(18, 18, 18)
                                .addComponent(SEARCH, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(kbarang, javax.swing.GroupLayout.DEFAULT_SIZE, 321, Short.MAX_VALUE)
                                    .addComponent(nbarang, javax.swing.GroupLayout.DEFAULT_SIZE, 321, Short.MAX_VALUE)
                                    .addComponent(sbarang, javax.swing.GroupLayout.DEFAULT_SIZE, 321, Short.MAX_VALUE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(mbarang, javax.swing.GroupLayout.DEFAULT_SIZE, 321, Short.MAX_VALUE)
                                            .addComponent(tbarang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(381, 381, 381)
                                        .addComponent(SAVE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))))
                .addGap(39, 39, 39))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(mbarang, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(kbarang, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(nbarang, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(tbarang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(sbarang, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(SAVE, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(55, 55, 55)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(SEARCH, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cari, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DELETE, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UPDATE, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 431, Short.MAX_VALUE)
                .addGap(37, 37, 37))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void SAVEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SAVEActionPerformed
        try {
            setAutoIdBarang();
            String sql = "insert into barang values (?,?,?,?,?)";
                try {
                    java.util.Date selectedDate = tbarang.getDate();
                    
                    PreparedStatement stat = connection.prepareStatement(sql);
                    stat.setString(1, kbarang.getText());
                    stat.setString(2, nbarang.getText());
                    stat.setString(3, mbarang.getText());
                    stat.setString(4, sbarang.getText());
                    
                    java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());
                    stat.setDate(5, sqlDate);

                    stat.executeUpdate();
                    JOptionPane.showMessageDialog(null,"Data berhasil disimpan");
                    kosong();
                    kbarang.requestFocus();
        
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Data gagal disimpan: " + e.getMessage());
        
                }
                setAutoIdBarang();
                    datatable();
        } catch (SQLException ex) {
            Logger.getLogger(formBarang.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_SAVEActionPerformed

    private void UPDATEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATEActionPerformed
        try {
            java.util.Date selectedDate = tbarang.getDate();
            String sql = "UPDATE barang SET Nama_Barang = ?, Merk = ?, Stock = ?, Tanggal = ? WHERE Kode_Barang = ?";
            PreparedStatement stat = connection.prepareStatement(sql);
            stat.setString(1, nbarang.getText());
            stat.setString(2, mbarang.getText());
            stat.setString(3, sbarang.getText());
            java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());
            stat.setDate(4, sqlDate);
            stat.setString(5, kbarang.getText());

            int rowsUpdated = stat.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Data berhasil diupdate");
                kosong();
                datatable();
            } else {
                JOptionPane.showMessageDialog(null, "Gagal mengupdate data");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengupdate data: " + e.getMessage());
        }
    }//GEN-LAST:event_UPDATEActionPerformed

    private void DELETEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETEActionPerformed
        int ok = JOptionPane.showConfirmDialog(null, "Yakin untuk menghapus data ini?", "konfirmasi dialog", JOptionPane.YES_NO_OPTION);
if (ok == JOptionPane.YES_OPTION) {
    String sql = "DELETE FROM barang WHERE Kode_Barang = ?";
    try (PreparedStatement stat = connection.prepareStatement(sql)) {
        stat.setString(1, kbarang.getText());
        stat.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        kosong();
        kbarang.requestFocus();
    } catch (SQLException ex) {
        Logger.getLogger(formBarang.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(null, "Data gagal dihapus");
        kosong();
    }
    try {
        datatable();
    } catch (SQLException ex) {
        Logger.getLogger(formBarang.class.getName()).log(Level.SEVERE, null, ex);
    }
}
    }//GEN-LAST:event_DELETEActionPerformed

    private void SEARCHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHActionPerformed
        try {
            datatable();// Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        } catch (SQLException ex) {
            Logger.getLogger(formBarang.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_SEARCHActionPerformed

    private void tableBarangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableBarangMouseClicked
    int bar = tableBarang.getSelectedRow();
        if (bar >= 0) {
            kbarang.setText(model.getValueAt(bar, 1).toString());
            kbarang.setEditable(false);
            kbarang.setEnabled(false);
            nbarang.setText(model.getValueAt(bar, 2).toString());
            mbarang.setText(model.getValueAt(bar, 3).toString());
            sbarang.setText(model.getValueAt(bar, 4).toString());
            String tanggalString = tableBarang.getValueAt(bar, 5).toString();
            try {
            Date tanggal = new SimpleDateFormat("yyyy-MM-dd").parse(tanggalString); // Sesuaikan format tanggal dari tabel
            
            // Set nilai JCalendar berdasarkan tanggal yang diambil
            tbarang.setDate(tanggal);
            } catch (ParseException ex) { 
            Logger.getLogger(formBarang.class.getName()).log(Level.SEVERE, null, ex);
        } 
            
            
        }
    }//GEN-LAST:event_tableBarangMouseClicked

    // Method untuk mengatur alignment teks di dalam sel-sel    tblPelanggan
    private void alignTableCells() {
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tableBarang.getColumnCount(); i++) {
            tableBarang.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    // Method untuk mengatur alignment judul    tblPelanggan di tengah
    private void centerTableHeader() {
        JTableHeader header =   tableBarang.getTableHeader();
        DefaultTableCellRenderer renderer = (DefaultTableCellRenderer) header.getDefaultRenderer();
        renderer.setHorizontalAlignment(JLabel.CENTER);
    }

    // Method untuk mengatur lebar kolom agar sesuai dengan isi kolomnya
    private void fitTableColumns() {
        tableBarang.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS); 
    } 
    
    private void cariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cariKeyPressed
        if (evt.getKeyCode() ==KeyEvent.VK_ENTER){
    try {
        datatable();
    } catch (SQLException ex) {
        Logger.getLogger(formBarang.class.getName()).log(Level.SEVERE, null, ex);
    }
}
    }//GEN-LAST:event_cariKeyPressed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton DELETE;
    private javax.swing.JButton SAVE;
    private javax.swing.JButton SEARCH;
    private javax.swing.JButton UPDATE;
    private javax.swing.JTextField cari;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField kbarang;
    private javax.swing.JTextField mbarang;
    private javax.swing.JTextField nbarang;
    private javax.swing.JTextField sbarang;
    private javax.swing.JTable tableBarang;
    private com.toedter.calendar.JDateChooser tbarang;
    // End of variables declaration//GEN-END:variables
}
