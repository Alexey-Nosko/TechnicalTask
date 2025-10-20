package technicaltask.technicaltask.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(description = "получение списка всех отелей с их краткой информацией")
public record GetHotelsResponseDto(
        Long id,
        String name,
        String description,
        String address,
        String phone
) {}
