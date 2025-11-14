-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 14-11-2025 a las 22:13:44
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
-- Base de datos: `recipe_api`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `recipe_record`
--

CREATE TABLE `recipe_record` (
  `id` int(11) NOT NULL,
  `codigoRegistro` varchar(50) NOT NULL,
  `mealId` varchar(50) DEFAULT NULL,
  `nombreReceta` varchar(255) NOT NULL,
  `categoria` varchar(100) DEFAULT NULL,
  `area` varchar(100) DEFAULT NULL,
  `instrucciones` text DEFAULT NULL,
  `ingredientes` text DEFAULT NULL,
  `medidas` text DEFAULT NULL,
  `imagenUrl` varchar(512) DEFAULT NULL,
  `videoUrl` varchar(512) DEFAULT NULL,
  `nombreCocinero` varchar(100) DEFAULT NULL,
  `emailCocinero` varchar(150) DEFAULT NULL,
  `dificultad` varchar(50) DEFAULT NULL,
  `tiempoPreparacion` int(11) DEFAULT NULL,
  `porciones` int(11) DEFAULT NULL,
  `calificacion` int(11) DEFAULT NULL,
  `notas` text DEFAULT NULL,
  `preparado` tinyint(1) DEFAULT 0,
  `fechaPreparacion` date DEFAULT NULL,
  `fechaRegistro` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `recipe_record`
--

INSERT INTO `recipe_record` (`id`, `codigoRegistro`, `mealId`, `nombreReceta`, `categoria`, `area`, `instrucciones`, `ingredientes`, `medidas`, `imagenUrl`, `videoUrl`, `nombreCocinero`, `emailCocinero`, `dificultad`, `tiempoPreparacion`, `porciones`, `calificacion`, `notas`, `preparado`, `fechaPreparacion`, `fechaRegistro`) VALUES
(1, 'RC-0001', '52772', 'Teriyaki Chicken Casserole', 'Chicken', 'Japanese', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 45, 4, 8, NULL, 0, NULL, '2025-11-14 20:59:23'),
(2, 'RC-BE529327', '53140', 'Matambre a la Pizza', 'Beef', 'Argentinian', 'Prepare the Steak: Season the steak with salt and pepper. Grill one side until half-cooked.\nAdd Toppings: Spread tomato sauce over the cooked side, then add cheese, oregano, and olives.\nFinish Grilling: Grill until the cheese is melted and bubbly.\nServe: Slice and serve hot.\nPro Tips:\n\nTenderize the matambre by scoring it lightly on both sides. This helps it cook more evenly and absorb the flavors.\nPrecook the matambre on the grill before adding the toppings to ensure it\'s fully cooked without burning the cheese.', 'Beef Flank Steak,Tomato Sauce,Mozzarella,Oregano,Green Olives,Salt,Pepper', '1 kg,200g,200g,1 tbsp,100g ,To taste,To taste', 'https://www.themealdb.com/images/media/meals/wf49qs1763075222.jpg', 'https://www.youtube.com/watch?v=X5UxDaNHD30', 'carlos valderrama', 'carlos@gmail.com', 'Fácil', 10, 10, 10, '', 1, '2025-11-14', '2025-11-14 21:11:35');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `recipe_record`
--
ALTER TABLE `recipe_record`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `codigoRegistro` (`codigoRegistro`),
  ADD KEY `idx_recipe_nombre` (`nombreReceta`),
  ADD KEY `idx_recipe_categoria` (`categoria`),
  ADD KEY `idx_recipe_area` (`area`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `recipe_record`
--
ALTER TABLE `recipe_record`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
