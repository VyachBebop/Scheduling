package com.example.scheduling.controller;

import com.example.scheduling.DTO.PersonDTO;
import com.example.scheduling.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private PersonService personService;

    // обычный конструктор
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    // ========= CREATE =========

    @PostMapping
    public PersonDTO create(@RequestBody PersonDTO personDTO) {
        return personService.create(personDTO);
    }

    @PostMapping("/batch")
    public List<PersonDTO> createMultiple(@RequestBody List<PersonDTO> persons) {
        return personService.createMultiple(persons);
    }

    // ========= READ =========

    @GetMapping
    public List<PersonDTO> getAll() {
        return personService.getAll();
    }

    @GetMapping("/{id}")
    public PersonDTO getById(@PathVariable Long id) {
        return personService.getById(id);
    }

    @GetMapping("/title/{title}")
    public PersonDTO getByTitle(@PathVariable String title) {
        return personService.getByTitle(title);
    }

    @GetMapping("/sorted/title")
    public List<PersonDTO> getAllSortedByTitle(@RequestParam boolean asc) {
        return personService.getAllSortedByTitle(asc);
    }

    @GetMapping("/sorted/year")
    public List<PersonDTO> getAllSortedByYear(@RequestParam boolean asc) {
        return personService.getAllSortedByYear(asc);
    }

    @GetMapping("/page")
    public List<PersonDTO> getAllWithPagination(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy
    ) {
        return personService.getAllWithPaginationAndSorting(page, size, sortBy);
    }

    // ========= UPDATE =========

    @PutMapping("/{id}")
    public PersonDTO updatePerson(
            @PathVariable Long id,
            @RequestBody PersonDTO personDTO
    ) {
        return personService.updatePerson(id, personDTO);
    }

    @PatchMapping("/{id}/title")
    public PersonDTO updateTitle(
            @PathVariable Long id,
            @RequestParam String title
    ) {
        return personService.updatePersonTitle(id, title);
    }

    @PatchMapping("/{id}/year")
    public PersonDTO updateYear(
            @PathVariable Long id,
            @RequestParam Integer year
    ) {
        return personService.updatePersonYear(id, year);
    }

    // ========= DELETE =========

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        personService.delete(id);
    }

    @DeleteMapping
    public void deleteAll() {
        personService.deleteAll();
    }

    @DeleteMapping("/title/{title}")
    public void deleteByTitle(@PathVariable String title) {
        personService.deleteAllByTitle(title);
    }

    @DeleteMapping("/year")
    public void deleteByYearRange(
            @RequestParam Integer start,
            @RequestParam Integer end
    ) {
        personService.deleteAllByYearRange(start, end);
    }

    @DeleteMapping("/older/{year}")
    public void deleteOlderThan(@PathVariable Integer year) {
        personService.deleteAllOlderThan(year);
    }

    @DeleteMapping("/younger/{year}")
    public void deleteYoungerThan(@PathVariable Integer year) {
        personService.deleteAllYoungThan(year);
    }

    // ========= FILTER =========

    @GetMapping("/filter/year")
    public List<PersonDTO> findByYearRange(
            @RequestParam Integer start,
            @RequestParam Integer end
    ) {
        return personService.findAllByYearRange(start, end);
    }

    @GetMapping("/filter/younger/{year}")
    public List<PersonDTO> findYoungerThan(@PathVariable Integer year) {
        return personService.findAllByYoungedThan(year);
    }

    @GetMapping("/filter/older/{year}")
    public List<PersonDTO> findOlderThan(@PathVariable Integer year) {
        return personService.findAllByOlderThan(year);
    }

    @GetMapping("/filter/title")
    public List<PersonDTO> findByTitleKey(@RequestParam String key) {
        return personService.findAllByTitleKey(key);
    }

    @GetMapping("/filter/age/{age}")
    public List<PersonDTO> findOlderThanAge(@PathVariable Integer age) {
        return personService.findAllOlderThanAge(age);
    }

    @GetMapping("/filter/complex")
    public List<PersonDTO> findByYearAndTitle(
            @RequestParam Integer year,
            @RequestParam String key
    ) {
        return personService.findAllByMinYearAndTitleKey(year, key);
    }

    // ========= STATISTIC =========

    @GetMapping("/count")
    public Long getTotalCount() {
        return personService.getTotalCount();
    }

    @GetMapping("/count/year")
    public Long countByYearRange(
            @RequestParam Integer start,
            @RequestParam Integer end
    ) {
        return personService.countByYearRange(start, end);
    }

    @GetMapping("/exists/{id}")
    public boolean existsById(@PathVariable Long id) {
        return personService.existsById(id);
    }

    @GetMapping("/exists/title/{title}")
    public boolean existsByTitle(@PathVariable String title) {
        return personService.existsByTitle(title);
    }
}