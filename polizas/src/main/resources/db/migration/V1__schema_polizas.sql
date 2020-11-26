CREATE TABLE Polizas(
    EmpresaId INT NOT NULL,
    TipoId INT NOT NULL,
    Numero INT NOT NULL,
    Ejercicio INT NOT NULL,
    Periodo INT NOT NULL,
    Poliza VARCHAR(15) NOT NULL,
    Concepto VARCHAR(200) NOT NULL,
    Fecha DATETIME NOT NULL,
    UsuarioId INT NULL,
    FechaCreacion DATETIME NOT NULL,
    UsuarioModificacionId INT NULL,
    FechaModificacion DATETIME NOT NULL,
    CONSTRAINT [PK_Polizas] PRIMARY KEY CLUSTERED(
        [EmpresaId] ASC,
        [TipoId] ASC,
        [Numero] ASC,
        [Ejercicio] ASC,
        [Periodo] ASC
    )
);

CREATE TABLE PolizasDetalles(
    EmpresaId INT NOT NULL,
    TipoId INT NOT NULL,
    Numero INT NOT NULL,
    Ejercicio INT NOT NULL,
    Periodo INT NOT NULL,
    Consecutivo INT NOT NULL,
    Fecha DATETIME NOT NULL,
    Cuenta varchar(20) NOT NULL,
    DepartamentoId INT NULL,
    Uuid VARCHAR(32) NULL,
    Cargo FLOAT NOT NULL,
    Abono FLOAT NOT NULL,
    Poliza VARCHAR(15) NOT NULL,
    CONSTRAINT [PK_PolizasDeatalles] PRIMARY KEY CLUSTERED(
        [EmpresaId] ASC,
        [TipoId] ASC,
        [Numero] ASC,
        [Ejercicio] ASC,
        [Periodo] ASC,
        [Consecutivo] ASC
    )
)