/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package p12;

import static java.awt.SystemColor.text;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.MessageFormat;
import java.util.Calendar;
import javax.swing.JSpinner;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */
public final class Transaksi extends javax.swing.JFrame {
    Connection Con;
    ResultSet RsBrg;
    ResultSet RsKons;
    Statement stm;
    public String idBrg;
    public String namaBrg;
    public String hargaBrg;

    double total=0;
    String tanggal;
    Boolean edit=false;
    DefaultTableModel tableModel = new DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Kd Barang", "Nama Barang","Harga Barang","Jumlah","Total"
            });
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Transaksi.class.getName());

    /**
     * Creates new form Transaksi
     */
    public Transaksi() {
        initComponents();
         txtTgl.setModel(
        new javax.swing.SpinnerDateModel()
    );
         cmdPilih.addActionListener(
                 this::cmdPilihActionPerformed
         );
    txtTgl.setEditor(
        new JSpinner.DateEditor(
            txtTgl,
            "yyyy/MM/dd"
        )
    );

    open_db();
    baca_konsumen();
    inisialisasi_tabel();
    aktif(false);
    setTombol(true);
    
    txtNoJual.setEditable(false);
    txtNama.setEditable(false);
    txtHarga.setEditable(false);
    txtTot.setEditable(false);
    txtTotal.setEditable(false);
    txtKembali.setEditable(false);
    txtNm_Brg.setEditable(false);
    }
