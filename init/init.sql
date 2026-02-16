-- Create database
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'ecommercedb')
BEGIN
    CREATE DATABASE ecommercedb;
END
GO

-- Create login
IF NOT EXISTS (SELECT name FROM sys.sql_logins WHERE name = 'comuser')
BEGIN
    CREATE LOGIN comuser WITH PASSWORD = 'user@123';
END
GO

-- Create user in the database and assign db_owner
USE ecommercedb;
GO
IF NOT EXISTS (SELECT name FROM sys.database_principals WHERE name = 'comuser')
BEGIN
    CREATE USER comuser FOR LOGIN comuser;
    ALTER ROLE db_owner ADD MEMBER comuser;
END
GO
