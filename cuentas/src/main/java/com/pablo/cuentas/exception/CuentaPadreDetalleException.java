package com.pablo.cuentas.exception;

public class CuentaPadreDetalleException extends RuntimeException {

    public CuentaPadreDetalleException(String cuentaPadre) {
        super(String.format("No se pueden agregar cuentas hijo a una cuenta detalle %s", cuentaPadre));
    }
}
