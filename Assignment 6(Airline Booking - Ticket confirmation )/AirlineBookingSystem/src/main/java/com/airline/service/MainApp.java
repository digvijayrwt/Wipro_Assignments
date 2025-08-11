package com.airline.service;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");

        TicketService ticketService = (TicketService) context.getBean("ticketService");

        ticketService.confirmBooking("FL123", "USER456"); // Expected: Flight FL123 is full
        ticketService.confirmBooking("FL999", "USER456"); // Expected: Booking confirmed
    }
}
