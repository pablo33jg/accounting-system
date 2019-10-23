IF OBJECT_ID('dbo.Usuarios') IS NULL
BEGIN
   CREATE TABLE Personas(
    Id INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    NombreCompleto VARCHAR(300) NOT NULL,
    PrimerNombre VARCHAR(100) NULL,
    SegundoNombre VARCHAR(60) NULL,
    ApellidoPaterno VARCHAR(60) NULL,
    ApellidoMaterno VARCHAR(60) NULL,
    Tipo INT NOT NULL,
    CorreoElectronico VARCHAR(100) NULL,
    Estado INT NOT NULL DEFAULT 1,
    RolId INT NULL,
    UserName VARCHAR(60) NULL,
    AuthToken VARCHAR(40) NULL,
    TokenExpires DATETIME NULL,
    Pwd VARCHAR(300) NULL,
    FechaCreacion DATETIME NULL,
    CreadoPorId INT NULL,
    FechaActualizacion DATETIME NULL,
    ActualizadoPorId INT NULL,
 )
END