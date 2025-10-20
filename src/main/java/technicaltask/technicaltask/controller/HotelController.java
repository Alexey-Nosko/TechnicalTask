package technicaltask.technicaltask.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import technicaltask.technicaltask.dto.request.CreateNewHotelRequestDto;
import technicaltask.technicaltask.dto.response.GetHotelsResponseDto;
import technicaltask.technicaltask.dto.response.HotelFullResponseDto;
import technicaltask.technicaltask.service.HotelService;
import technicaltask.technicaltask.util.HotelApiResponses;
import java.util.List;
import java.util.Map;

/**
 * Контроллер для работы с отелями.
 * <p>
 *
 *@author Nosko Alexey
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/property-view")
@Tag(name = "Сервис для управления отелями", description = "Обеспечивает управление и обработку операций с отелями")
public class HotelController {

    private final HotelService hotelService;

    @GetMapping("/hotels")
    @Operation(summary = "получение списка всех отелей с их краткой информацией")
    @HotelApiResponses
    public List<GetHotelsResponseDto> getHotels() {
        return hotelService.getHotels();
    }

    @GetMapping("/hotels/{id}")
    @Operation(summary = "получение расширенной информации по конктретному отелю")
    @HotelApiResponses
    public HotelFullResponseDto getHotels(
            @PathVariable Long id
    ) {
        return hotelService.getHotel(id);
    }

    @GetMapping("/search")
    @Operation(summary = "поиск получение списка всех отелей с их краткой информацией по следующим параметрам:" +
            " name, brand, city, country, amenities.")
    @HotelApiResponses
    public List<GetHotelsResponseDto> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String amenities
    ) {
        if (name == null && brand == null && city == null && country == null && amenities == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Необходимо указать хотя бы один параметр поиска."
            );
        }
        return hotelService.searchHotels(name,brand,city,country,amenities);
    }

    @PostMapping("/hotels")
    @Operation(summary = "создание нового отеля")
    @HotelApiResponses
    public GetHotelsResponseDto createHotel(@RequestBody @Valid CreateNewHotelRequestDto createNewHotelRequestDto) {
        return hotelService.createHotel(createNewHotelRequestDto);
    }

    @PostMapping("/hotels/{id}/amenities")
    @Operation(summary = "добавление списка amenities к отелю")
    @HotelApiResponses
    public void addAmenitiesToHotel(@PathVariable Long id, @RequestBody List<String> amenities) {
        hotelService.addAmenitiesToHotel(id, amenities);
    }

    @GetMapping("/histogram/{param}")
    @Operation(summary = "Получение количества отелей, сгруппированных по указанному параметру (brand, city, country, amenities)")
    @HotelApiResponses
    public Map<String, Long> getHotelsHistogram(@PathVariable String param) {
        return hotelService.getHotelsHistogram(param.toLowerCase());
    }
}
