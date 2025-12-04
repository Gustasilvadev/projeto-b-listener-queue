package com.projetoB.GustavoMartins.ProjetoB.service;


import com.projetoB.GustavoMartins.ProjetoB.config.MQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class UppercaseListenerService {

    /**
     * Escuta a fila. O valor retornado é automaticamente enviado como resposta (Reply).
     * @param message O texto original.
     * @return O texto em MAIÚSCULAS.
     */
    @RabbitListener(queues = MQConfig.QUEUE_NAME)
    public String subscribe(String message) {
        System.out.println("Serviço B (Processor) recebeu: " + message);

        // Lógica de Negócio
        String uppercaseText = message.toUpperCase();

        System.out.println("Serviço B (Processor) enviando resposta: " + uppercaseText);

        // O valor de retorno é a resposta enviada ao remetente (Projeto A)
        return uppercaseText;
    }
}
