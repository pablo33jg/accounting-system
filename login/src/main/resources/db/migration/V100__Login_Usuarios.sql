IF OBJECT_ID (N'dbo.Usuarios', N'U') IS NOT NULL
    DROP TABLE dbo.Usuarios;
GO

CREATE TABLE Usuarios(
    Id INT NOT NULL IDENTITY(1,1),
    NombreCompleto VARCHAR(300) NULL,
    EmpresaId INT NOT NULL,
    UserName VARCHAR(10) NULL,
    Pwd VARCHAR(300) NULL,
    AuthToken VARCHAR(40) NULL,
    CorreoElectronico VARCHAR(200) NULL,
    RolId INT NULL,
    TokenExpires DATETIME NULL,
    Tipo INT NOT NULL,
    CreadoPorId INT NULL,
    FechaCreacion DATETIME NULL,
    ActualizadoPorId INT NULL,
    FechaActualizacion DATETIME NULL
);

GO

IF OBJECT_ID (N'dbo.Roles', N'U') IS NOT NULL
    DROP TABLE dbo.Roles;
GO

CREATE TABLE Roles(
    Id INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    Nombre VARCHAR(50) NOT NULL
 );

 GO

 IF OBJECT_ID (N'dbo.RolesDetalles', N'U') IS NOT NULL
    DROP TABLE dbo.RolesDetalles;
GO

CREATE TABLE RolesDetalles(
    RolId INT NOT NULL,
    AccionId INT NOT NULL,
    CONSTRAINT [PK_RolesDetalles] PRIMARY KEY CLUSTERED(
        [RolId] ASC,
        [AccionId] ASC
    )
 );

GO

IF OBJECT_ID (N'dbo.Nonce', N'U') IS NOT NULL
    DROP TABLE dbo.Nonce;
GO

CREATE TABLE Nonce(
    Id INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    Nonce VARCHAR(20) NOT NULL,
    UsuarioId INT NOT NULL
);

INSERT INTO Roles (Nombre) VALUES ('Administradores')

GO

INSERT INTO Usuarios (NombreCompleto, EmpresaId, UserName, Pwd, RolId, tipo, CorreoElectronico, AuthToken, TokenExpires)
SELECT 'Administrador', 1, 'admin', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918', Id, 5, 'kw_z@hotmail.com',
'00000000-0000-0000-0000-000000000000', '2030-12-31 00:00:00.000' FROM Roles
WHERE Nombre = 'Administradores'