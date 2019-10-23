IF OBJECT_ID (N'dbo.Cuentas', N'U') IS NOT NULL
    DROP TABLE dbo.Cuentas;
GO

CREATE TABLE Cuentas(
    Cuenta VARCHAR(20) NOT NULL,
    EmpresaId INT NOT NULL,
    Nombre VARCHAR(100) NOT NULL,
    Naturaleza INT NOT NULL,
    CuentaPadre VARCHAR(20) NULL,
    EsInicial BIT NOT NULL,
    EsDetalle BIT NOT NULL,
    EsDeResultados BIT NOT NULL,
    CodigoSat VARCHAR(6) NULL,
    CreadoPorId INT NULL,
    FechaCreacion DATETIME NULL,
    ActualizadoPorId INT NULL,
    FechaActualizacion DATETIME NULL,
    CONSTRAINT [PK_RolesDetalles] PRIMARY KEY CLUSTERED(
        [Cuenta] ASC,
        [EmpresaId] ASC
    )
 );