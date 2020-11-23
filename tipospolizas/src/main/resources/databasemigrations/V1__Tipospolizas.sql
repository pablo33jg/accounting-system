CREATE TABLE TiposPolizas(
    TipoId INT NOT NULL,
    EmpresaId INT NOT NULL,
    Tipo VARCHAR(3) NOT NULL,
    Descripcion VARCHAR(60) NOT NULL,
    CONSTRAINT [Pk_TiposPolizas] PRIMARY KEY CLUSTERED(
        TipoId ASC,
        EmpresaId ASC
    )
)