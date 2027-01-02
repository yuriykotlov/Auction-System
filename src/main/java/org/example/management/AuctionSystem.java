package org.example.management;

import org.example.model.*;
import org.example.structures.*;

import java.time.LocalDateTime;

public class AuctionSystem {
    private CustomLinkedList<AuctionLot> lots = new CustomLinkedList<>();
    private CustomLinkedList<Bidder> bidders = new CustomLinkedList<>();
    private CustomLinkedList<Bid> bids = new CustomLinkedList<>();
    private HashTable<AuctionLot> lotIndex = new HashTable<>(101);
    private HashTable<Bidder> bidderIndex = new HashTable<>(101);
    private HashTable<Bid> bidIndex = new HashTable<>(101);

    public boolean addLot(AuctionLot lot) {
        if (lot == null || lot.getId() <= 0 ||
                lotIndex.get(lot.getId()) != null) {
            return false;
        }

        lots.add(lot);
        lotIndex.put(lot.getId(), lot);
        return true;
    }

    public boolean addBidder(Bidder bidder) {
        if (bidder == null || bidder.getId() <= 0 ||
                bidderIndex.get(bidder.getId()) != null) {
            return false;
        }

        bidders.add(bidder);
        bidderIndex.put(bidder.getId(), bidder);
        return true;
    }

    public boolean addBid(Bid bid) {
        // Check required data
        if (bid == null || bid.getLot() == null ||
                bid.getBidder() == null) {
            return false;
        }

        // Find the lot and bidder
        AuctionLot lot = lotIndex.get(bid.getLot().getId());
        Bidder bidder = bidderIndex.get(bid.getBidder().getId());

        // Check IDs, sale status and amount
        if (lot != bid.getLot() || bidder != bid.getBidder() ||
                lot.isSold() || bid.getId() <= 0 ||
                bidIndex.get(bid.getId()) != null ||
                !Double.isFinite(bid.getAmount()) ||
                bid.getAmount() <= 0) {
            return false;
        }

        // Check if the new bid is higher
        ListNode<Bid> current = bids.getHead();

        while (current != null) {
            Bid existing = current.getData();

            if (existing.getLot() == lot &&
                    existing.getAmount() >= bid.getAmount()) {
                return false;
            }

            current = current.getNext();
        }

        // Save the bid in the list and hash table
        bids.add(bid);
        bidIndex.put(bid.getId(), bid);
        return true;
    }

    public boolean sellLot(int id) {
        // Find the lot
        AuctionLot lot = lotIndex.get(id);
        if (lot == null || lot.isSold()) {
            return false;
        }

        // Find the highest bid
        Bid highest = null;
        ListNode<Bid> current = bids.getHead();
        while (current != null) {
            Bid bid = current.getData();

            if (bid.getLot() == lot &&
                    (highest == null || bid.getAmount() > highest.getAmount())) {
                highest = bid;
            }

            current = current.getNext();
        }

        // Sell the lot
        if (highest == null) {
            return false;
        }
        lot.setSold(true);
        lot.setFinalPrice(highest.getAmount());
        lot.setSaleDate(LocalDateTime.now());

        return true;
    }
}

