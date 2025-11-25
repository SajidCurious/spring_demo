package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/countries")
public class CountryController {

    private List<Country> countries = new ArrayList<>(
            Arrays.asList(
                    new Country(1, "USA", "Washington DC"),
                    new Country(2, "India", "New Delhi"),
                    new Country(3, "Japan", "Tokyo")));

    // GET all
    @GetMapping
    public List<Country> getAll() {
        return countries;
    }

    // GET specific
    @GetMapping("/{id}")
    public Country getOne(@PathVariable int id) {
        return countries.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // POST
    @PostMapping
    public Country addCountry(@RequestBody Country country) {
        countries.add(country);
        return country;
    }

    // PUT (replace)
    @PutMapping("/{id}")
    public Country replaceCountry(@PathVariable int id, @RequestBody Country updated) {
        for (int i = 0; i < countries.size(); i++) {
            if (countries.get(i).getId() == id) {
                countries.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    // PATCH (partial update)
    @PatchMapping("/{id}")
    public Country updatePartial(@PathVariable int id, @RequestBody Map<String, Object> updates) {
        for (Country c : countries) {
            if (c.getId() == id) {
                if (updates.containsKey("name")) {
                    c.setName((String) updates.get("name"));
                }
                if (updates.containsKey("capital")) {
                    c.setCapital((String) updates.get("capital"));
                }
                return c;
            }
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        countries.removeIf(c -> c.getId() == id);
        return "Country deleted";
    }
}
