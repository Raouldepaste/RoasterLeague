package org.rosterleague.common;

import java.time.LocalDateTime;

public class MatchDetails {
    private final String id;
    private final String homeTeamId;
    private final String awayTeamId;
    private final LocalDateTime matchDate;
    private final Integer homeScore;
    private final Integer awayScore;
    private final String leagueId;

    public MatchDetails(String id, String homeTeamId, String awayTeamId, LocalDateTime matchDate, Integer homeScore, Integer awayScore, String leagueId) {
        this.id = id;
        this.homeTeamId = homeTeamId;
        this.awayTeamId = awayTeamId;
        this.matchDate = matchDate;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.leagueId = leagueId;
    }

    public String getId() {
        return id;
    }

    public String getHomeTeamId() {
        return homeTeamId;
    }

    public String getAwayTeamId() {
        return awayTeamId;
    }

    public LocalDateTime getMatchDate() {
        return matchDate;
    }

    public Integer getHomeScore() {
        return homeScore;
    }

    public Integer getAwayScore() {
        return awayScore;
    }

    public String getLeagueId() {
        return leagueId;
    }

    public Integer getTeamScore(String teamId) {
        if (teamId.equals(homeTeamId)) {
            return homeScore;
        } else if (teamId.equals(awayTeamId)) {
            return awayScore;
        } else {
            throw new IllegalArgumentException("Team ID " + teamId + " did not participate in match " + id);
        }
    }

    @Override
    public String toString() {
        return "id=" + id + ", homeTeam=" + homeTeamId + ", awayTeam=" + awayTeamId + ", matchDate="
                + matchDate + ", homeScore=" + homeScore + ", awayScore=" + awayScore + ", league=" + leagueId + ";";
    }
}
