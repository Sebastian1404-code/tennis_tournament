package sebicu14.tennis_tournament.Model;

public class MatchBuilder {
    private final Match match;

    public MatchBuilder() {
        match = new Match();
    }

    public MatchBuilder withTournament(Tournament tournament) {
        match.setTournament(tournament);
        return this;
    }

    public MatchBuilder withPlayer1(UserEntity player1) {
        match.setPlayer1(player1);
        return this;
    }

    public MatchBuilder withPlayer2(UserEntity player2) {
        match.setPlayer2(player2);
        return this;
    }

    public MatchBuilder withScore1(int score1) {
        match.setScore1(score1);
        return this;
    }

    public MatchBuilder withScore2(int score2) {
        match.setScore2(score2);
        return this;
    }

    public Match build() {
        return match;
    }
}

