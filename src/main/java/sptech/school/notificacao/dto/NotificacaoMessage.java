package sptech.school.notificacao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;

public record NotificacaoMessage(
        @NotBlank String telefone
) implements Serializable { }
