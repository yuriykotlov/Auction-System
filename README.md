# Auction Information System

JavaFX auction management project.

## Model

- `AuctionLot` stores item details and sale information. Used when listing, editing and selling an item.
- `Bidder` stores bidder contact details. Used when registering a bidder and showing their bid history.
- `Bid` stores the amount, time, lot and bidder. Used when placing an offer and finding the highest bid.

Each bid links one lot to one bidder. IDs remain fixed after creation.
