-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 05 Jun 2026 pada 01.09
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_citra`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `tbl_login`
--

CREATE TABLE `tbl_login` (
  `id_admin` int(11) NOT NULL,
  `un` varchar(30) NOT NULL,
  `pw` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `tbl_login`
--

INSERT INTO `tbl_login` (`id_admin`, `un`, `pw`) VALUES
(1, 'vegy', '131106'),
(2, 'rama', '123456');

-- --------------------------------------------------------

--
-- Struktur dari tabel `tbl_pembelian`
--

CREATE TABLE `tbl_pembelian` (
  `id_pembelian` int(11) NOT NULL,
  `nm_pembeli` varchar(255) NOT NULL,
  `kd_produk` varchar(10) NOT NULL,
  `alamat` text NOT NULL,
  `tanggal` date NOT NULL,
  `harga` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `tbl_pembelian`
--

INSERT INTO `tbl_pembelian` (`id_pembelian`, `nm_pembeli`, `kd_produk`, `alamat`, `tanggal`, `harga`) VALUES
(1, 'Ardana', 'K001', 'JL Asmah RT2/RW1 Pangkal Balam', '2026-06-04', 2000000),
(3, 'Ronal', 'KA001', 'JL Land of Dawn RT10/RW4 Kampung Keramat', '2026-06-05', 500000),
(4, 'Celestia', 'TV001', 'JL Kangenan RT4/RW2 Desa Mantan', '2026-06-05', 6999000),
(5, 'Bayu', 'AC001', 'JL Raya Balun Ijuk Kos Griya, Merawang', '2026-06-05', 3899000),
(7, 'Prabowo', 'K002', 'JL Persiden Istana Merdeka', '2026-06-05', 8500000),
(8, 'Huzan', 'MC001', 'JL Letupan Aik Keramat, Kampung Duren', '2026-06-05', 2500000);

-- --------------------------------------------------------

--
-- Struktur dari tabel `tbl_produk`
--

CREATE TABLE `tbl_produk` (
  `id_produk` int(11) NOT NULL,
  `kd_produk` varchar(10) NOT NULL,
  `nm_produk` varchar(255) NOT NULL,
  `merek` varchar(225) NOT NULL,
  `kategori` varchar(225) NOT NULL,
  `harga` int(11) NOT NULL,
  `stok` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `tbl_produk`
--

INSERT INTO `tbl_produk` (`id_produk`, `kd_produk`, `nm_produk`, `merek`, `kategori`, `harga`, `stok`) VALUES
(1, 'K001', 'Kulkas LG 2 Pintu Black', 'LG', 'Kulkas', 2000000, 4),
(5, 'MC001', 'Mesin Cuci 1 Tabung Zeromatic Laguna', 'Polytron', 'Mesin Cuci', 2500000, 5),
(6, 'TV001', 'Google SMART TV 43 INCH 4K UHD', 'SONY', 'Televisi', 6999000, 6),
(7, 'KA001', 'Kipas Angin Turbo 5 Level', 'Panasonic', 'Kipas Angin', 500000, 10),
(8, 'K002', 'Kulkas Side by Side 4 Pintu', 'Sharp', 'Kulkas', 8500000, 3),
(9, 'Bl001', 'Blender Juicer 2 in 1', 'Philips', 'Blender', 650000, 12),
(10, 'AC001', 'AC Split 1/2 PK Low Watt', 'Daikin', 'AC', 3899000, 8),
(14, 'X2221', 'sdda1', 'toya1', 'Rice Cooker', 5333331, 81);

-- --------------------------------------------------------

--
-- Struktur dari tabel `tbl_suply`
--

CREATE TABLE `tbl_suply` (
  `id_suppl` int(11) NOT NULL,
  `nm_suppl` varchar(100) NOT NULL,
  `no_telp` varchar(20) NOT NULL,
  `alamat` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `tbl_suply`
--

INSERT INTO `tbl_suply` (`id_suppl`, `nm_suppl`, `no_telp`, `alamat`) VALUES
(1, 'PT Polytron Jakarta', '083122212728', 'Wisma Barito Pacific II, Jl. Letjen S. Parman Kav. 60, Palmerah, Jakarta Barat'),
(3, 'Sharp Indonesia Cabang Palembang', '082141112366', 'Jl. Sudirman No. 88, Palembang'),
(4, 'Maju Jaya Grosir TV', '085211223344', 'Jl. Selindung Baru No. 17, Pangkalpinang'),
(5, 'CV Global Teknologi', '081234567890', 'Jl. Asia Afrika No. 45, Bandung');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `tbl_login`
--
ALTER TABLE `tbl_login`
  ADD PRIMARY KEY (`id_admin`);

--
-- Indeks untuk tabel `tbl_pembelian`
--
ALTER TABLE `tbl_pembelian`
  ADD PRIMARY KEY (`id_pembelian`);

--
-- Indeks untuk tabel `tbl_produk`
--
ALTER TABLE `tbl_produk`
  ADD PRIMARY KEY (`id_produk`);

--
-- Indeks untuk tabel `tbl_suply`
--
ALTER TABLE `tbl_suply`
  ADD PRIMARY KEY (`id_suppl`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `tbl_login`
--
ALTER TABLE `tbl_login`
  MODIFY `id_admin` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT untuk tabel `tbl_pembelian`
--
ALTER TABLE `tbl_pembelian`
  MODIFY `id_pembelian` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT untuk tabel `tbl_produk`
--
ALTER TABLE `tbl_produk`
  MODIFY `id_produk` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT untuk tabel `tbl_suply`
--
ALTER TABLE `tbl_suply`
  MODIFY `id_suppl` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
