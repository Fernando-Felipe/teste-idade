package com.app.testeidade.service;

import com.app.testeidade.dto.MaiorIdadeResponse;
import com.app.testeidade.repository.ConsultaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class MaiorIdadeServiceTest {

    @Mock
    private ConsultaRepository consultaRepository;

    @InjectMocks
    private MaiorIdadeService maiorIdadeService;

    @Test
    @DisplayName("17 anos não é maior de idade")
    void idade17NaoEhMaiorDeIdade() {
        MaiorIdadeResponse resposta = maiorIdadeService.verificar(17);

        assertFalse(resposta.maiorDeIdade());
    }

    @Test
    @DisplayName("18 anos é maior de idade")
    void idade18EhMaiorDeIdade() {
        MaiorIdadeResponse resposta = maiorIdadeService.verificar(18);

        assertTrue(resposta.maiorDeIdade());
    }

    @Test
    @DisplayName("19 anos é maior de idade")
    void idade19EhMaiorDeIdade() {
        MaiorIdadeResponse resposta = maiorIdadeService.verificar(19);

        assertTrue(resposta.maiorDeIdade());
    }

    @Test
    @DisplayName("0 anos não é maior de idade")
    void idade0NaoEhMaiorDeIdade() {
        MaiorIdadeResponse resposta = maiorIdadeService.verificar(0);

        assertFalse(resposta.maiorDeIdade());
    }
}