//method hitung penjualan
    private void hitung_jual()
    {
    double xtot,xhrg;
    int xjml;
    xhrg=Double.parseDouble(txtHarga.getText());
    xjml=Integer.parseInt(txtJml.getText());
    xtot=xhrg*xjml;
    String xtotal=Double.toString(xtot);
    txtTot.setText(xtotal);
    total=total+xtot;
    txtTotal.setText(Double.toString(total));
}
//method buka database
    private void open_db()
    {
        try{
            KoneksiMysql kon = new KoneksiMysql
        ("localhost","root","","penjualan");
            Con = kon.getConnection();
//System.out.println("Berhasil ");
        }catch (Exception e) {
            System.out.println("Error : "+e);
        }
    }
    //methohd baca data konsumen
    private void baca_konsumen()
    {
        try{
            stm=Con.createStatement();
            ResultSet rs=stm.executeQuery("select kd_kons,nm_kons from konsumen");
            rs.beforeFirst();
            while(rs.next())
            {
                cmbKd_Kons.addItem(rs.getString(1).trim());
            }
            rs.close();
        }
        catch(SQLException e)
        {
            System.out.println("Error : "+e);
        }
    }
   //method baca barang setelah combo barang di klik 
    private void baca_barang()
{
    try{
        stm=Con.createStatement();
        ResultSet rs=stm.executeQuery("select * from barang");
        rs.beforeFirst();
        while(rs.next())
        {
            cmbKd_Brg.addItem(rs.getString(1).trim());
        }
        rs.close();
    }
    catch(SQLException e)
    {
        System.out.println("Error : "+e);
    }
}
    
    private void detail_barang(String xkode)
{
    try{
        stm=Con.createStatement();
        ResultSet rs=stm.executeQuery("select * from barang where kd_brg='"+xkode+"'");
        rs.beforeFirst();
        while(rs.next())
        {
            txtNm_Brg.setText(rs.getString(2).trim());
            txtHarga.setText(Double.toString((Double)rs.getDouble(4)));
        }
        rs.close();
    }
    catch(SQLException e)
    {
        System.out.println("Error : "+e);
    }
}
    
    //method set model tabel
    public void inisialisasi_tabel()
    {
        tblJual.setModel(tableModel);
    }
    
    //method pengkosongan isian
    private void kosong()
    {
        txtNoJual.setText("");
        txtNama.setText("");
        txtHarga.setText("");
        txtTotal.setText("");
    }
    
    //method kosongkan detail jual
    private void kosong_detail()
    {
        txtNm_Brg.setText("");
        txtHarga.setText("");
        txtJml.setText("");
        txtTot.setText("");
    }
    
    //method aktif on/off isian
    private void aktif(boolean x)
    {
        cmbKd_Kons.setEnabled(x);
        cmbKd_Brg.setEnabled(x);
        txtTgl.setEnabled(x);
        txtJml.setEditable(x);
    }
    
    //method set tombol on/off
    private void setTombol(boolean t)
    {
        cmdTambah.setEnabled(t);
        cmdSimpan.setEnabled(!t);
        cmdBatal.setEnabled(!t);
        cmdKeluar.setEnabled(t);
        cmdHapusItem.setEnabled(!t);
    }
    
    //method buat nomor jual otomatis
    private void nomor_jual()
    {
        try{
            stm=Con.createStatement();
            ResultSet rs=stm.executeQuery("select no_jual from jual");
            int brs=0;
            while(rs.next())
            {
                brs=rs.getRow();
            }
            if(brs==0)
                txtNoJual.setText("1");
            else
            {int nom=brs+1;
            txtNoJual.setText(Integer.toString(nom));
            }
            rs.close();
        }
        catch(SQLException e)
        {
            System.out.println("Error : "+e);
        }
    }
    
    //method simpan detail jual di tabel
    private void simpan_ditabel()
    {
    try{
        // ambil dari hasil pilih barang
        String tKode = cariBarang.getText();

        String tNama = txtNm_Brg.getText();

        double hrg =
                Double.parseDouble(
                        txtHarga.getText()
                );

        int jml =
                Integer.parseInt(
                        txtJml.getText()
                );

        double tot =
                Double.parseDouble(
                        txtTot.getText()
                );

        tableModel.addRow(
            new Object[]{
                tKode,
                tNama,
                hrg,
                jml,
                tot
            }
        );

        hitungTotal();

    }catch(Exception e){
        System.out.println(
                "Error : " + e
        );
    }
}
    
    //method simpan transaksi penjualan pada table di MySql
    private void simpan_transaksi()
    {
        try{
            stm=Con.createStatement();
            String xnojual=txtNoJual.getText();
            format_tanggal();
            String xkode=cmbKd_Kons.getSelectedItem().toString();

            String msql="INSERT INTO jual VALUES("+"'"+xnojual+"',"+"'"+xkode+"',"+"'"+tanggal+"'"+")";
            
            stm.executeUpdate(msql);
            for(int i=0;i<tblJual.getRowCount();i++){
                
                String kd=tblJual.getValueAt(i,0).toString();
                
                double harga=
                        Double.parseDouble(tblJual
                                .getValueAt(i,2).toString());
                int jumlah=Integer.parseInt(tblJual.getValueAt(i,3).toString());
                
                String sql2="INSERT INTO djual VALUES("+"'"+xnojual+"',"+"'"+kd+"',"+harga+","+jumlah+")";
                
                stm.executeUpdate(sql2);
            }
            javax.swing.JOptionPane.showMessageDialog(null,"Data tersimpan");
        }catch(Exception e){
            javax.swing.JOptionPane.showMessageDialog(null,"Gagal : "+e);
        }
    }
    
    //method membuat format tanggal sesuai dengan MySQL
    private void format_tanggal()
    {
        String DATE_FORMAT = "yyyy-MM-dd";
        java.text.SimpleDateFormat sdf = new
        java.text.SimpleDateFormat(DATE_FORMAT);
        Calendar c1 = Calendar.getInstance();
        int year=c1.get(Calendar.YEAR);
        int month=c1.get(Calendar.MONTH)+1;
        int day=c1.get(Calendar.DAY_OF_MONTH);
        tanggal=Integer.toString(year)+"-"+Integer.toString(month)+"-"+Integer.toString(day);
}
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        txtNoJual = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cmbKd_Brg = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        cmbKd_Kons = new javax.swing.JComboBox<>();
        txtHarga = new javax.swing.JTextField();
        txtNm_Brg = new javax.swing.JTextField();
        txtJml = new javax.swing.JTextField();
        txtTot = new javax.swing.JTextField();
        txtTgl = new javax.swing.JSpinner();
        cmdHapusItem = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblJual = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        cmdTambah = new javax.swing.JButton();
        cmdSimpan = new javax.swing.JButton();
        cmdBatal = new javax.swing.JButton();
        cmdCetak = new javax.swing.JButton();
        cmdKeluar = new javax.swing.JButton();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel6 = new javax.swing.JLabel();
        txtBayar = new javax.swing.JTextField();
        txtKembali = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        cmdPilih = new javax.swing.JButton();
        cariBarang = new javax.swing.JTextField();
        jMenuBar1 = new javax.swing.JMenuBar();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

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

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane4.setViewportView(jList1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("No Jual");

        txtNoJual.addActionListener(this::txtNoJualActionPerformed);

        jLabel2.setText("Nama Konsumen");

        txtNama.addActionListener(this::txtNamaActionPerformed);

        jLabel3.setText("Kode Konsumen");

        cmbKd_Brg.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbKd_Brg.addActionListener(this::cmbKd_BrgActionPerformed);

        jLabel4.setText("Tgl Jual");

        cmbKd_Kons.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbKd_Kons.addActionListener(this::cmbKd_KonsActionPerformed);

        txtHarga.addActionListener(this::txtHargaActionPerformed);

        txtNm_Brg.addActionListener(this::txtNm_BrgActionPerformed);

        txtJml.addActionListener(this::txtJmlActionPerformed);

        txtTot.addActionListener(this::txtTotActionPerformed);

        cmdHapusItem.setText("Hapus Barang");
        cmdHapusItem.addActionListener(this::cmdHapusItemActionPerformed);

        tblJual.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Kd Barang", "Nama Barang", "Harga Barang", "Jumlah", "Total"
            }
        ));
        jScrollPane3.setViewportView(tblJual);

        jLabel5.setText("Total");

        txtTotal.addActionListener(this::txtTotalActionPerformed);

        cmdTambah.setText("Tambah");
        cmdTambah.addActionListener(this::cmdTambahActionPerformed);

        cmdSimpan.setText("Simpan");
        cmdSimpan.addActionListener(this::cmdSimpanActionPerformed);

        cmdBatal.setText("Batal");
        cmdBatal.addActionListener(this::cmdBatalActionPerformed);

        cmdCetak.setText("Cetak");
        cmdCetak.addActionListener(this::cmdCetakActionPerformed);

        cmdKeluar.setText("Keluar");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane6.setViewportView(jTextArea1);

        jLabel6.setText("Bayar");

        txtBayar.addActionListener(this::txtBayarActionPerformed);

        txtKembali.addActionListener(this::txtKembaliActionPerformed);

        jLabel7.setText("Kembali");

        cmdPilih.setText("Pilih Barang");
        cmdPilih.addActionListener(this::cmdPilihActionPerformed);

        cariBarang.addActionListener(this::cariBarangActionPerformed);
        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNoJual, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTgl, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(173, 173, 173)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbKd_Kons, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane3)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                            .addComponent(cmdHapusItem)
                                            .addGap(18, 18, 18)
                                            .addComponent(cmdPilih, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                            .addComponent(cmbKd_Brg, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(txtNm_Brg, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGap(18, 18, 18)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(txtJml, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(txtTot, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(cariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(cmdTambah)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmdSimpan)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmdBatal)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmdCetak)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmdKeluar))
                                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(72, 72, 72)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(0, 64, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNoJual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3)
                    .addComponent(cmbKd_Kons, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtTgl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbKd_Brg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNm_Brg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtJml, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmdHapusItem)
                    .addComponent(cmdPilih)
                    .addComponent(cariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtKembali, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmdTambah)
                    .addComponent(cmdSimpan)
                    .addComponent(cmdBatal)
                    .addComponent(cmdCetak)
                    .addComponent(cmdKeluar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNoJualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNoJualActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNoJualActionPerformed

    private void txtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaActionPerformed

    private void cmbKd_BrgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKd_BrgActionPerformed
        // TODO add your handling code here:
    if(cmbKd_Brg.getSelectedItem()!=null){
        detail_barang(
            cmbKd_Brg.getSelectedItem().toString()
        );
    }
    }//GEN-LAST:event_cmbKd_BrgActionPerformed

    private void cmbKd_KonsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKd_KonsActionPerformed
        // TODO add your handling code here:
        try{
            if(cmbKd_Kons.getSelectedItem()!=null){

                String kode=
                        cmbKd_Kons.getSelectedItem().toString();

                stm=Con.createStatement();
                ResultSet rs=stm.executeQuery("SELECT nm_kons FROM konsumen WHERE kd_kons='"+kode+"'");

                if(rs.next()){
                    txtNama.setText(
                            rs.getString("nm_kons"));
                }
                rs.close();
            }
        }catch(Exception e){
            System.out.println("Error : "+e);
        }
    }//GEN-LAST:event_cmbKd_KonsActionPerformed

    private void txtHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHargaActionPerformed

    private void txtNm_BrgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNm_BrgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNm_BrgActionPerformed

    private void txtJmlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJmlActionPerformed
        // TODO add your handling code here:
    hitung_jual();
    }//GEN-LAST:event_txtJmlActionPerformed

    private void txtTotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotActionPerformed

    private void cmdHapusItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdHapusItemActionPerformed
        // TODO add your handling code here:
         int row = tblJual.getSelectedRow();

    if(row!=-1){
        tableModel.removeRow(row);
    }
    }//GEN-LAST:event_cmdHapusItemActionPerformed

    private void txtTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalActionPerformed

    private void cmdTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdTambahActionPerformed
        // TODO add your handling code here:
        kosong();
        kosong_detail();

        cmbKd_Kons.removeAllItems();
        cmbKd_Brg.removeAllItems();

        nomor_jual();

        baca_konsumen();
        baca_barang();

        aktif(true);

        setTombol(false);
        
        {

            try{
                if(cmbKd_Kons.getSelectedItem()!=null){

                    String kd=cmbKd_Kons.getSelectedItem().toString();
                    stm=Con.createStatement();

                    ResultSet rs=stm.executeQuery(
                            "select nm_kons from konsumen where kd_kons='"+kd+"'");

                    if(rs.next()){
                        txtNama.setText(
                                rs.getString("nm_kons"));
                    }
                }
            }catch(Exception e){
                System.out.println(e);
            }
            }
    }//GEN-LAST:event_cmdTambahActionPerformed

    private void txtBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBayarActionPerformed
        // TODO add your handling code here:
        try{
            double total=Double.parseDouble(txtTotal.getText());
            
            double bayar=Double.parseDouble(txtBayar.getText());
            
            double kembali=bayar-total;
            
            if(kembali<0){
                javax.swing.JOptionPane.showMessageDialog(null,"Uang bayar kurang");
                txtKembali.setText("");
            }else{txtKembali.setText(String.valueOf(kembali));}
        }catch(Exception e){
            javax.swing.JOptionPane.showMessageDialog(null,"Masukkan angka yang benar");
        }
    }//GEN-LAST:event_txtBayarActionPerformed

    private void txtKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKembaliActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKembaliActionPerformed

    private void cariBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cariBarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cariBarangActionPerformed

    private void cmdCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdCetakActionPerformed
        // TODO add your handling code here:

    String ctk="Nota Penjualan\nNo:"+txtNoJual.getText()+"\nTanggal : "+tanggal;ctk=ctk+"\n"+"-------------------------------------------------------------------------------------------------";
    ctk=ctk+"\n"+"Kode\tNama Barang\tHarga\tJml\tTotal";
    ctk=ctk+"\n"+"-------------------------------------------------------------------------------------------------";
    for(int i=0;i<tblJual.getRowCount();i++)
{
    String xkd=(String)tblJual.getValueAt(i,0);
    String xnama=(String)tblJual.getValueAt(i,1);
    double xhrg=(Double)tblJual.getValueAt(i,2);
    int xjml=(Integer)tblJual.getValueAt(i,3);
    double xtot=(Double)tblJual.getValueAt(i,4);
    ctk=ctk+"\n"+xkd+"\t"+xnama+"\t"+xhrg+"\t"+xjml+"\t"+xtot;
}
    ctk=ctk+"\n"+"-------------------------------------------------------------------------------------------------";
    jTextArea1.setText(ctk);
    String headerField="";
    String footerField="";
    MessageFormat header = createFormat(headerField);
    MessageFormat footer = createFormat(footerField);
    boolean interactive = true;//interactiveCheck.isSelected();
    boolean background = true;//backgroundCheck.isSelected();
    PrintingTask task =new PrintingTask(jTextArea1,header,footer,interactive);
        if (background) {
    task.execute();
        } else {
    task.run();
            }
    }//GEN-LAST:event_cmdCetakActionPerformed

    private void cmdSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdSimpanActionPerformed
        // TODO add your handling code here:
         // masukkan item ke tabel dulu
    simpan_ditabel();   
    // simpan transaksi ke database
    simpan_transaksi();

    kosong_detail();

    aktif(false);
    setTombol(true);
    }//GEN-LAST:event_cmdSimpanActionPerformed

    private void cmdBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdBatalActionPerformed
        // TODO add your handling code here:
         kosong();
         kosong_detail();
         aktif(false);
         setTombol(true);
    }//GEN-LAST:event_cmdBatalActionPerformed

    private void cmdPilihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdPilihActionPerformed
        // TODO add your handling code here:
        FormCariBarang fDB = new FormCariBarang();
        fDB.fAB = this;
        fDB.setVisible(true);
        fDB.setResizable(false);
    }//GEN-LAST:event_cmdPilihActionPerformed
    
    public void itemTerpilih(){
    cariBarang.setText(idBrg);

    txtNm_Brg.setText(namaBrg);

    txtHarga.setText(hargaBrg);

    txtJml.requestFocus();
    }
    
    private void hitungTotal(){
    double totalSemua = 0;
    for(int i=0;i<tableModel.getRowCount();i++){

        totalSemua +=
                Double.parseDouble(
                        tableModel
                        .getValueAt(i,4)
                        .toString()
                );
    }
    txtTotal.setText(
            String.valueOf(totalSemua)
    );
}
    
    private MessageFormat createFormat(String text){
    return new MessageFormat(text);
    }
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        try {
        for (javax.swing.UIManager.LookAndFeelInfo info :
             javax.swing.UIManager.getInstalledLookAndFeels()) {

            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(
                    info.getClassName()
                );
                break;
            }
        }

    } catch (Exception ex) {
        logger.log(
            java.util.logging.Level.SEVERE,
            null,
            ex
        );
    }

    java.awt.EventQueue.invokeLater(() -> {
        new Transaksi().setVisible(true);
    });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField cariBarang;
    private javax.swing.JComboBox<String> cmbKd_Brg;
    private javax.swing.JComboBox<String> cmbKd_Kons;
    private javax.swing.JButton cmdBatal;
    private javax.swing.JButton cmdCetak;
    private javax.swing.JButton cmdHapusItem;
    private javax.swing.JButton cmdKeluar;
    private javax.swing.JButton cmdPilih;
    private javax.swing.JButton cmdSimpan;
    private javax.swing.JButton cmdTambah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JList<String> jList1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTable tblJual;
    private javax.swing.JTextField txtBayar;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtJml;
    private javax.swing.JTextField txtKembali;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNm_Brg;
    private javax.swing.JTextField txtNoJual;
    private javax.swing.JSpinner txtTgl;
    private javax.swing.JTextField txtTot;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables
}
