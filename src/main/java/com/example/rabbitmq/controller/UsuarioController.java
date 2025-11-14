package com.example.rabbitmq.controller;

import com.example.rabbitmq.dto.UsuarioDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/usuario")
public class UsuarioController {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping
    public void enviarMensagemFila(){
        UsuarioDTO usuarioDTO = new UsuarioDTO();
        usuarioDTO.setNome("Felipe");
        usuarioDTO.setSobrenome("Soschino");
        usuarioDTO.setCpf("17990466652");
        rabbitTemplate.convertAndSend("fila-ecommerce", usuarioDTO);

    }
}
