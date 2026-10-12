package sptech.school.notificacao.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE = "notificacoes.queue";
    public static final String EXCHANGE = "notificacoes.exchange";
    public static final String ROUTING_KEY = "notificacoes.routingkey";

    @Bean
    public Queue notificacoesQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public DirectExchange notificacoesExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public Binding notificacoesBinding(Queue notificacoesQueue, DirectExchange notificacoesExchange) {
        return BindingBuilder.bind(notificacoesQueue)
                .to(notificacoesExchange)
                .with(ROUTING_KEY);
    }

    // Faz a conversão automática entre objetos Java e JSON nas mensagens.
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
