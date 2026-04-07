-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jan 28, 2026 at 01:44 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `ems_db`
--
CREATE DATABASE IF NOT EXISTS `ems_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `ems_db`;

-- --------------------------------------------------------

--
-- Table structure for table `attendence`
--

CREATE TABLE `attendence` (
  `attend_id` int(10) NOT NULL,
  `emp_id` int(10) NOT NULL,
  `sal_id` int(10) NOT NULL,
  `working_days` int(10) NOT NULL,
  `days_present` int(10) NOT NULL,
  `leave_taken` int(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `attendence`
--

INSERT INTO `attendence` (`attend_id`, `emp_id`, `sal_id`, `working_days`, `days_present`, `leave_taken`) VALUES
(1, 1, 1, 26, 26, 0);

-- --------------------------------------------------------

--
-- Table structure for table `employees`
--

CREATE TABLE `employees` (
  `emp_id` int(10) NOT NULL,
  `emp_name` varchar(30) NOT NULL,
  `emp_contact` varchar(10) NOT NULL,
  `emp_address` text NOT NULL,
  `emp_post` varchar(20) NOT NULL,
  `emp_department` varchar(20) NOT NULL,
  `sal_id` int(10) NOT NULL,
  `no_of_leaves` int(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `employees`
--

INSERT INTO `employees` (`emp_id`, `emp_name`, `emp_contact`, `emp_address`, `emp_post`, `emp_department`, `sal_id`, `no_of_leaves`) VALUES
(1, 'manthan', '6548791230', 'this is his address, do with it what you can ', 'intern', 'IT', 1, 5),
(2, 'devang', '7894561230', 'thoyana', 'juniot engineer', 'IT', 2, 8);

-- --------------------------------------------------------

--
-- Table structure for table `salary`
--

CREATE TABLE `salary` (
  `sal_id` int(10) NOT NULL,
  `emp_id` int(10) NOT NULL,
  `sal_base` int(15) NOT NULL,
  `ebi` int(15) NOT NULL,
  `gross_salary` int(15) NOT NULL,
  `net_salary` int(15) NOT NULL,
  `tax_and_pf` int(15) NOT NULL,
  `attend_id` int(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `salary`
--

INSERT INTO `salary` (`sal_id`, `emp_id`, `sal_base`, `ebi`, `gross_salary`, `net_salary`, `tax_and_pf`, `attend_id`) VALUES
(1, 1, 5000, 1000, 6000, 5500, 500, 1);

-- --------------------------------------------------------

--
-- Table structure for table `sys_user`
--

CREATE TABLE `sys_user` (
  `user_id` int(5) NOT NULL,
  `user_name` varchar(30) NOT NULL,
  `user_contact` varchar(10) NOT NULL,
  `user_email` varchar(50) NOT NULL,
  `user_password` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `sys_user`
--

INSERT INTO `sys_user` (`user_id`, `user_name`, `user_contact`, `user_email`, `user_password`) VALUES
(1, 'krupal', '7894561230', 'hello123@gmail.com', 'bojji123'),
(2, 'krunal', '7894561230', 'krunal@yahoo.com', 'krunal1234'),
(3, 'harish', '7894561230', 'harebanga@yahoo.in', 'harishoriginal'),
(4, 'jaydeep', '7894561230', 'jaydeep@gmail.com', 'jaydeep123');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `attendence`
--
ALTER TABLE `attendence`
  ADD PRIMARY KEY (`attend_id`);

--
-- Indexes for table `employees`
--
ALTER TABLE `employees`
  ADD PRIMARY KEY (`emp_id`);

--
-- Indexes for table `salary`
--
ALTER TABLE `salary`
  ADD PRIMARY KEY (`sal_id`);

--
-- Indexes for table `sys_user`
--
ALTER TABLE `sys_user`
  ADD PRIMARY KEY (`user_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `sys_user`
--
ALTER TABLE `sys_user`
  MODIFY `user_id` int(5) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
