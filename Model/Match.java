package Model;

public class Match {
    private String matchId;
    private Team team1;
    private Team team2;
    private String venue;
    private String date;
    private String time;
    private String status;
    private Innings inningsA;
    private Innings inningsB;
    private boolean isFirstInnings;
    

    public Match(String matchId, Team team1, Team team2, String venue, String date, String time, String status,
            Innings inningsA, Innings inningsB, boolean isFirstInnings) {
        this.matchId = matchId;
        this.team1 = team1;
        this.team2 = team2;
        this.venue = venue;
        this.date = date;
        this.time = time;
        this.status = status;
        this.inningsA = inningsA;
        this.inningsB = inningsB;
        this.isFirstInnings = true;
    }

    public boolean isFirstInnings() {
        return isFirstInnings;
    }

    public void setFirstInnings(boolean isFirstInnings) {
        this.isFirstInnings = isFirstInnings;
    }

    public String getMatchId() {
        return matchId;
    }

    public void setMatchId(String matchId) {
        this.matchId = matchId;
    }

    public Team getTeam1() {
        return team1;
    }

    public void setTeam1(Team team1) {
        this.team1 = team1;
    }

    public Team getTeam2() {
        return team2;
    }

    public void setTeam2(Team team2) {
        this.team2 = team2;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Innings getInningsA() {
        return inningsA;
    }

    public void setInningsA(Innings inningsA) {
        this.inningsA = inningsA;
    }

    public Innings getInningsB() {
        return inningsB;
    }

    public void setInningsB(Innings inningsB) {
        this.inningsB = inningsB;
    }

}
