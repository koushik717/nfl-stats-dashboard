package com.nflstats.controllers;

import com.nflstats.models.Game;
import com.nflstats.repositories.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class GameController {

    @Autowired
    private GameRepository gameRepository;

    @GetMapping("/games/team/{abbreviation}")
    public ResponseEntity<List<Game>> getGamesByTeam(@PathVariable String abbreviation) {
        return ResponseEntity.ok(gameRepository.findGamesByTeamAbbreviation(abbreviation.toUpperCase()));
    }
}
