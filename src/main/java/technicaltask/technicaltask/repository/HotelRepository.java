package technicaltask.technicaltask.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import technicaltask.technicaltask.dto.response.GetHotelsResponseDto;
import technicaltask.technicaltask.model.entity.Hotel;
import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    @Query("""
        SELECT new technicaltask.technicaltask.dto.response.GetHotelsResponseDto(
            h.id,
            h.name,
            h.description,
            CONCAT(a.houseNumber, ' ', a.street, ', ', a.city, ', ', a.postCode, ', ', a.country),
             c.phone
        )
        FROM Hotel h
        JOIN h.address a
        JOIN h.contacts c
    """)
    List<GetHotelsResponseDto> getHotels();

    @Query("""
    SELECT DISTINCT new technicaltask.technicaltask.dto.response.GetHotelsResponseDto(
        h.id,
        h.name,
        h.description,
        CONCAT(a.houseNumber, ' ', a.street, ', ', a.city, ', ', a.country, ', ', a.postCode),
        c.phone
    )
    FROM Hotel h
    JOIN h.address a
    JOIN h.contacts c
    LEFT JOIN h.amenities am
    WHERE (:name IS NULL OR LOWER(h.name) LIKE LOWER(CONCAT('%', :name, '%')))
      AND (:brand IS NULL OR LOWER(h.brand) LIKE LOWER(CONCAT('%', :brand, '%')))
      AND (:city IS NULL OR LOWER(a.city) LIKE LOWER(CONCAT('%', :city, '%')))
      AND (:country IS NULL OR LOWER(a.country) LIKE LOWER(CONCAT('%', :country, '%')))
      AND (:amenities IS NULL OR LOWER(am.name) LIKE LOWER(CONCAT('%', :amenities, '%')))
""")
    List<GetHotelsResponseDto> searchHotels(
            @Param("name") String name,
            @Param("brand") String brand,
            @Param("city") String city,
            @Param("country") String country,
            @Param("amenities") String amenities
    );

}
