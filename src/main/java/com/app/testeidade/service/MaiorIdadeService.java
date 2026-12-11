package com.app.testeidade.service;

import com.app.testeidade.dto.MaiorIdadeResponse;
import com.app.testeidade.model.Consulta;
import com.app.testeidade.repository.ConsultaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MaiorIdadeService {

    private static final int IDADE_MINIMA = 18;

    private final ConsultaRepository consultaRepository;

    public MaiorIdadeResponse verificar(Integer idade) {
        boolean maiorDeIdade = idade >= IDADE_MINIMA;

        Consulta consulta = new Consulta(null, idade, maiorDeIdade, LocalDateTime.now());
        consultaRepository.save(consulta);

        return new MaiorIdadeResponse(idade, maiorDeIdade);
    }

}
