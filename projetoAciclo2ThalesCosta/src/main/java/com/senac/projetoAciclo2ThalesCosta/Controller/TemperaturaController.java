package com.senac.projetoAciclo2ThalesCosta.Controller;

import com.senac.projetoAciclo2ThalesCosta.DTO.TemperaturaDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/temperatura")
public class TemperaturaController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange}")
    private String exchange;

    @Value("${rabbitmq.routingkey}")
    private String routingKey;

    @PostMapping("/enviar/{fahrenheit}")
    public String enviarTemperatura(@PathVariable double fahrenheit){
        rabbitTemplate.convertAndSend(exchange, routingKey, fahrenheit);
        return "Enviado para conversão: " + fahrenheit + "°F";
    }
}
