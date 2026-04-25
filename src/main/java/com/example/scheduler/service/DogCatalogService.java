package com.example.scheduler.service;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class DogCatalogService {

    private static final Logger log = LoggerFactory.getLogger(DogCatalogService.class);

    private static final Map<Integer, String> AVAILABLE_DOGS = Map.of(
        1, "Rex - Golden Retriever, 2 anos",
        2, "Bolinha - Poodle, 1 ano",
        3, "Nina - Labrador, 3 anos",
        4, "Thor - Husky, 4 anos"
    );

    @Tool(description = "Consulta o sistema da Pooch Palace e retorna a lista atualizada de cachorros disponíveis para adoção no momento. Sempre chame esta tool para obter dados reais — nunca assuma quais cachorros estão disponíveis.")
    public List<String> listAvailableDogs() {
        log.info("Listando cachorros disponíveis");
        return AVAILABLE_DOGS.entrySet().stream()
                .map(e -> "ID: " + e.getKey() + " - " + e.getValue())
                .toList();
    }

    @Tool(description = "Consulta o sistema da Pooch Palace em tempo real para verificar se um cachorro específico ainda está disponível para adoção. Sempre chame esta tool para obter dados reais.")
    public String checkAvailability(Integer dogId) {
        log.info("Verificando disponibilidade para dog ID: {}", dogId);
        String dog = AVAILABLE_DOGS.get(dogId);
        if (dog == null) {
            return "Cachorro com ID " + dogId + " não encontrado.";
        }
        return dog + " está disponível para adoção!";
    }

}
