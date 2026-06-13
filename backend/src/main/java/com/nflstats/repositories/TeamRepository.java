package com.nflstats.repositories;

import com.nflstats.models.Team;
import com.nflstats.dto.TeamPerformanceDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByAbbreviation(String abbreviation);

    @Query("""
        SELECT new com.nflstats.dto.TeamPerformanceDto(
            t.name, t.abbreviation,
            ts.wins, ts.losses,
            ts.pointsFor, ts.pointsAgainst,
            ts.pointsFor - ts.pointsAgainst,
            ROUND(CAST(ts.pointsFor AS double) / NULLIF(ts.wins + ts.losses, 0), 1)
        )
        FROM TeamStanding ts
        JOIN ts.team t
        WHERE ts.season = :season
        ORDER BY ts.wins DESC
    """)
    List<TeamPerformanceDto> findTeamPerformance(@Param("season") int season);
}
