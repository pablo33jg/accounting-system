CREATE TABLE Empresas(
    Id INT NOT NULL IDENTITY(1,1),
    Nombre VARCHAR(100) NOT NULL,
    RegimenFiscalId INT,
    Rfc VARCHAR(20),
    PartnerId INT NOT NULL,
    TipoPersona INT NOT NULL,
    CreadoPorId INT,
    FechaCreacion DATETIME,
    ActualizadoPorId INT,
    FechaActualizacion DATETIME
)