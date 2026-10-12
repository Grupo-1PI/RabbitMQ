package sptech.school.notificacao.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sptech.school.notificacao.dto.NotificacaoMessage;
import sptech.school.notificacao.producer.NotificacaoProducer;

@RestController
@RequestMapping("/notificacoes")
public class NotificacaoController {

    private final NotificacaoProducer notificacaoProducer;

    public NotificacaoController(NotificacaoProducer notificacaoProducer) {
        this.notificacaoProducer = notificacaoProducer;
    }

    @PostMapping
    public ResponseEntity<Void> enviar(@Valid @RequestBody NotificacaoMessage notificacao) {
        notificacaoProducer.enviar(notificacao);
        return ResponseEntity.ok().build();
    }
}
