package NaivePullMechanism;

public class CricBuzz {

    private int runs;
    private int wickets;
    private int overs;
    private IccApiService iccApiService;

    public CricBuzz() {
        this.iccApiService = new IccApiService(0, 0, 0);
    }
    //This is an implementation of PULL MECHANISHM
    public void updateScore(int runs, int wickets, int overs) {
        while (true) {
            iccApiService.updateScore(runs, wickets, overs);
            if (this.runs != iccApiService.getRuns() ||
                    this.overs != iccApiService.getOvers() ||
                    this.wickets != iccApiService.getWickets()) {
                this.runs = iccApiService.getRuns();
                this.wickets = iccApiService.getWickets();
                this.overs = iccApiService.getOvers();
                System.out.println("Runs:" + this.runs + "Wickets" + this.wickets + "Overs" + this.overs);
            }
        }
    }

/* IN MY OPINION, FEW OBSERVATION POINTS :
- updateScore WITH arguments seems misleading, as they imply input, but we are actuallu pulling the data 
- Entity score for comparision*/


}
