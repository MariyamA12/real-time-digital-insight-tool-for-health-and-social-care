CREATE DATABASE IF NOT EXISTS Team9;

USE Team9;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS user_roles;
DROP TABLE IF EXISTS roles;
DROP TABLE IF EXISTS placement_facility;
DROP TABLE IF EXISTS facility;
DROP TABLE IF EXISTS placement;
SET FOREIGN_KEY_CHECKS = 1;


-- Create the 'roles' table
CREATE TABLE IF NOT EXISTS roles (
         RoleID int  PRIMARY KEY,
         Name varchar(255) NOT NULL
);


CREATE TABLE IF NOT EXISTS user_roles (
          ID int NOT NULL AUTO_INCREMENT,
          Username varchar(255) NOT NULL,
          RoleID int NOT NULL,
          PRIMARY KEY (ID),
          FOREIGN KEY (Username) REFERENCES users(Username) ON DELETE CASCADE,
          FOREIGN KEY (RoleID) REFERENCES roles(RoleID) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS placement (
         PlacementID int NOT NULL AUTO_INCREMENT,
         PlacementName varchar(255) NOT NULL,
         PlacementLocation varchar(255) NOT NULL,
         PlacementCapacity int NOT NULL,
         PlacementType varchar(255) NOT NULL,
         PlacementPhone varchar(255) NOT NULL,
         PlacementEmail varchar(255) NOT NULL,
         PlacementAddress varchar(255) NOT NULL,
         PlacementPostcode varchar(255) NOT NULL,
         SubmittedBy VARCHAR(255) NOT NULL DEFAULT 'user1',
         PRIMARY KEY (PlacementID)
);
CREATE TABLE IF NOT EXISTS facility (
        id INT AUTO_INCREMENT PRIMARY KEY,
        placementID INT NOT NULL,
        facilityName VARCHAR(255) NOT NULL,
        FOREIGN KEY (placementID) REFERENCES placement(placementID)
);
-- Create the 'user_approvals' table
CREATE TABLE IF NOT EXISTS user_approvals (
          id INT AUTO_INCREMENT PRIMARY KEY,
          username VARCHAR(255) NOT NULL UNIQUE,
          password VARCHAR(255) NOT NULL,
          status VARCHAR(20) DEFAULT 'Pending',
          roleID INT,
          FOREIGN KEY (roleID) REFERENCES roles(RoleID)
);
-- Create the 'users' table
CREATE TABLE IF NOT EXISTS users (
         id INT AUTO_INCREMENT PRIMARY KEY,
         Username varchar(255) NOT NULL UNIQUE,
         Password varchar(255) NOT NULL,
         status varchar (20) default 'Approved',
         RoleID int,
         FOREIGN KEY (RoleID) REFERENCES roles(RoleID)
);



