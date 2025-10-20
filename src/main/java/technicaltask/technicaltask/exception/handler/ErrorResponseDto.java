package technicaltask.technicaltask.exception.handler;


/**
 * DTO для представления сообщения об ошибке.
 * <p>
 * Используется для передачи сообщений об ошибках от сервисов или контроллеров.
 *
 * @param errorMessage
 */

public record ErrorResponseDto(String errorMessage) {
}