package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    private final MembershipTypeRepository repo;

    public MembershipTypeController(MembershipTypeRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<MembershipType> create(@RequestBody MembershipType m) {
        return new ResponseEntity<>(repo.save(m), HttpStatus.CREATED);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> update(
            @PathVariable int id,
            @RequestBody MembershipType m) {

        m.setTypeId(id);
        return ResponseEntity.ok(repo.save(m));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<MembershipType>> getAll() {
        return ResponseEntity.ok(repo.findAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getById(@PathVariable int id) {
        return ResponseEntity.ok(repo.findById(id).orElse(new MembershipType()));
    }

    // GET BY NAME (JPQL)
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name) {
        List<MembershipType> list = repo.findByTypeName(name);

        if (list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }

    // GET BY PRICE RANGE
    @GetMapping("/price")
    public ResponseEntity<?> getByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {

        List<MembershipType> list = repo.findByPriceBetween(min, max);

        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

// GET BY PRICE LESS THAN
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getByPriceLessThan(@PathVariable double price) {
        List<MembershipType> list = repo.findByPriceLessThan(price);

        if (list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }

    // GET BY DURATION GREATER THAN
    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getByDurationGreaterThan(@PathVariable int duration) {
        List<MembershipType> list =
                repo.findByDurationInMonthsGreaterThan(duration);

        if (list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(list);
    }
}
    
