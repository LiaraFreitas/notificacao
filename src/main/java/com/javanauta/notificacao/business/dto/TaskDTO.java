package com.javanauta.notificacao.business.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.javanauta.notificacao.business.enums.NotificationStatus;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskDTO {

    private String id;
    @JsonProperty("descricao")
    private String description;
    @JsonProperty("nomeTarefa")
    private String taskName;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @JsonProperty("dataCriacao")
    private LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @JsonProperty("dataEvento")
    private LocalDateTime eventAt;
    @JsonProperty("emailUsuario")
    private String userEmail;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @JsonProperty("dataAlteracao")
    private LocalDateTime updatedAt;
    @JsonProperty("statusNotificacaoEnum")
    private NotificationStatus notificationStatus;
}
