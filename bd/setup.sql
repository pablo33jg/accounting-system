IF NOT EXISTS
    (SELECT name
     FROM master.sys.server_principals
     WHERE name = 'adminu')
BEGIN
  CREATE LOGIN adminu WITH PASSWORD = '3124ep5U1'

  CREATE USER adminu FOR LOGIN adminu

  ALTER SERVER ROLE sysadmin ADD MEMBER adminu
END

GO

IF NOT EXISTS
    (SELECT name
     FROM master.sys.server_principals
     WHERE name = 'cuentasu')
BEGIN
  CREATE LOGIN cuentasu WITH PASSWORD = '3124ep5C1'

  CREATE USER cuentasu FOR LOGIN cuentasu

  ALTER SERVER ROLE sysadmin ADD MEMBER cuentasu
END

GO

IF NOT EXISTS
    (SELECT name
     FROM master.sys.server_principals
     WHERE name = 'cuentasp')
BEGIN
  CREATE LOGIN cuentasp WITH PASSWORD = '3124Password'

  CREATE USER cuentasp FOR LOGIN cuentasp

  ALTER SERVER ROLE sysadmin ADD MEMBER cuentasp
END

GO

IF NOT EXISTS
    (SELECT name
     FROM master.sys.server_principals
     WHERE name = 'empresasu')
BEGIN
  CREATE LOGIN empresasu WITH PASSWORD = '3124ep5E1'
  CREATE USER empresasu FOR LOGIN empresasu
  ALTER SERVER ROLE sysadmin ADD MEMBER empresasu
END

GO

IF NOT EXISTS (SELECT name FROM master.dbo.sysdatabases
WHERE '[' + name + ']' = 'cuentas'
OR name = 'cuentas')
BEGIN
  CREATE DATABASE cuentas
END

GO

IF NOT EXISTS (SELECT name FROM master.dbo.sysdatabases
WHERE '[' + name + ']' = 'cuentaspruebas'
OR name = 'cuentaspruebas')
BEGIN
  CREATE DATABASE cuentaspruebas
END

GO

IF NOT EXISTS (SELECT name FROM master.dbo.sysdatabases
WHERE '[' + name + ']'  = 'usuarios'
OR name = 'usuarios')
BEGIN
  CREATE DATABASE usuarios
END

GO

IF NOT EXISTS (SELECT name FROM master.dbo.sysdatabases
WHERE '[' + name + ']'  = 'empresas'
OR name = 'empresas')
BEGIN
  CREATE DATABASE empresas
END

GO

IF NOT EXISTS (SELECT name FROM master.dbo.sysdatabases
WHERE '[' + name + ']' = 'saldos'
or name = 'saldos')
BEGIN
  CREATE DATABASE saldos
END

GO

IF NOT EXISTS (SELECT name FROM master.sys.server_principals WHERE name = 'saldosu')
BEGIN
  CREATE LOGIN saldosu WITH PASSWORD = '3124ep5S1'
  CREATE USER saldosu FOR LOGIN saldosu
  ALTER SERVER ROLE sysadmin ADD MEMBER saldosu
END

GO

IF NOT EXISTS (SELECT name FROM master.dbo.sysdatabases
WHERE '[' + name + ']' = 'polizas'
or name = 'polizas')
BEGIN
  CREATE DATABASE polizas
END

GO

IF NOT EXISTS (SELECT name FROM master.sys.server_principals WHERE name = 'polizasu')
BEGIN
  CREATE LOGIN polizasu WITH PASSWORD = '3124ep5P1'
  CREATE USER polizasu FOR LOGIN polizasu
  ALTER SERVER ROLE sysadmin ADD MEMBER polizasu
END

IF NOT EXISTS (SELECT name FROM master.dbo.sysdatabases
WHERE '[' + name + ']' = 'tipospolizas'
or name = 'tipospolizas')
BEGIN
  CREATE DATABASE tipospolizas
END

GO

IF NOT EXISTS (SELECT name FROM master.sys.server_principals WHERE name = 'tiposu')
BEGIN
  CREATE LOGIN tiposu WITH PASSWORD = '3124ep5T1'
  CREATE USER tiposu FOR LOGIN tiposu
  ALTER SERVER ROLE sysadmin ADD MEMBER tiposu
END

IF NOT EXISTS (SELECT name FROM master.dbo.sysdatabases
WHERE '[' + name + ']' = 'modulos'
or name = 'modulos')
BEGIN
  CREATE DATABASE modulos
END

GO

IF NOT EXISTS (SELECT name FROM master.sys.server_principals WHERE name = 'modulosu')
BEGIN
  CREATE LOGIN modulosu WITH PASSWORD = '3124ep5M1'
  CREATE USER modulosu FOR LOGIN modulosu
  ALTER SERVER ROLE sysadmin ADD MEMBER modulosu
END
