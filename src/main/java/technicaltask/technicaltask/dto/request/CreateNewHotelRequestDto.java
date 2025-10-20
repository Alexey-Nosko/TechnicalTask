package technicaltask.technicaltask.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import technicaltask.technicaltask.model.entity.Address;
import technicaltask.technicaltask.model.entity.ArrivalTime;
import technicaltask.technicaltask.model.entity.Contacts;

@Builder
@Schema(description = "создание нового отеля")
public record CreateNewHotelRequestDto(

        @NotBlank(message = "Название отеля не может быть пустым")
        @Schema(description = "Название отеля", example = "DoubleTree by Hilton Minsk")
        String name,
        @Schema(description = "Описание отеля", example = "The DoubleTree by Hilton Hotel Minsk offers 193 " +
                "luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...")
        String description,
        @NotBlank(message = "Бренд обязателен")
        @Schema(description = "Бренд отеля", example = "Hilton")
        String brand,
        @NotNull(message = "Адрес обязателен")
        @Schema(description = "Адрес отеля")
        Address address,
        @NotNull(message = "Контактные данные обязательны")
        @Schema(description = "Контакты отеля")
        Contacts contacts,
        @NotNull(message = "Время заезда обязательно")
        @Schema(description = "Время заезда и выселения")
        ArrivalTime arrivalTime

) { }
