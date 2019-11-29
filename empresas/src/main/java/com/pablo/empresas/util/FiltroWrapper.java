package com.pablo.empresas.util;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@Builder
@Getter
@Setter
public class FiltroWrapper {

    @Tolerate
    FiltroWrapper(){}

    @NotNull
    private Integer page;
    @NotNull
    private Integer size;
    @Valid
    private List<Filtro> filtros;
    private List<SortModel> sortModel;
}
