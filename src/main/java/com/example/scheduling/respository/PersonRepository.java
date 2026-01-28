package com.example.scheduling.respository;

import com.example.scheduling.Entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {

    Person findByTitle(String title);

    boolean existsByTitle(String title);

    List<Person> findAllByYearBetween(Integer start, Integer end);

    List<Person> findAllByYearGreaterThan(Integer year);

    List<Person> findAllByYearLessThan(Integer year);

    List<Person> findAllByTitleContainingIgnoreCase(String key);

    void deleteAllByTitle(String title);

    void deleteAllByYearBetween(Integer start, Integer end);

    long countByYearBetween(Integer start, Integer end);
}