package com.hotel.event.main;

import com.hotel.event.service.EventService;

public class EventManager {

    public static void main(String[] args) {

        EventService service = new EventService();

        service.execute();
    }
}