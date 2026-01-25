/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.sql.Date;

/**
 *
 * @author Lenovo
 */
public class BookingDTO {
    private int bookingID;
    private String userID;
    private String eventID;
    private String eventName; // *Quan trọng: Dùng để hiện thị tên sự kiện trong History
    private int quantity;
    private double totalPrice;
    private Date bookingDate;

    public BookingDTO() {}

    // Constructor đầy đủ
    public BookingDTO(int bookingID, String userID, String eventID, String eventName, int quantity, double totalPrice, Date bookingDate) {
        this.bookingID = bookingID;
        this.userID = userID;
        this.eventID = eventID;
        this.eventName = eventName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.bookingDate = bookingDate;
    }

    // Constructor dùng để Insert (khi mua chưa có ID và Name)
    public BookingDTO(String userID, String eventID, int quantity, double totalPrice, Date bookingDate) {
        this.userID = userID;
        this.eventID = eventID;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.bookingDate = bookingDate;
    }

    // GETTER & SETTER (Bro tự generate nhé - Alt+Insert)
    public int getBookingID() { return bookingID; }
    public String getUserID() { return userID; }
    public String getEventID() { return eventID; }
    public String getEventName() { return eventName; } // Nhớ getter này
    public void setEventName(String eventName) { this.eventName = eventName; }
    public int getQuantity() { return quantity; }
    public double getTotalPrice() { return totalPrice; }
    public Date getBookingDate() { return bookingDate; }
}
