package Subscribers;

import Producers.Producer;

public interface Subscriber {
    void update(Producer producer);

}
