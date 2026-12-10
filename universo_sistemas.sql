-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 01-02-2026 a las 21:11:07
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `universo_sistemas`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `planet`
--

CREATE TABLE `planet` (
  `id` int(11) NOT NULL,
  `gravity` double DEFAULT NULL,
  `has_rings` bit(1) DEFAULT NULL,
  `last_albedo_measurement` date DEFAULT NULL,
  `mass` double DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `number_of_moons` int(11) DEFAULT NULL,
  `radius` double DEFAULT NULL,
  `solar_system_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `planet`
--

INSERT INTO `planet` (`id`, `gravity`, `has_rings`, `last_albedo_measurement`, `mass`, `name`, `number_of_moons`, `radius`, `solar_system_id`) VALUES
(1, 3.7, b'0', '2023-01-15', 3.3011e23, 'Mercurio', 0, 2439.7, 52),
(2, 8.87, b'0', '2023-02-20', 4.8675e24, 'Venus', 0, 6051.8, 52),
(3, 9.8, b'0', '2024-01-01', 5.972e24, 'Tierra', 1, 6371, 52),
(4, 3.71, b'0', '2023-05-05', 6.4171e23, 'Marte', 2, 3389.5, 52),
(5, 24.79, b'1', '2022-11-30', 1.898e27, 'Júpiter', 95, 69911, 52),
(6, 10.44, b'1', '2023-10-10', 5.683e26, 'Saturno', 146, 58232, 52),
(7, 8.69, b'1', '2023-09-25', 8.681e25, 'Urano', 27, 25362, 52),
(8, 11.15, b'1', '2023-07-18', 1.024e26, 'Neptuno', 16, 24622, 52),
(9, 0.62, b'0', '2023-04-12', 1.309e22, 'Plutón', 5, 1188.3, 52),
(10, 0.45, b'0', '2012-01-21', 1.194e23, 'Draugr', 0, 1400, 53),
(11, 12.8, b'0', '2013-01-21', 2.568e25, 'Poltergeist', 1, 9400, 53),
(12, 11.2, b'0', '2014-01-21', 2.329e25, 'Phobetor', 2, 9100, 53),
(13, 0.08, b'0', '2002-02-10', 2.38e21, 'Lich-e', 3, 450, 53),
(14, 0.96, b'0', '2025-06-01', 8.6e22, 'Vulcan', 1, 940, 54),
(15, 0.67, b'0', '2025-06-01', 4.2e22, 'T\'Maris', 0, 630, 54),
(16, 1.26, b'0', '2025-06-01', 2.3e23, 'Sh\'velar', 2, 1350, 54),
(17, 1.07, b'1', '2025-06-01', 9.6e24, 'Kolaris', 18, 9100, 54),
(18, 1.06, b'1', '2025-06-01', 1.54e24, 'N\'Vareth', 7, 3800, 54),
(19, 3.7, b'0', '2023-01-15', 3.3011e23, 'Tatooine', 0, 2439.7, 55),
(20, 8.87, b'0', '2023-02-20', 4.8675e24, 'Arrakis', 0, 6051.8, 55),
(21, 9.8, b'0', '2024-01-01', 5.972e24, 'Pandora', 1, 6371, 55),
(22, 3.71, b'0', '2023-05-05', 6.4171e23, 'Solaris', 2, 3389.5, 55);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `solarsystem`
--

CREATE TABLE `solarsystem` (
  `id` int(11) NOT NULL,
  `radius` double DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `star_distance` double DEFAULT NULL,
  `star_name` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `solarsystem`
--

INSERT INTO `solarsystem` (`id`, `radius`, `name`, `star_distance`, `star_name`) VALUES
(52, 40, 'Sistema Solar', 0, 'Sol'),
(53, 0.46, 'Lich System', 700, 'Lich'),
(54, 990, 'Sistema Vulcano', 4.9, '40 Eridani A'),
(55, 2500, 'Sistema Imdb', 42, 'Helion');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `planet`
--
ALTER TABLE `planet`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKblrksyoyxoa72ut24sqqi088l` (`solar_system_id`);

--
-- Indices de la tabla `solarsystem`
--
ALTER TABLE `solarsystem`
  ADD PRIMARY KEY (`id`);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `planet`
--
ALTER TABLE `planet`
  ADD CONSTRAINT `FKblrksyoyxoa72ut24sqqi088l` FOREIGN KEY (`solar_system_id`) REFERENCES `solarsystem` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
