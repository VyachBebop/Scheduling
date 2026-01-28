package com.example.scheduling.service;

import com.example.scheduling.DTO.PersonDTO;
import com.example.scheduling.Entity.Person;
import com.example.scheduling.respository.PersonRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

@Service
public class PersonServiceImpl implements com.example.scheduling.service.PersonService {

    private PersonRepository repository;

    public PersonServiceImpl(PersonRepository repository) {
        this.repository = repository;
    }

    // CREATE -------------------------

    @Override
    public PersonDTO create(PersonDTO dto) {
        Person person = toEntity(dto);
        Person saved = repository.save(person);
        return toDTO(saved);
    }

    @Override
    public List<PersonDTO> createMultiple(List<PersonDTO> list) {
        List<Person> persons = new ArrayList<>();
        for (PersonDTO dto : list) {
            persons.add(toEntity(dto));
        }

        List<Person> saved = repository.saveAll(persons);
        List<PersonDTO> result = new ArrayList<>();

        for (Person p : saved) {
            result.add(toDTO(p));
        }
        return result;
    }

    // READ -------------------------

    @Override
    public List<PersonDTO> getAll() {
        List<Person> persons = repository.findAll();
        List<PersonDTO> result = new ArrayList<>();

        for (Person p : persons) {
            result.add(toDTO(p));
        }
        return result;
    }

    @Override
    public PersonDTO getById(Long id) {
        Person person = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found"));
        return toDTO(person);
    }

    @Override
    public PersonDTO getByTitle(String title) {
        Person person = repository.findByTitle(title);
        return toDTO(person);
    }

    @Override
    public List<PersonDTO> getAllSortedByTitle(boolean ascending) {
        Sort sort = Sort.by(ascending ? Sort.Direction.ASC : Sort.Direction.DESC, "title");
        List<Person> persons = repository.findAll(sort);

        List<PersonDTO> result = new ArrayList<>();
        for (Person p : persons) {
            result.add(toDTO(p));
        }
        return result;
    }

    @Override
    public List<PersonDTO> getAllSortedByYear(boolean ascending) {
        Sort sort = Sort.by(ascending ? Sort.Direction.ASC : Sort.Direction.DESC, "year");
        List<Person> persons = repository.findAll(sort);

        List<PersonDTO> result = new ArrayList<>();
        for (Person p : persons) {
            result.add(toDTO(p));
        }
        return result;
    }

    @Override
    public List<PersonDTO> getAllWithPaginationAndSorting(int page, int size, String sortBy) {
        Page<Person> personPage =
                repository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));

        List<PersonDTO> result = new ArrayList<>();
        for (Person p : personPage.getContent()) {
            result.add(toDTO(p));
        }
        return result;
    }

    // UPDATE -------------------------

    @Override
    public PersonDTO updatePerson(Long id, PersonDTO dto) {
        Person person = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found"));

        person.setTitle(dto.getTitle());
        person.setYear(dto.getYear());

        return toDTO(repository.save(person));
    }

    @Override
    public PersonDTO updatePersonTitle(Long id, String title) {
        Person person = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found"));

        person.setTitle(title);
        return toDTO(repository.save(person));
    }

    @Override
    public PersonDTO updatePersonYear(Long id, Integer year) {
        Person person = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found"));

        person.setYear(year);
        return toDTO(repository.save(person));
    }

    // DELETE -------------------------

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void deleteAll() {
        repository.deleteAll();
    }

    @Override
    public void deleteAllByTitle(String title) {
        repository.deleteAllByTitle(title);
    }

    @Override
    public void deleteAllByYearRange(Integer start, Integer end) {
        repository.deleteAllByYearBetween(start, end);
    }

    @Override
    public void deleteAllOlderThan(Integer year) {
        List<Person> persons = repository.findAllByYearLessThan(year);
        for (Person p : persons) {
            repository.delete(p);
        }
    }

    @Override
    public void deleteAllYoungThan(Integer year) {
        List<Person> persons = repository.findAllByYearGreaterThan(year);
        for (Person p : persons) {
            repository.delete(p);
        }
    }

    // FILTER -------------------------

    @Override
    public List<PersonDTO> findAllByYearRange(Integer start, Integer end) {
        List<Person> persons = repository.findAllByYearBetween(start, end);
        List<PersonDTO> result = new ArrayList<>();

        for (Person p : persons) {
            result.add(toDTO(p));
        }
        return result;
    }

    @Override
    public List<PersonDTO> findAllByYoungedThan(Integer year) {
        List<Person> persons = repository.findAllByYearGreaterThan(year);
        List<PersonDTO> result = new ArrayList<>();

        for (Person p : persons) {
            result.add(toDTO(p));
        }
        return result;
    }

    @Override
    public List<PersonDTO> findAllByOlderThan(Integer year) {
        List<Person> persons = repository.findAllByYearLessThan(year);
        List<PersonDTO> result = new ArrayList<>();

        for (Person p : persons) {
            result.add(toDTO(p));
        }
        return result;
    }

    @Override
    public List<PersonDTO> findAllByTitleKey(String key) {
        List<Person> persons = repository.findAllByTitleContainingIgnoreCase(key);
        List<PersonDTO> result = new ArrayList<>();

        for (Person p : persons) {
            result.add(toDTO(p));
        }
        return result;
    }

    @Override
    public List<PersonDTO> findAllOlderThanAge(Integer age) {
        int year = Year.now().getValue() - age;
        List<Person> persons = repository.findAllByYearLessThan(year);

        List<PersonDTO> result = new ArrayList<>();
        for (Person p : persons) {
            result.add(toDTO(p));
        }
        return result;
    }

    @Override
    public List<PersonDTO> findAllByMinYearAndTitleKey(Integer year, String key) {
        List<Person> persons = repository.findAllByYearGreaterThan(year);
        List<PersonDTO> result = new ArrayList<>();

        for (Person p : persons) {
            if (p.getTitle().toLowerCase().contains(key.toLowerCase())) {
                result.add(toDTO(p));
            }
        }
        return result;
    }

    // STATISTIC -------------------------

    @Override
    public Long getTotalCount() {
        return repository.count();
    }

    @Override
    public Long countByYearRange(Integer start, Integer end) {
        return repository.countByYearBetween(start, end);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public boolean existsByTitle(String title) {
        return repository.existsByTitle(title);
    }

    // Transform

    private PersonDTO toDTO(Person person) {
        PersonDTO dto = new PersonDTO();
        dto.setId(person.getId());
        dto.setTitle(person.getTitle());
        dto.setYear(person.getYear());
        return dto;
    }

    private Person toEntity(PersonDTO dto) {
        Person person = new Person();
        person.setTitle(dto.getTitle());
        person.setYear(dto.getYear());
        return person;
    }
}