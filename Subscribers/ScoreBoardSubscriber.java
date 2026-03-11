package Subscribers;

import java.util.List;

import Model.Innings;
import Model.Match;
import Producers.Producer;

public class ScoreBoardSubscriber implements Subscriber {
    private Match match;
    private List<Producer> producers;

    public ScoreBoardSubscriber(Match match, List<Producer> producers) {
        this.match = match;
        this.producers = producers;
        for (Producer producer : producers){
            producer.subscribe(this);
        }
    }

    public void update(Producer producer) {
        boolean isFirstInnings = producer.getMatchData().isFirstInnings();
        Innings inningsPrdoucer = isFirstInnings ? producer.getMatchData().getInningsA()
                : producer.getMatchData().getInningsB();
        Innings inningsSubscriber = isFirstInnings ? match.getInningsA() : match.getInningsB();
        inningsSubscriber.setCurrentScore(inningsPrdoucer.getCurrentScore());
        inningsSubscriber.setCurrentOver(inningsPrdoucer.getCurrentOver());
        inningsSubscriber.setCurrentBall(inningsPrdoucer.getCurrentBall());
        inningsSubscriber.setWickets(inningsPrdoucer.getWickets());

    }

}
