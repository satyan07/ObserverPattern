package Producers;

import java.util.HashSet;
import java.util.Set;

import Model.Match;
import Subscribers.Subscriber;

public class ICCScoreProducer implements Producer {

    private Match match;
    private Set<Subscriber> subscribers;

    public ICCScoreProducer(Match match) {
        this.match = match;
        this.subscribers = new HashSet<>();
    }

    public void scoreUpdated() {
        // We will call the apiLayer to get the data
        // This is present in our system which will used to fetch the data from external Server 
        // and then help update our internal services correctly.
        // Some api or mechanism to fetch the data, this is an implementation of PUSH Mechanism
        this.notifySubscribers();
    }

    @Override
    public Match getMatchData() {
        return this.match;
    }

    @Override
    public void subscribe(Subscriber subscriber) {
        this.subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        this.subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers() {
        for (Subscriber sub : this.subscribers){
            sub.update(this);
        }
    }

}
