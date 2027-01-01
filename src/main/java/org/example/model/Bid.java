package org.example.model;

import java.time.LocalDateTime;

/** Represents a bid placed by a bidder on an auction lot. **/
public class Bid {
    private int id;
    private double amount;
    private LocalDateTime dateTime;
    private AuctionLot lot;
    private Bidder bidder;

    public Bid(int id, double amount, LocalDateTime dateTime, AuctionLot lot, Bidder bidder) {
        this.id = id;
        this.amount = amount;
        this.dateTime = dateTime;
        this.lot = lot;
        this.bidder = bidder;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public AuctionLot getLot() {
        return lot;
    }

    public void setLot(AuctionLot lot) {
        this.lot = lot;
    }

    public Bidder getBidder() {
        return bidder;
    }

    public void setBidder(Bidder bidder) {
        this.bidder = bidder;
    }
}
