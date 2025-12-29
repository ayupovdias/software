package kz.bitlab.taskmanagement.repositories;

import kz.bitlab.taskmanagement.models.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
