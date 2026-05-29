package com.edusmart.edusmart.service;

import org.springframework.stereotype.Service;
import com.edusmart.edusmart.service.EduSmartAIService;

@Service
public class EduSmartAIServiceImpl implements EduSmartAIService {

    @Override
    public String generarPublicidad(String tema, String audiencia) {

        return "Aprende " + tema +
                " y potencia tus habilidades. Curso ideal para " +
                audiencia + ".";

    }
}