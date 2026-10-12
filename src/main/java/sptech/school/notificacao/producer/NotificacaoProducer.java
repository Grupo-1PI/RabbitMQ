package sptech.school.notificacao.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import sptech.school.notificacao.config.RabbitMQConfig;
import sptech.school.notificacao.dto.NotificacaoMessage;

@Service
public class NotificacaoProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificacaoProducer.class);

    private final RabbitTemplate rabbitTemplate;

    public NotificacaoProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviar(NotificacaoMessage notificacao) {
        // O Producer publica a mensagem no Exchange.
        // A routing key determina para qual fila a mensagem será encaminhada.
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                notificacao
        );

        LOGGER.info("[PRODUCER] Notificacao enviada para o cliente: {}", notificacao.telefone());
    }
}
