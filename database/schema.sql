-- Skema ini DISUSUN ULANG dari query di source code (bukan dump asli).
-- Tipe data dan nama kolom tabel djual adalah perkiraan. Sesuaikan bila perlu.
CREATE DATABASE IF NOT EXISTS penjualan;
USE penjualan;

CREATE TABLE barang (
  kd_brg     VARCHAR(10) PRIMARY KEY,
  nm_brg     VARCHAR(100),
  satuan     VARCHAR(20),
  harga_jual DOUBLE,
  harga_beli DOUBLE,
  stok       INT,
  stok_min   INT
);

CREATE TABLE konsumen (
  kd_kons   VARCHAR(10) PRIMARY KEY,
  nm_kons   VARCHAR(100),
  alm_kons  VARCHAR(200),
  kota_kons VARCHAR(50),
  kd_pos    VARCHAR(10),
  phone     VARCHAR(20),
  email     VARCHAR(100)
);

CREATE TABLE jual (
  no_jual  VARCHAR(20) PRIMARY KEY,
  kd_kons  VARCHAR(10),
  tgl_jual DATE
);

CREATE TABLE djual (
  no_jual   VARCHAR(20),
  kd_brg    VARCHAR(10),
  harga_jual DOUBLE,
  jml_jual  INT
);

CREATE TABLE user (
  user_id  VARCHAR(30) PRIMARY KEY,
  password CHAR(32)
);

CREATE VIEW v_penjualan AS
SELECT j.no_jual, j.tgl_jual, k.nm_kons, d.kd_brg, b.nm_brg,
       d.harga_jual, d.jml_jual, d.harga_jual * d.jml_jual AS totjual
FROM jual j
JOIN konsumen k ON k.kd_kons = j.kd_kons
JOIN djual d ON d.no_jual = j.no_jual
JOIN barang b ON b.kd_brg = d.kd_brg;

-- Contoh akun untuk mencoba form login
INSERT INTO user VALUES ('admin', MD5('admin123'));
