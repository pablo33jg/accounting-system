IF OBJECT_ID (N'dbo.Saldos', N'U') IS NOT NULL
    DROP TABLE dbo.Saldos;
GO

CREATE TABLE Saldos(
    Cuenta VARCHAR(20) NOT NULL,
    Ejercicio INT NOT NULL,
    Periodo INT NOT NULL,
    EmpresaId INT NOT NULL,
    SaldoCargo FLOAT NOT NULL,
    SaldoAbono FLOAT NOT NULL,
    CreadoPorId INT NULL,
    FechaCreacion DATETIME NULL,
    ActualizadoPorId INT NULL,
    FechaActualizacion DATETIME NULL,
    CONSTRAINT [PK_RolesDetalles] PRIMARY KEY CLUSTERED(
        [Cuenta] ASC,
        [Ejercicio] ASC,
        [Periodo] ASC,
        [EmpresaId] ASC
    )
 );