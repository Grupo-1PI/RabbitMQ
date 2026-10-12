package sptech.school.notificacao.consumer;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import sptech.school.notificacao.config.RabbitMQConfig;
import sptech.school.notificacao.dto.NotificacaoMessage;

@Component
public class NotificacaoConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificacaoConsumer.class);

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.phone.number}")
    private String twilioPhoneNumber;

    @Value("${twilio.content.sid}")
    private String contentSid;

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receber(NotificacaoMessage notificacao) {
        LOGGER.info("\n========== CONSUMER ==========");
        LOGGER.info("Notificacao recebida do RabbitMQ");
        LOGGER.info("Telefone: {}", notificacao.telefone());
        LOGGER.info("==============================\n");

        enviarWhatsApp(notificacao);
    }

    private void enviarWhatsApp(NotificacaoMessage notificacao) {
        try {
            Twilio.init(accountSid, authToken);

            Message message = Message.creator(
                new PhoneNumber("whatsapp:" + notificacao.telefone()),
                new PhoneNumber("whatsapp:" + twilioPhoneNumber),
                (String) null
            )
            .setContentSid(contentSid)
            .create();

            LOGGER.info("[TWILIO] WhatsApp enviado com sucesso - SID: {}",message.getSid());
        } catch (Exception e) {
            LOGGER.error("[TWILIO] Erro ao enviar WhatsApp", e);
            throw new RuntimeException("Falha ao enviar notificação via WhatsApp", e);
        }
    }
}