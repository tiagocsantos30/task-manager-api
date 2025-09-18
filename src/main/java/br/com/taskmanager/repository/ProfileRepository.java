package br.com.taskmanager.repository;


import br.com.taskmanager.domain.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);

}