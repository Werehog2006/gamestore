package com.example.gamestore.service;

import com.example.gamestore.dto.GameDto;
import com.example.gamestore.entity.Game;
import com.example.gamestore.exception.GameNotFoundException;
import com.example.gamestore.repository.GameRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository repository;

    public List<GameDto> search(String query) {
        return repository.findByTitleContainingIgnoreCase(query)
                .stream().map(this::toDto).toList();
    }

    public GameDto getById(Long id) {
        return repository.findById(id).map(this::toDto)
                .orElseThrow(() -> new GameNotFoundException(id));
    }

    public GameDto create(GameDto dto) {
        return toDto(repository.save(toEntity(new Game(), dto)));
    }

    public GameDto update(Long id, GameDto dto) {
        Game game = repository.findById(id)
                .orElseThrow(() -> new GameNotFoundException(id));
        return toDto(repository.save(toEntity(game, dto)));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) throw new GameNotFoundException(id);
        repository.deleteById(id);
    }

    private GameDto toDto(Game g) {
        return new GameDto(g.getId(), g.getTitle(), g.getDescription(),
                g.getPrice(), g.getPlatform(), g.getGenre(),
                g.getStock(), g.getImageUrl());
    }

    private Game toEntity(Game g, GameDto dto) {
        g.setTitle(dto.title());
        g.setDescription(dto.description());
        g.setPrice(dto.price());
        g.setPlatform(dto.platform());
        g.setGenre(dto.genre());
        g.setStock(dto.stock());
        g.setImageUrl(dto.imageUrl());
        return g;
    }
}