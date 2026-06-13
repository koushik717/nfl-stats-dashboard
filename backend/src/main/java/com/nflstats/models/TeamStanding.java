package com.nflstats.models;

import jakarta.persistence.*;

@Entity
@Table(name = "team_standings")
public class TeamStanding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    private Integer season;
    private Integer wins;
    private Integer losses;
    private Integer ties;

    @Column(name = "points_for")
    private Integer pointsFor;

    @Column(name = "points_against")
    private Integer pointsAgainst;

    @Column(name = "win_percentage")
    private Double winPercentage;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Team getTeam() { return team; }
    public void setTeam(Team team) { this.team = team; }
    public Integer getSeason() { return season; }
    public void setSeason(Integer season) { this.season = season; }
    public Integer getWins() { return wins; }
    public void setWins(Integer wins) { this.wins = wins; }
    public Integer getLosses() { return losses; }
    public void setLosses(Integer losses) { this.losses = losses; }
    public Integer getTies() { return ties; }
    public void setTies(Integer ties) { this.ties = ties; }
    public Integer getPointsFor() { return pointsFor; }
    public void setPointsFor(Integer pointsFor) { this.pointsFor = pointsFor; }
    public Integer getPointsAgainst() { return pointsAgainst; }
    public void setPointsAgainst(Integer pointsAgainst) { this.pointsAgainst = pointsAgainst; }
    public Double getWinPercentage() { return winPercentage; }
    public void setWinPercentage(Double winPercentage) { this.winPercentage = winPercentage; }
}
