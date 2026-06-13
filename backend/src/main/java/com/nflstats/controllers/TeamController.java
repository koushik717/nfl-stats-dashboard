package com.nflstats.controllers;

import com.nflstats.models.Team;
import com.nflstats.dto.TeamPerformanceDto;
import com.nflstats.repositories.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TeamController {

    @Autowired
    private TeamRepository teamRepository;

    @GetMapping("/teams")
    public ResponseEntity<List<Team>> getAllTeams() {
        return ResponseEntity.ok(teamRepository.findAll());
    }

    @GetMapping("/teams/{abbreviation}")
    public ResponseEntity<Team> getTeam(@PathVariable String abbreviation) {
        return teamRepository.findByAbbreviation(abbreviation.toUpperCase())
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/standings")
    public ResponseEntity<List<TeamPerformanceDto>> getStandings(
            @RequestParam(defaultValue = "2024") int season) {
        return ResponseEntity.ok(
            teamRepository.findTeamPerformance(season)
        );
    }
}
