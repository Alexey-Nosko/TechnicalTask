package util;

import lombok.experimental.UtilityClass;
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

import java.time.LocalTime;
import java.util.List;
import java.util.Set;

@UtilityClass
public class TestData {

    public final Long VALID_ID = 1L;

    public GetHotelsResponseDto getHotelsResponseDto() {
        return new GetHotelsResponseDto(
                VALID_ID,
                "DoubleTree by Hilton Minsk",
                "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms ",
                "9 Pobediteley Avenue, Minsk, 220004, Belarus",
                "+375 17 309-80-00"
        );
    }

    public Address getAddress() {
        return new Address(1L,"9", "Pobediteley Avenue", "Minsk", "Belarus", "220004");
    }

    public Contacts getContacts() {
        return new Contacts(1L,"+375 17 309-80-00", "doubletreeminsk.info@hilton.com");
    }

    public ArrivalTime getArrivalTime() {
        return new ArrivalTime(1L, LocalTime.of(14, 0), LocalTime.of(12, 0));
    }

    public Set<Amenities> getAmenities() {
        return Set.of(
                Amenities.builder()
                        .id(1L)
                        .name("Pool")
                        .build(),
                Amenities.builder()
                        .id(2L)
                        .name("WiFi")
                        .build()
        );
    }

    public Hotel getHotelEntity() {
        Hotel hotel = new Hotel();
        hotel.setId(VALID_ID);
        hotel.setName("DoubleTree by Hilton Minsk");
        hotel.setDescription("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms ");
        hotel.setBrand("Hilton");
        hotel.setAddress(getAddress());
        hotel.setContacts(getContacts());
        hotel.setArrivalTime(getArrivalTime());
        hotel.setAmenities(getAmenities());
        return hotel;
    }

    public HotelFullResponseDto getHotelFullResponseDto() {
        return HotelFullResponseDto.builder()
                .id(VALID_ID)
                .name("DoubleTree by Hilton Minsk")
                .description("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms")
                .brand("Hilton")
                .address(AddressDto.builder()
                        .houseNumber("9")
                        .street("Pobediteley Avenue")
                        .city("Minsk")
                        .country("Belarus")
                        .postCode("220004")
                        .build())
                .contacts(ContactsDto.builder()
                        .phone("+375 17 309-80-00")
                        .email("doubletreeminsk.info@hilton.com")
                        .build())
                .arrivalTime(ArrivalTimeDto.builder()
                        .checkIn(LocalTime.of(14, 0))
                        .checkOut(LocalTime.of(12, 0))
                        .build())
                .amenities(List.of("Pool", "WiFi"))
                .build();
    }

    public CreateNewHotelRequestDto getCreateNewHotelRequestDto() {
        return CreateNewHotelRequestDto.builder()
                .name("DoubleTree by Hilton Minsk")
                .description("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms ")
                .brand("Hilton")
                .address(Address.builder()
                        .houseNumber("9")
                        .street("Pobediteley Ave")
                        .city("Minsk")
                        .country("Belarus")
                        .postCode("220004")
                        .build())
                .contacts(Contacts.builder()
                        .phone("+375 17 309-80-00")
                        .email("doubletreeminsk.info@hilton.com")
                        .build())
                .arrivalTime(ArrivalTime.builder()
                        .checkIn(LocalTime.of(14, 0))
                        .checkOut(LocalTime.of(12, 0))
                        .build())
                .build();
    }

}
