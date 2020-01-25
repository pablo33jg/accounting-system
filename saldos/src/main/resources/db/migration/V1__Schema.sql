CREATE TABLE Saldos(
    Cuenta VARCHAR(20) NOT NULL,
    EmpresaId INT NOT NULL,
    Ejercicio INT NOT NULL,
    Periodo INT NOT NULL,
    Cargo FLOAT NULL,
    Abono FLOAT NULL,
    CONSTRAINT [PK_Saldos] PRIMARY KEY CLUSTERED(
        [Cuenta] ASC,
        [EmpresaId] ASC,
        [Ejercicio] ASC,
        [Periodo] ASC
    )
)