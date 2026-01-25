/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author Lenovo
 */
public class EventStatsDTO {
    private String eventName;
    private int soldTickets;
    private double totalRevenue;

    public EventStatsDTO(String eventName, int soldTickets, double totalRevenue) {
        this.eventName = eventName;
        this.soldTickets = soldTickets;
        this.totalRevenue = totalRevenue;
    }
    // Getter
    public String getEventName() { return eventName; }
    public int getSoldTickets() { return soldTickets; }
    public double getTotalRevenue() { return totalRevenue; }
}
