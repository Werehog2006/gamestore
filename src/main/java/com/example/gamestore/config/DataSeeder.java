package com.example.gamestore.config;

import com.example.gamestore.entity.Game;
import com.example.gamestore.repository.GameRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(GameRepository repo) {
        return args -> {
            if (repo.count() > 0) return;
            repo.save(game("Space Raiders", "Action", "PC", "29.99", 15));
            repo.save(game("Mystic Quest", "RPG", "PS5", "59.99", 8));
            repo.save(game("Turbo Kart", "Racing", "Switch", "49.99", 20));
        };
    }

    private Game game(String title, String genre, String platform, String price, int stock) {
        Game g = new Game();
        g.setTitle(title);
        g.setGenre(genre);
        g.setPlatform(platform);
        g.setPrice(new BigDecimal(price));
        g.setStock(stock);
        g.setDescription("A great " + genre + " game for " + platform + ".");
        g.setImageUrl("https://placehold.co/300x200?text=" + title.replace(" ", "+"));
        return g;
    }
}