package com.daw.productos_deportivos_v1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CatalogoController {

    @GetMapping("/")
    public String index() {
        return "index";
    }
}
