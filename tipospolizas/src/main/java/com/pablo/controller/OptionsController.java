package com.pablo.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Options;
import io.micronaut.http.annotation.PathVariable;

import javax.annotation.Nullable;

@Controller("/")
public class OptionsController {

    @Options("{/path:.*}")
    @SuppressWarnings("unused")
    void handleOptions(@Nullable @PathVariable String path) {
        // let the cors filter do its job
    }
}
