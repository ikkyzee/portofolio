-- phpMyAdmin SQL Dump
-- version 5.1.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 29 Jul 2024 pada 17.49
-- Versi server: 10.4.22-MariaDB
-- Versi PHP: 8.1.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `borrow_app`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `account`
--

CREATE TABLE `account` (
  `ID_User` int(5) NOT NULL,
  `Email` varchar(30) NOT NULL,
  `Username` varchar(20) NOT NULL,
  `Password` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data untuk tabel `account`
--

INSERT INTO `account` (`ID_User`, `Email`, `Username`, `Password`) VALUES
(1, 'alifkholik1906@gmail.com', 'alif_kholik', 'alifkholik19'),
(2, 'ipan123@gmail.com', 'ipan', 'ipan123');

-- --------------------------------------------------------

--
-- Struktur dari tabel `barang`
--

CREATE TABLE `barang` (
  `Kode_Barang` varchar(11) NOT NULL,
  `Nama_Barang` varchar(50) NOT NULL,
  `Merk` varchar(25) NOT NULL,
  `Stock` int(11) NOT NULL,
  `Tanggal` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data untuk tabel `barang`
--

INSERT INTO `barang` (`Kode_Barang`, `Nama_Barang`, `Merk`, `Stock`, `Tanggal`) VALUES
('B005', 'Laptop Asus Zenbook flip', 'ASUS', 21, '2024-06-19'),
('B006', 'Macbook Pro M2 2024', 'Apple', 14, '2024-08-19'),
('BR07', 'Realme Narzo 50 a prime', 'Realme', 26, '2024-03-01'),
('BR08', 'Iphone 8 plus 64gb', 'Apple', 23, '2024-06-19'),
('BR09', 'meja', 'mebir', 7, '2024-07-23');

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_siswa`
--

CREATE TABLE `data_siswa` (
  `NIS` int(11) NOT NULL,
  `Nama` varchar(25) NOT NULL,
  `Kelas` varchar(25) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data untuk tabel `data_siswa`
--

INSERT INTO `data_siswa` (`NIS`, `Nama`, `Kelas`, `created_at`) VALUES
(1123, 'Alif Kholik', 'RM_223MA', '2024-06-29 19:49:50'),
(1234, 'rofi naon wh', '223mb', '2024-06-29 19:39:17'),
(2355, 'depi', '223ma', '2024-07-23 12:01:23'),
(12345, 'Chelvia', '223c', '2024-07-22 16:17:12');

-- --------------------------------------------------------

--
-- Struktur dari tabel `peminjaman`
--

CREATE TABLE `peminjaman` (
  `Id_Peminjaman` int(11) NOT NULL,
  `NIS` int(11) NOT NULL,
  `Kode_Barang` varchar(11) NOT NULL,
  `Jumlah_Pinjam` int(11) NOT NULL,
  `Status` varchar(15) NOT NULL,
  `Tanggal` date DEFAULT curdate(),
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data untuk tabel `peminjaman`
--

INSERT INTO `peminjaman` (`Id_Peminjaman`, `NIS`, `Kode_Barang`, `Jumlah_Pinjam`, `Status`, `Tanggal`, `created_at`) VALUES
(5, 1123, 'B006', 0, 'Dikembalikan', '2024-07-22', '2024-07-22 16:13:12'),
(6, 1234, 'B006', 0, 'Dikembalikan', '2024-07-22', '2024-07-22 16:13:35'),
(7, 12345, 'BR07', 0, 'Dikembalikan', '2024-07-22', '2024-07-22 16:17:35'),
(8, 2355, 'BR09', 0, 'Dikembalikan', '2024-07-23', '2024-07-23 12:02:08'),
(9, 2355, 'BR08', 0, 'Dikembalikan', '2024-07-23', '2024-07-23 12:11:08'),
(10, 2355, 'B005', 0, 'Dikembalikan', '2024-07-23', '2024-07-23 12:19:01'),
(12, 2355, 'B006', 0, 'Dikembalikan', '2024-07-23', '2024-07-23 12:29:46'),
(13, 2355, 'B006', 0, 'Dikembalikan', '2024-07-23', '2024-07-23 12:32:52'),
(15, 1123, 'B005', 0, 'Dikembalikan', '2024-07-29', '2024-07-29 15:43:47'),
(16, 1234, 'br09', 0, 'Dikembalikan', '2024-07-29', '2024-07-29 15:48:20');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `account`
--
ALTER TABLE `account`
  ADD PRIMARY KEY (`ID_User`);

--
-- Indeks untuk tabel `barang`
--
ALTER TABLE `barang`
  ADD PRIMARY KEY (`Kode_Barang`);

--
-- Indeks untuk tabel `data_siswa`
--
ALTER TABLE `data_siswa`
  ADD PRIMARY KEY (`NIS`);

--
-- Indeks untuk tabel `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD PRIMARY KEY (`Id_Peminjaman`),
  ADD KEY `NIS` (`NIS`),
  ADD KEY `Kode_Barang` (`Kode_Barang`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `account`
--
ALTER TABLE `account`
  MODIFY `ID_User` int(5) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT untuk tabel `peminjaman`
--
ALTER TABLE `peminjaman`
  MODIFY `Id_Peminjaman` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD CONSTRAINT `peminjaman_ibfk_1` FOREIGN KEY (`NIS`) REFERENCES `data_siswa` (`NIS`),
  ADD CONSTRAINT `peminjaman_ibfk_2` FOREIGN KEY (`Kode_Barang`) REFERENCES `barang` (`Kode_Barang`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
