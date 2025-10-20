package technicaltask.technicaltask.util;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import technicaltask.technicaltask.exception.handler.ErrorResponseDto;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Обёртка для ApiResponses, чтобы избавиться от повторения кода в контроллере
 *
 * @author Nosko Alexey
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешный запрос."),
        @ApiResponse(responseCode = "400", description = "Неверный запрос. Данные не соответствуют требованиям валидации",
                content = {@Content(schema = @Schema(implementation = ErrorResponseDto.class))}),
        @ApiResponse(responseCode = "404", description = "Ресурс не найден. Запрошенный путь отсутствует в системе.",
                content = {@Content(schema = @Schema(implementation = ErrorResponseDto.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                content = {@Content(schema = @Schema(implementation = ErrorResponseDto.class))}),
})
public @interface HotelApiResponses {}
