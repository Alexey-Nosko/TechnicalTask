package technicaltask.technicaltask.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import technicaltask.technicaltask.dto.request.CreateNewHotelRequestDto;
import technicaltask.technicaltask.dto.response.GetHotelsResponseDto;
import technicaltask.technicaltask.dto.response.HotelFullResponseDto;
import technicaltask.technicaltask.model.entity.Amenities;
import technicaltask.technicaltask.model.entity.Hotel;
import technicaltask.technicaltask.repository.AmenitiesRepository;
import technicaltask.technicaltask.repository.HotelRepository;
import util.TestData;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HotelServiceImplTest {

    @InjectMocks
    HotelServiceImpl hotelService;

    @Mock
    HotelRepository hotelRepository;

    @Mock
    AmenitiesRepository amenitiesRepository;

    @Test
    @DisplayName("Should return list of all hotels with their summary information")
    void testGetHotels_ReturnsHotelList() {

        List<GetHotelsResponseDto> expectedHotels = Arrays.asList(TestData.getHotelsResponseDto(), TestData.getHotelsResponseDto());

        when(hotelRepository.getHotels()).thenReturn(expectedHotels);

        List<GetHotelsResponseDto> actualHotels = hotelService.getHotels();
        assertAll(
            () -> assertEquals(expectedHotels.size(), actualHotels.size()),
            () -> assertEquals(expectedHotels, actualHotels),
            () -> verify(hotelRepository, times(1)).getHotels()
         );
    }

    @Test
    @DisplayName("Should return empty list")
    void testGetHotels_ReturnsEmptyList() {

        when(hotelRepository.getHotels()).thenReturn(List.of());

        List<GetHotelsResponseDto> result = hotelService.getHotels();

        assertAll(
            () ->assertNotNull(result),
            () ->assertTrue(result.isEmpty()),
            () ->verify(hotelRepository, times(1)).getHotels()
        );
    }

    @Test
    @DisplayName("Should return extended information on specific hotel")
    void testGetHotel_ReturnsHotelFullResponseDto() {

        when(hotelRepository.findById(TestData.VALID_ID))
                .thenReturn(Optional.of(TestData.getHotelEntity()));

        HotelFullResponseDto result = hotelService.getHotel(TestData.VALID_ID);

        assertAll(
            () ->assertNotNull(result),
            () ->assertEquals(TestData.getHotelFullResponseDto().getId(), result.getId()),
            () ->assertEquals(TestData.getHotelFullResponseDto().getName(), result.getName()),
            () ->assertEquals(TestData.getHotelFullResponseDto().getBrand(), result.getBrand()),
            () ->assertEquals(TestData.getHotelFullResponseDto().getAddress().getCity(), result.getAddress().getCity()),
            () ->assertEquals(TestData.getHotelFullResponseDto().getContacts().getPhone(), result.getContacts().getPhone()),
            () ->assertTrue(result.getAmenities().containsAll(TestData.getHotelFullResponseDto().getAmenities())),
            () ->assertEquals(result.getAmenities().size(), TestData.getHotelFullResponseDto().getAmenities().size()),
            () ->verify(hotelRepository, times(1)).findById(TestData.VALID_ID)
        );
    }

    @Test
    @DisplayName("Should throw hotel not found exception")
    void testGetHotel_WhenNotFound_ThrowsException() {

        when(hotelRepository.findById(TestData.VALID_ID)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> hotelService.getHotel(TestData.VALID_ID));

        assertEquals("Hotel not found", exception.getMessage());
        verify(hotelRepository, times(1)).findById(TestData.VALID_ID);
    }

    @Test
    @DisplayName("Should return list of all hotels with their summary information on parameters")
    void testSearchHotels_ReturnsMatchingHotels() {

        String name = "DoubleTree";
        String brand = "Hilton";
        String city = "Minsk";
        String country = "Belarus";
        String amenities = "WiFi";

        List<GetHotelsResponseDto> expectedHotels = List.of(
                TestData.getHotelsResponseDto()
        );

        when(hotelRepository.searchHotels(name, brand, city, country, amenities))
                .thenReturn(expectedHotels);

        List<GetHotelsResponseDto> result =
                hotelService.searchHotels(name, brand, city, country, amenities);

        assertAll(
            () ->assertNotNull(result),
            () ->assertEquals(expectedHotels, result),
            () ->verify(hotelRepository, times(1))
            .searchHotels(name, brand, city, country, amenities)
         );
    }

    @Test
    @DisplayName("Should return empty list")
    void testSearchHotels_ReturnsEmptyList_WhenNoMatchesFound() {

        when(hotelRepository.searchHotels(any(), any(), any(), any(), any()))
                .thenReturn(List.of());

        List<GetHotelsResponseDto> result = hotelService.searchHotels(null, null, null, null, null);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(hotelRepository, times(1))
                .searchHotels(null, null, null, null, null);
    }

    @Test
    @DisplayName("Should save new hotel and return summary information")
    void testCreateHotel_ReturnsGetHotelsResponseDto() {

        CreateNewHotelRequestDto request = TestData.getCreateNewHotelRequestDto();
        Hotel savedHotel = TestData.getHotelEntity();

        when(hotelRepository.save(any(Hotel.class))).thenReturn(savedHotel);

        GetHotelsResponseDto result = hotelService.createHotel(request);

        assertAll(
                () -> assertNotNull(result),
                () -> assertEquals(TestData.getHotelsResponseDto().id(), result.id()),
                () -> assertEquals(TestData.getHotelsResponseDto().name(), result.name()),
                () -> assertEquals(TestData.getHotelsResponseDto().description(), result.description()),
                () -> assertEquals(TestData.getHotelsResponseDto().phone(), result.phone()),
                () -> assertEquals(TestData.getHotelsResponseDto().address(), result.address()),
                () -> verify(hotelRepository, times(1)).save(any(Hotel.class))
        );
    }

    @Test
    @DisplayName("Should add new amenities to hotel")
    void testAddAmenitiesToHotel_AddsAmenities() {

        Long hotelId = TestData.VALID_ID;
        Hotel hotel = TestData.getHotelEntity();
        hotel.setAmenities(new HashSet<>());

        List<String> newAmenities = List.of("Free parking", "Concierge");

        when(hotelRepository.findById(hotelId)).thenReturn(Optional.of(hotel));

        when(amenitiesRepository.findByName("Free parking")).thenReturn(Optional.empty());
        when(amenitiesRepository.findByName("Concierge")).thenReturn(Optional.empty());

        when(amenitiesRepository.save(any(Amenities.class)))
                .thenAnswer(invocation -> {
                    Amenities a = invocation.getArgument(0);
                    a.setId((long) (Math.random() * 1000));
                    return a;
                });

        hotelService.addAmenitiesToHotel(hotelId, newAmenities);

        assertAll(
                () -> assertNotNull(hotel.getAmenities()),
                () -> assertTrue(hotel.getAmenities().stream().anyMatch(a -> a.getName().equals("Free parking"))),
                () -> assertTrue(hotel.getAmenities().stream().anyMatch(a -> a.getName().equals("Concierge"))),
                () -> verify(hotelRepository, times(1)).findById(hotelId),
                () -> verify(amenitiesRepository, times(1)).findByName("Free parking"),
                () -> verify(amenitiesRepository, times(1)).findByName("Concierge"),
                () -> verify(amenitiesRepository, times(2)).save(any(Amenities.class)),
                () -> verify(hotelRepository, times(1)).save(hotel)
        );
    }

    @Test
    @DisplayName("Should throw exception if hotel not found")
    void testAddAmenitiesToHotel_HotelNotFound() {

        Long hotelId = TestData.VALID_ID;
        List<String> amenities = List.of("Concierge");

        when(hotelRepository.findById(hotelId)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> hotelService.addAmenitiesToHotel(hotelId, amenities));

        assertEquals("Hotel with id " + hotelId + " not found", exception.getMessage());
        verify(hotelRepository, times(1)).findById(hotelId);
        verifyNoInteractions(amenitiesRepository);
    }

    @Test
    @DisplayName("Should return hotel histogram by brand")
    void testGetHotelsHistogram_ByBrand() {

        Hotel hotel = TestData.getHotelEntity();

        when(hotelRepository.findAll()).thenReturn(List.of(hotel, hotel));

        Map<String, Long> result = hotelService.getHotelsHistogram("brand");

        assertAll(
                () -> assertNotNull(result),
                () -> assertEquals(1, result.size()),
                () -> assertEquals(2L, result.get("Hilton"))
        );
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException for invalid parameter")
    void testGetHotelsHistogram_InvalidParameter() {

        when(hotelRepository.findAll()).thenReturn(List.of(TestData.getHotelEntity()));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> hotelService.getHotelsHistogram("invalidParam"));

        assertTrue(exception.getMessage().contains("Invalid parameter"));
        verify(hotelRepository, times(1)).findAll();
    }

}