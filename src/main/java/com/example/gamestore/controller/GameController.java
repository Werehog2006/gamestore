package com.example.gamestore.controller;

import com.example.gamestore.dto.GameDto;
import com.example.gamestore.service.GameService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService service;

    @GetMapping
    public List<GameDto> getAll(@RequestParam(defaultValue = "") String search) {
        return service.search(search);
    }

    @GetMapping("/{id}")
    public GameDto getOne(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameDto create(@Valid @RequestBody GameDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public GameDto update(@PathVariable Long id, @Valid @RequestBody GameDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}