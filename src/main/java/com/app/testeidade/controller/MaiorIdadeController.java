package com.app.testeidade.controller;

import com.app.testeidade.dto.MaiorIdadeResponse;
import com.app.testeidade.service.MaiorIdadeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/maioridade")
@RequiredArgsConstructor
public class MaiorIdadeController {

    private final MaiorIdadeService maiorIdadeService;

    @GetMapping
    public MaiorIdadeResponse verificar(@RequestParam Integer idade){
        return maiorIdadeService.verificar(idade);
    }
}
