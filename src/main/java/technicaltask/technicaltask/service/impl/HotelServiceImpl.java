package technicaltask.technicaltask.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import technicaltask.technicaltask.dto.request.CreateNewHotelRequestDto;
import technicaltask.technicaltask.dto.response.AddressDto;
import technicaltask.technicaltask.dto.response.ArrivalTimeDto;
import technicaltask.technicaltask.dto.response.ContactsDto;
import technicaltask.technicaltask.dto.response.GetHotelsResponseDto;
import technicaltask.technicaltask.dto.response.HotelFullResponseDto;
import technicaltask.technicaltask.model.entity.Address;
import technicaltask.technicaltask.model.entity.Amenities;
import technicaltask.technicaltask.model.entity.ArrivalTime;
import technicaltask.technicaltask.model.entity.Contacts;
import technicaltask.technicaltask.model.entity.Hotel;
import technicaltask.technicaltask.repository.AmenitiesRepository;
import technicaltask.technicaltask.repository.HotelRepository;
import technicaltask.technicaltask.service.HotelService;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;
    private final AmenitiesRepository amenitiesRepository;

    @Override
    public List<GetHotelsResponseDto> getHotels()
    {
        return hotelRepository.getHotels();
    }

    @Override
    @Transactional
    public HotelFullResponseDto getHotel(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        return HotelFullResponseDto.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .description(hotel.getDescription())
                .brand(hotel.getBrand())
                .address(AddressDto.builder()
                        .houseNumber(hotel.getAddress().getHouseNumber())
                        .street(hotel.getAddress().getStreet())
                        .city(hotel.getAddress().getCity())
                        .country(hotel.getAddress().getCountry())
                        .postCode(hotel.getAddress().getPostCode())
                        .build())
                .contacts(ContactsDto.builder()
                        .phone(hotel.getContacts().getPhone())
                        .email(hotel.getContacts().getEmail())
                        .build())
                .arrivalTime(ArrivalTimeDto.builder()
                        .checkIn(hotel.getArrivalTime().getCheckIn())
                        .checkOut(hotel.getArrivalTime().getCheckOut())
                        .build())
                .amenities(hotel.getAmenities().stream()
                        .map(Amenities::getName)
                        .toList())
                .build();
    }

    @Override
    public List<GetHotelsResponseDto> searchHotels(String name, String brand, String city, String country, String amenities) {
        return hotelRepository.searchHotels(name, brand, city, country, amenities);
    }

    @Override
    @Transactional
    public GetHotelsResponseDto createHotel(CreateNewHotelRequestDto createNewHotelRequestDto) {

        Address address = Address.builder()
                .houseNumber(createNewHotelRequestDto.address().getHouseNumber())
                .street(createNewHotelRequestDto.address().getStreet())
                .city(createNewHotelRequestDto.address().getCity())
                .country(createNewHotelRequestDto.address().getCountry())
                .postCode(createNewHotelRequestDto.address().getPostCode())
                .build();
        Contacts contacts = Contacts.builder()
                .phone(createNewHotelRequestDto.contacts().getPhone())
                .email(createNewHotelRequestDto.contacts().getEmail())
                .build();
        ArrivalTime arrivalTime = ArrivalTime.builder()
                .checkIn(createNewHotelRequestDto.arrivalTime().getCheckIn())
                .checkOut(createNewHotelRequestDto.arrivalTime().getCheckOut())
                .build();
        Hotel hotel = Hotel.builder()
                .name(createNewHotelRequestDto.name())
                .description(createNewHotelRequestDto.description())
                .brand(createNewHotelRequestDto.brand())
                .address(address)
                .contacts(contacts)
                .arrivalTime(arrivalTime)
                .build();
        Hotel savedHotel = hotelRepository.save(hotel);

        Address savedAddress = savedHotel.getAddress();
        String fullAddress = Stream.of(
                        formatHouseAndStreet(savedAddress.getHouseNumber(), savedAddress.getStreet()),
                        savedAddress.getCity(),
                        savedAddress.getPostCode(),
                        savedAddress.getCountry()
                )
                .filter(Objects::nonNull)
                .collect(Collectors.joining(", "));

        return GetHotelsResponseDto.builder()
                .id(savedHotel.getId())
                .name(savedHotel.getName())
                .description(savedHotel.getDescription())
                .address(fullAddress)
                .phone(savedHotel.getContacts().getPhone())
                .build();
    }

    private String formatHouseAndStreet(String houseNumber, String street) {
        if (houseNumber == null && street == null) return null;
        if (houseNumber == null) return street;
        if (street == null) return houseNumber;
        return houseNumber + " " + street;
    }

    @Override
    @Transactional
    public void addAmenitiesToHotel(Long hotelId, List<String> amenitiesNames) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new EntityNotFoundException("Hotel with id " + hotelId + " not found"));

        if (hotel.getAmenities() == null) {
            hotel.setAmenities(new HashSet<>());
        }

        for (String name : amenitiesNames) {
            Amenities amenity = amenitiesRepository.findByName(name)
                    .orElseGet(() -> amenitiesRepository.save(
                            Amenities.builder().name(name).build()
                    ));
            hotel.getAmenities().add(amenity);
        }

        hotelRepository.save(hotel);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Long> getHotelsHistogram(String param) {
        List<Hotel> hotels = hotelRepository.findAll();

        return switch (param) {
            case "brand" -> hotels.stream()
                    .collect(Collectors.groupingBy(Hotel::getBrand, Collectors.counting()));
            case "city" -> hotels.stream()
                    .collect(Collectors.groupingBy(h -> h.getAddress().getCity(), Collectors.counting()));
            case "country" -> hotels.stream()
                    .collect(Collectors.groupingBy(h -> h.getAddress().getCountry(), Collectors.counting()));
            case "amenities" -> hotels.stream()
                    .flatMap(h -> h.getAmenities().stream()
                            .map(Amenities::getName))
                    .collect(Collectors.groupingBy(name -> name, Collectors.counting()));
            default -> throw new IllegalArgumentException("Invalid parameter: " + param +
                    ". Allowed values: brand, city, country, amenities.");
        };
    }

}
