package com.example.rabbitmq.service;

import com.example.rabbitmq.dto.UsuarioDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AtendimentoFilaService {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = "fila-ecommerce")
    private void atenderFila(UsuarioDTO usuarioDTO){
        System.out.println(usuarioDTO.getNome() + " " + usuarioDTO.getSobrenome());
    }
}
