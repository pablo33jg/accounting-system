CREATE TABLE Consecutivos(
    EmpresaId INT NOT NULL,
    TipoId INT NOT NULL,
    Ejercicio INT NOT NULL,
    Periodo INT NOT NULL,
    Consecutivo INT NOT NULL,
    CONSTRAINT [Pk_Consecutivos] PRIMARY KEY CLUSTERED(
        EmpresaId ASC,
        TipoId ASC,
        Ejercicio ASC,
        Periodo ASC
    )
)

INSERT INTO Consecutivos(EmpresaId, TipoId, Ejercicio, Periodo, Consecutivo) VALUES(1, 1 , 2020, 11, 1)