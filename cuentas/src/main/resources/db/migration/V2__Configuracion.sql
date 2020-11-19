CREATE TABLE Configuracion(
    EmpresaId INT NOT NULL PRIMARY KEY,
    FormatoCuenta VARCHAR(25) NOT NULL,
    Length INT NOT NULL
 );

INSERT INTO Configuracion (EmpresaId, FormatoCuenta, Length) VALUES(1, '000-000-000', 9)