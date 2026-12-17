-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost:3306
-- Tiempo de generación: 16-12-2026 a las 13:21:19
-- Versión del servidor: 5.7.24
-- Versión de PHP: 8.5.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `cyberzone`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `administratzaile`
--

CREATE TABLE `administratzaile` (
  `id_pertsona` int(11) NOT NULL,
  `rola` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `kontratazio_data` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `administratzaile`
--

INSERT INTO `administratzaile` (`id_pertsona`, `rola`, `kontratazio_data`) VALUES
(5, 'Harpidea', '2026-12-14'),
(6, 'Ez_Harpidea', '2026-10-07'),
(7, 'Harpidea', '2026-08-01'),
(8, 'Harpidea', '2026-11-14');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `aukeratu`
--

CREATE TABLE `aukeratu` (
  `id_pertsona` int(11) NOT NULL,
  `id_planak` int(11) NOT NULL,
  `data` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `aukeratu`
--

INSERT INTO `aukeratu` (`id_pertsona`, `id_planak`, `data`) VALUES
(5, 1, '2026-11-14'),
(8, 2, '2026-12-14'),
(6, 3, '2026-10-14'),
(7, 4, '2026-07-01');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `barne_hartu`
--

CREATE TABLE `barne_hartu` (
  `id_planak` int(11) NOT NULL,
  `id_inbentario` int(11) NOT NULL,
  `data` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `barne_hartu`
--

INSERT INTO `barne_hartu` (`id_planak`, `id_inbentario`, `data`) VALUES
(1, 1, '2026-10-01'),
(2, 2, '2026-10-01'),
(3, 3, '2026-10-01'),
(4, 4, '2026-10-01'),
(1, 5, '2026-10-01'),
(2, 6, '2026-10-01'),
(3, 7, '2026-10-01'),
(4, 8, '2026-10-01');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `daude`
--

CREATE TABLE `daude` (
  `id_kokapena` int(11) NOT NULL,
  `id_planak` int(11) NOT NULL,
  `data` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `daude`
--

INSERT INTO `daude` (`id_kokapena`, `id_planak`, `data`) VALUES
(1, 1, '2026-09-01'),
(2, 2, '2026-09-01'),
(3, 3, '2026-09-01'),
(4, 4, '2026-09-01');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `erabiltzaile`
--

CREATE TABLE `erabiltzaile` (
  `id_pertsona` int(11) NOT NULL,
  `erregistro_data` date DEFAULT NULL,
  `puntuak` int(11) DEFAULT '0',
  `egoera` varchar(10) COLLATE utf8mb4_unicode_ci DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `erabiltzaile`
--

INSERT INTO `erabiltzaile` (`id_pertsona`, `erregistro_data`, `puntuak`, `egoera`) VALUES
(5, '2026-11-14', 100, 'Aktiboa'),
(6, '2026-10-14', 200, 'Ez'),
(7, '2026-07-01', 500, 'Aktiboa'),
(8, '2026-12-14', 0, 'Aktiboa');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `inbentarioa`
--

CREATE TABLE `inbentarioa` (
  `id_inbentario` int(11) NOT NULL,
  `id_kokapena` int(11) DEFAULT NULL,
  `kant` int(11) DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `inbentarioa`
--

INSERT INTO `inbentarioa` (`id_inbentario`, `id_kokapena`, `kant`) VALUES
(1, 1, 5),
(2, 4, 4),
(3, 2, 6),
(4, 3, 3),
(5, 1, 2),
(6, 3, 2),
(7, 4, 2),
(8, 2, 2),
(9, 2, 4),
(10, 1, 3),
(11, 4, 5),
(12, 3, 4);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `jokuak`
--

CREATE TABLE `jokuak` (
  `id_inbentario` int(11) NOT NULL,
  `izena` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `generoa` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `pegi` int(11) DEFAULT NULL,
  `argitaletze_data` date DEFAULT NULL,
  `garatzailea` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `prezioa` decimal(5,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `jokuak`
--

INSERT INTO `jokuak` (`id_inbentario`, `izena`, `generoa`, `pegi`, `argitaletze_data`, `garatzailea`, `prezioa`) VALUES
(1, 'FC 27', 'Kirola', 3, '2025-09-26', 'EA Sports', 69.99),
(2, 'Zelda:Ocarina of Time', 'Fantasia', 3, '2025-06-05', 'Nintendo', 59.99),
(3, 'GTA 6', 'Akzioa', 16, '2021-12-08', 'Rockstar Games', 79.99),
(4, 'NBA 2K 27', 'Kirola', 7, '2001-06-19', '2K', 39.99);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `kokapena`
--

CREATE TABLE `kokapena` (
  `id_kokapena` int(11) NOT NULL,
  `izena` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `helbidea` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `herria` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `posta_kodea` char(5) COLLATE utf8mb4_unicode_ci DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `kokapena`
--

INSERT INTO `kokapena` (`id_kokapena`, `izena`, `helbidea`, `herria`, `posta_kodea`) VALUES
(1, 'Txurdinaga', 'Garaizar', 'Bilbao', '48004'),
(2, 'Txurdinaga', 'Artalandio', 'Bilbao', '48004'),
(3, 'Otxarkoaga', 'Langaran', 'Bilbao', '48004'),
(4, 'Otxarkoaga', 'Pau Casals', 'Bilbao', '48004');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `kontsolak`
--

CREATE TABLE `kontsolak` (
  `id_inbentario` int(11) NOT NULL,
  `izena` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `fabrikatzailea` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `serie_zk` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `egoera` varchar(10) COLLATE utf8mb4_unicode_ci DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `kontsolak`
--

INSERT INTO `kontsolak` (`id_inbentario`, `izena`, `fabrikatzailea`, `serie_zk`, `egoera`) VALUES
(5, 'PS5', 'Sony', '188', 'Stock'),
(6, 'Nintendo Switch 2', 'Nintendo', '202', 'Stock'),
(7, 'Xbox Series X', 'Microsoft', '654', 'Stock'),
(8, 'Sega Dreamcast', 'Sega', '987', 'Stock');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `osagaiak`
--

CREATE TABLE `osagaiak` (
  `id_inbentario` int(11) NOT NULL,
  `izena` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `mota` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `modelo` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `prezioa` decimal(5,2) DEFAULT NULL,
  `id_kontsola` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `osagaiak`
--

INSERT INTO `osagaiak` (`id_inbentario`, `izena`, `mota`, `modelo`, `prezioa`, `id_kontsola`) VALUES
(9, 'Funko POP', 'POP', 'FUNKO-01', 30.00, 7),
(10, 'VR Betaurrekoak', 'VR', 'PSVR2', 200.00, 5),
(11, 'BOLANTEA', '3600', 'G29', 200.00, 6),
(12, 'ENTZUNGAILUAK', 'PRO GAMER', 'LAP-X1', 60.00, 8);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pertsona`
--

CREATE TABLE `pertsona` (
  `id_pertsona` int(11) NOT NULL,
  `izena` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `abizena` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `nan` char(9) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `pasahitza` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `jaiotze_data` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `pertsona`
--

INSERT INTO `pertsona` (`id_pertsona`, `izena`, `abizena`, `nan`, `email`, `pasahitza`, `jaiotze_data`) VALUES
(5, 'Pedro', 'Lopez', '78543678L', 'Pedrop@gmail.com', '123456', '2016-12-01'),
(6, 'Raul', 'Sanchez', '46734567C', 'RaulS@email.com', '123670', '2017-12-02'),
(7, 'Aimar', 'Gonzalez', '32178958P', 'AGonzalez@email.com', '000000001', '2019-11-19'),
(8, 'Paco', 'Rodolfo', '09876543A', 'PacoR@email.com', '1277777', '2018-08-13');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `planak`
--

CREATE TABLE `planak` (
  `id_planak` int(11) NOT NULL,
  `izena` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `prezioa` decimal(5,2) DEFAULT NULL,
  `iraupen_egunak` int(11) DEFAULT NULL,
  `ekipamendu_mota` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `planak`
--

INSERT INTO `planak` (`id_planak`, `izena`, `prezioa`, `iraupen_egunak`, `ekipamendu_mota`) VALUES
(1, 'Auzo_Lagun', 0.00, 30, 'Oinarrizko PC/Kontsola Pack-a'),
(2, 'Txurdi_Garbi', 0.00, 27, 'Gaming Pack Osoa'),
(3, 'Eskola_Laguntza', 0.00, 25, 'Tokiko Jokalari Anitzeko Pack-a'),
(4, 'Elikagai_Sarea', 0.00, 24, 'VIP Txapelketa Pack-a');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `administratzaile`
--
ALTER TABLE `administratzaile`
  ADD PRIMARY KEY (`id_pertsona`);

--
-- Indices de la tabla `aukeratu`
--
ALTER TABLE `aukeratu`
  ADD PRIMARY KEY (`id_pertsona`,`id_planak`,`data`),
  ADD KEY `id_planak` (`id_planak`);

--
-- Indices de la tabla `barne_hartu`
--
ALTER TABLE `barne_hartu`
  ADD PRIMARY KEY (`id_planak`,`id_inbentario`,`data`),
  ADD KEY `id_inbentario` (`id_inbentario`);

--
-- Indices de la tabla `daude`
--
ALTER TABLE `daude`
  ADD PRIMARY KEY (`id_kokapena`,`id_planak`,`data`),
  ADD KEY `id_planak` (`id_planak`);

--
-- Indices de la tabla `erabiltzaile`
--
ALTER TABLE `erabiltzaile`
  ADD PRIMARY KEY (`id_pertsona`);

--
-- Indices de la tabla `inbentarioa`
--
ALTER TABLE `inbentarioa`
  ADD PRIMARY KEY (`id_inbentario`),
  ADD KEY `id_kokapena` (`id_kokapena`);

--
-- Indices de la tabla `jokuak`
--
ALTER TABLE `jokuak`
  ADD PRIMARY KEY (`id_inbentario`);

--
-- Indices de la tabla `kokapena`
--
ALTER TABLE `kokapena`
  ADD PRIMARY KEY (`id_kokapena`);

--
-- Indices de la tabla `kontsolak`
--
ALTER TABLE `kontsolak`
  ADD PRIMARY KEY (`id_inbentario`),
  ADD UNIQUE KEY `serie_zk` (`serie_zk`);

--
-- Indices de la tabla `osagaiak`
--
ALTER TABLE `osagaiak`
  ADD PRIMARY KEY (`id_inbentario`),
  ADD KEY `id_kontsola` (`id_kontsola`);

--
-- Indices de la tabla `pertsona`
--
ALTER TABLE `pertsona`
  ADD PRIMARY KEY (`id_pertsona`),
  ADD UNIQUE KEY `nan` (`nan`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Indices de la tabla `planak`
--
ALTER TABLE `planak`
  ADD PRIMARY KEY (`id_planak`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `inbentarioa`
--
ALTER TABLE `inbentarioa`
  MODIFY `id_inbentario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT de la tabla `kokapena`
--
ALTER TABLE `kokapena`
  MODIFY `id_kokapena` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `pertsona`
--
ALTER TABLE `pertsona`
  MODIFY `id_pertsona` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de la tabla `planak`
--
ALTER TABLE `planak`
  MODIFY `id_planak` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `administratzaile`
--
ALTER TABLE `administratzaile`
  ADD CONSTRAINT `administratzaile_ibfk_1` FOREIGN KEY (`id_pertsona`) REFERENCES `pertsona` (`id_pertsona`) ON DELETE CASCADE;

--
-- Filtros para la tabla `aukeratu`
--
ALTER TABLE `aukeratu`
  ADD CONSTRAINT `aukeratu_ibfk_1` FOREIGN KEY (`id_pertsona`) REFERENCES `erabiltzaile` (`id_pertsona`) ON DELETE CASCADE,
  ADD CONSTRAINT `aukeratu_ibfk_2` FOREIGN KEY (`id_planak`) REFERENCES `planak` (`id_planak`) ON DELETE CASCADE;

--
-- Filtros para la tabla `barne_hartu`
--
ALTER TABLE `barne_hartu`
  ADD CONSTRAINT `barne_hartu_ibfk_1` FOREIGN KEY (`id_planak`) REFERENCES `planak` (`id_planak`) ON DELETE CASCADE,
  ADD CONSTRAINT `barne_hartu_ibfk_2` FOREIGN KEY (`id_inbentario`) REFERENCES `inbentarioa` (`id_inbentario`) ON DELETE CASCADE;

--
-- Filtros para la tabla `daude`
--
ALTER TABLE `daude`
  ADD CONSTRAINT `daude_ibfk_1` FOREIGN KEY (`id_kokapena`) REFERENCES `kokapena` (`id_kokapena`) ON DELETE CASCADE,
  ADD CONSTRAINT `daude_ibfk_2` FOREIGN KEY (`id_planak`) REFERENCES `planak` (`id_planak`) ON DELETE CASCADE;

--
-- Filtros para la tabla `erabiltzaile`
--
ALTER TABLE `erabiltzaile`
  ADD CONSTRAINT `erabiltzaile_ibfk_1` FOREIGN KEY (`id_pertsona`) REFERENCES `pertsona` (`id_pertsona`) ON DELETE CASCADE;

--
-- Filtros para la tabla `inbentarioa`
--
ALTER TABLE `inbentarioa`
  ADD CONSTRAINT `inbentarioa_ibfk_1` FOREIGN KEY (`id_kokapena`) REFERENCES `kokapena` (`id_kokapena`);

--
-- Filtros para la tabla `jokuak`
--
ALTER TABLE `jokuak`
  ADD CONSTRAINT `jokuak_ibfk_1` FOREIGN KEY (`id_inbentario`) REFERENCES `inbentarioa` (`id_inbentario`) ON DELETE CASCADE;

--
-- Filtros para la tabla `kontsolak`
--
ALTER TABLE `kontsolak`
  ADD CONSTRAINT `kontsolak_ibfk_1` FOREIGN KEY (`id_inbentario`) REFERENCES `inbentarioa` (`id_inbentario`) ON DELETE CASCADE;

--
-- Filtros para la tabla `osagaiak`
--
ALTER TABLE `osagaiak`
  ADD CONSTRAINT `osagaiak_ibfk_1` FOREIGN KEY (`id_inbentario`) REFERENCES `inbentarioa` (`id_inbentario`) ON DELETE CASCADE,
  ADD CONSTRAINT `osagaiak_ibfk_2` FOREIGN KEY (`id_kontsola`) REFERENCES `kontsolak` (`id_inbentario`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
