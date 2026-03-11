
package Producers;

import Model.Match;
import Subscribers.Subscriber;

public interface Producer {
    Match getMatchData();

    void subscribe(Subscriber subscriber);

    void unsubscribe(Subscriber subscriber);

    void notifySubscribers();

}
