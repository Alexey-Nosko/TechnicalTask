package technicaltask.technicaltask.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import technicaltask.technicaltask.model.entity.Amenities;

import java.util.Optional;

public interface AmenitiesRepository extends JpaRepository<Amenities, Long> {

    Optional<Amenities> findByName(String name);
}
