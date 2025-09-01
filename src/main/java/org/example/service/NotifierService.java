package org.example.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NotifierService {
    private final Map<EventEnum, List<EventListemer>> listemers = new HashMap<>(){{
        put(EventEnum.CLEAR_SPACE,new ArrayList<>());

    }};


    public void subscribe(final EventEnum eventType,EventListemer listemer){
        var selecttedListemers = listemers.get(eventType);

        selecttedListemers.add(listemer);

    }

    public void notify(final EventEnum eventType){
        listemers.get(eventType).forEach(l -> l.update(eventType));
    }


}
