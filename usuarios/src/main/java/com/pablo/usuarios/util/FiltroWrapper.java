package com.pablo.usuarios.util;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import java.util.List;

@Builder
@Getter
@Setter
public class FiltroWrapper {

    @Tolerate
    FiltroWrapper(){}

    private Integer page;
    private Integer size;
    private List<Filtro> filtros;
    private List<SortModel> sortModel;
}
