
import java.util.Date;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */

/**
 *
 * @author max
 */
public class formLaporan extends javax.swing.JPanel {
     private final Connection connection;
    private Object JasperCompileManager;
    
     
    public formLaporan() throws SQLException {
        initComponents();
        this.connection = connector.getConnection();
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tipedata = new javax.swing.JComboBox<>();
        tglmulai = new com.toedter.calendar.JDateChooser();
        tglsampai = new com.toedter.calendar.JDateChooser();
        btntampil = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablap = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        btnprint = new javax.swing.JButton();

        setBackground(new java.awt.Color(36, 50, 75));

        tipedata.setBackground(new java.awt.Color(53, 69, 98));
        tipedata.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        tipedata.setForeground(new java.awt.Color(255, 255, 255));
        tipedata.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Data Siswa", "Data Barang", "Data Peminjaman", " " }));

        tglmulai.setBackground(new java.awt.Color(53, 69, 98));
        tglmulai.setForeground(new java.awt.Color(255, 255, 255));

        tglsampai.setBackground(new java.awt.Color(53, 69, 98));
        tglsampai.setForeground(new java.awt.Color(255, 255, 255));

        btntampil.setBackground(new java.awt.Color(20, 94, 232));
        btntampil.setForeground(new java.awt.Color(255, 255, 255));
        btntampil.setText("Tampil");
        btntampil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btntampilActionPerformed(evt);
            }
        });

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Tipe Data");

        tablap.setBackground(new java.awt.Color(53, 69, 98));
        tablap.setForeground(new java.awt.Color(255, 255, 255));
        tablap.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablap);

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Tanggal sampai");

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Tanggal mulai");

        btnprint.setBackground(new java.awt.Color(20, 94, 232));
        btnprint.setForeground(new java.awt.Color(255, 255, 255));
        btnprint.setText("Cetak");
        btnprint.setMargin(new java.awt.Insets(2, 2, 2, 2));
        btnprint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnprintActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tipedata, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tglmulai, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(tglsampai, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 74, Short.MAX_VALUE)
                                .addComponent(btntampil, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnprint, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jScrollPane1))
                .addGap(53, 53, 53))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tipedata, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tglmulai, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tglsampai, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnprint, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btntampil, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 555, Short.MAX_VALUE)
                .addGap(50, 50, 50))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btntampilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntampilActionPerformed
        String selectedDataType = (String) tipedata.getSelectedItem(); // Mengambil item yang dipilih dari JComboBox tipedata
        Date startDate = tglmulai.getDate(); // Mengambil tanggal mulai dari JDateChooser tglmulai
        Date endDate = tglsampai.getDate(); // Mengambil tanggal akhir dari JDateChooser tglsampai

        Object[][] data = null; // Deklarasi array dua dimensi untuk menyimpan data hasil query
        String[] columnNames = null; // Deklarasi array untuk menyimpan nama kolom tabel
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // Membuat formatter untuk mengubah format tanggal ke format yang sesuai untuk query SQL

        if (connection != null) { // Mengecek apakah koneksi database tidak null
            try {
                String query = "";
               
                PreparedStatement pst = null; // Inisialisasi PreparedStatement untuk eksekusi query
                ResultSet rs = null; // Inisialisasi ResultSet untuk menyimpan hasil query

                // Menentukan query SQL dan kolom berdasarkan jenis data yang dipilih
                switch (selectedDataType) {
                    case "Data Siswa":
                        columnNames = new String[]{"NIS", "Nama Siswa", "Kelas"}; // Mengatur nama kolom untuk Data Siswa
                        query = "SELECT NIS, Nama, Kelas FROM data_siswa"; // Query untuk mengambil Data Siswa
                        pst = connection.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY); // Mempersiapkan query
                        rs = pst.executeQuery(); // Menjalankan query dan menyimpan hasilnya di ResultSet
                        break;
                    case "Data Barang":
                        columnNames = new String[]{"Kode Barang", "Nama Barang", "Stok", "Merk"}; // Mengatur nama kolom untuk Data Barang
                        query = "SELECT Kode_Barang, Nama_Barang, Stock, Merk FROM barang WHERE tanggal BETWEEN ? AND ?"; // Query untuk mengambil Data Barang
                        pst = connection.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY); // Mempersiapkan query
                        pst.setString(1, sdf.format(startDate)); // Mengatur parameter tanggal mulai di query
                        pst.setString(2, sdf.format(endDate)); // Mengatur parameter tanggal akhir di query
                        rs = pst.executeQuery(); // Menjalankan query dan menyimpan hasilnya di ResultSet
                        break;
                    case "Data Peminjaman":
                        columnNames = new String[]{"ID Peminjaman", "Tanggal Pinjam", "Tanggal Kembali"}; // Mengatur nama kolom untuk Data Peminjaman
                        query = "SELECT id_peminjaman, tanggal_pinjam, tanggal_kembali FROM peminjaman WHERE tanggal_pinjam BETWEEN ? AND ?"; // Query untuk mengambil Data Peminjaman
                        pst = connection.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY); // Mempersiapkan query
                        pst.setString(1, sdf.format(startDate)); // Mengatur parameter tanggal mulai di query
                        pst.setString(2, sdf.format(endDate)); // Mengatur parameter tanggal akhir di query
                        rs = pst.executeQuery(); // Menjalankan query dan menyimpan hasilnya di ResultSet
                        break;
                    default:
                        break;
                }

                if (rs != null) {
                    rs.last(); // Pindah ke baris terakhir untuk mendapatkan jumlah baris
                    int rowCount = rs.getRow(); // Mendapatkan jumlah baris dari ResultSet
                    rs.beforeFirst(); // Pindah kembali ke baris pertama
                    data = new Object[rowCount][columnNames.length]; // Inisialisasi array data dengan jumlah baris dan kolom yang sesuai
                    int i = 0;
                    while (rs.next()) { // Iterasi melalui hasil query
                        for (int j = 0; j < columnNames.length; j++) {
                            data[i][j] = rs.getObject(j + 1); // Mengisi data dari hasil query ke array data
                        }
                        i++;
                    }
                }

                if (pst != null) {
                    pst.close(); // Menutup PreparedStatement
                }
                if (rs != null) {
                    rs.close(); // Menutup ResultSet
                }
            } catch (SQLException e) {
                System.err.println("Error saat mengambil data: " + e.getMessage()); // Menangani kesalahan SQL dengan menampilkan pesan error
            }
        }

        DefaultTableModel model = new DefaultTableModel(data, columnNames); // Membuat model tabel baru dengan data yang diambil
        tablap.setModel(model); // Mengatur model tabel ke tabel UI

    }//GEN-LAST:event_btntampilActionPerformed

    private void btnprintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnprintActionPerformed
        try {
        String reportPath = "path/to/your/report.jrxml";
       

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("paramMulai", new SimpleDateFormat("yyyy-MM-dd").format(tglmulai.getDate()));
        parameters.put("paramSampai", new SimpleDateFormat("yyyy-MM-dd").format(tglsampai.getDate()));

       

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Gagal mencetak laporan: " + e.getMessage());
    }
    }//GEN-LAST:event_btnprintActionPerformed

    private void fetchAndDisplayData(String dataType, String startDate, String endDate) {
        String query = "";

        switch (dataType) {
            case "Data Siswa":
                query = "SELECT * FROM data_siswa WHERE tanggal BETWEEN ? AND ?";
                break;
            case "Data Barang":
                query = "SELECT * FROM barang WHERE tanggal BETWEEN ? AND ?";
                break;
            case "Data Peminjaman":
                query = "SELECT * FROM data_peminjaman WHERE tanggal BETWEEN ? AND ?";
                break;
        }

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, startDate);
            stmt.setString(2, endDate);

            try (ResultSet rs = stmt.executeQuery()) {
                DefaultTableModel model = new DefaultTableModel();
                int columnCount = rs.getMetaData().getColumnCount();
                for (int i = 1; i <= columnCount; i++) {
                    model.addColumn(rs.getMetaData().getColumnName(i));
                }

                while (rs.next()) {
                    Object[] row = new Object[columnCount];
                    for (int i = 1; i <= columnCount; i++) {
                        row[i - 1] = rs.getObject(i);
                    }
                    model.addRow(row);
                }
                tablap.setModel(model);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gagal mengambil data: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnprint;
    private javax.swing.JButton btntampil;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablap;
    private com.toedter.calendar.JDateChooser tglmulai;
    private com.toedter.calendar.JDateChooser tglsampai;
    private javax.swing.JComboBox<String> tipedata;
    // End of variables declaration//GEN-END:variables
}
