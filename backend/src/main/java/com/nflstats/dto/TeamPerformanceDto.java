package com.nflstats.dto;

public class TeamPerformanceDto {
    private String name;
    private String abbreviation;
    private Integer wins;
    private Integer losses;
    private Integer pointsFor;
    private Integer pointsAgainst;
    private Integer pointDiff;
    private Double avgPointsPerGame;

    public TeamPerformanceDto(String name, String abbreviation, Integer wins, Integer losses, 
                              Integer pointsFor, Integer pointsAgainst, Integer pointDiff, Double avgPointsPerGame) {
        this.name = name;
        this.abbreviation = abbreviation;
        this.wins = wins;
        this.losses = losses;
        this.pointsFor = pointsFor;
        this.pointsAgainst = pointsAgainst;
        this.pointDiff = pointDiff;
        this.avgPointsPerGame = avgPointsPerGame;
    }

    // Getters
    public String getName() { return name; }
    public String getAbbreviation() { return abbreviation; }
    public Integer getWins() { return wins; }
    public Integer getLosses() { return losses; }
    public Integer getPointsFor() { return pointsFor; }
    public Integer getPointsAgainst() { return pointsAgainst; }
    public Integer getPointDiff() { return pointDiff; }
    public Double getAvgPointsPerGame() { return avgPointsPerGame; }
}
