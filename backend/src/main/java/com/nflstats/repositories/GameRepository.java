package com.nflstats.repositories;

import com.nflstats.models.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    
    @Query("SELECT g FROM Game g WHERE g.homeTeam.abbreviation = :abbr OR g.awayTeam.abbreviation = :abbr ORDER BY g.week ASC")
    List<Game> findGamesByTeamAbbreviation(@Param("abbr") String abbreviation);
}
