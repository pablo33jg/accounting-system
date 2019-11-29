package com.pablo.empresas.util;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import java.util.List;

@Builder
@Getter
@Setter
public class ResponseListWrapper<T> {

    @Tolerate
    public ResponseListWrapper(){}
    private Long total;
    private List<T> data;
}
