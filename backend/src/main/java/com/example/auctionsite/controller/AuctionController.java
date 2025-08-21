package com.example.auctionsite.controller;

import com.example.auctionsite.controller.dto.BidRequest;
import com.example.auctionsite.model.AuctionItem;
import com.example.auctionsite.model.Bid;
import com.example.auctionsite.service.AuctionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/auctions")
public class AuctionController {

    private final AuctionService auctionService;

    public AuctionController(AuctionService auctionService) {
        this.auctionService = auctionService;
    }

    @GetMapping
    public List<AuctionItem> getAllAuctions() {
        return auctionService.getAllAuctionItems();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuctionItem> getAuctionById(@PathVariable Long id) {
        Optional<AuctionItem> auctionItem = auctionService.getAuctionItemById(id);
        return auctionItem.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/bids")
    public ResponseEntity<Bid> placeBid(@PathVariable Long id, @RequestBody BidRequest bidRequest) {
        try {
            Bid newBid = auctionService.placeBid(id, bidRequest);
            return ResponseEntity.ok(newBid);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
