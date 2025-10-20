package technicaltask.technicaltask.service;

import technicaltask.technicaltask.dto.request.CreateNewHotelRequestDto;
import technicaltask.technicaltask.dto.response.GetHotelsResponseDto;
import technicaltask.technicaltask.dto.response.HotelFullResponseDto;
import java.util.List;
import java.util.Map;

public interface HotelService {
    List<GetHotelsResponseDto> getHotels();

    HotelFullResponseDto getHotel(Long hotelId);

    List<GetHotelsResponseDto> searchHotels(String name, String brand, String city, String country, String amenities);

    GetHotelsResponseDto createHotel(CreateNewHotelRequestDto createNewHotelRequestDto);

    void addAmenitiesToHotel(Long hotelId, List<String> amenitiesNames);

    Map<String, Long> getHotelsHistogram(String param);
}
