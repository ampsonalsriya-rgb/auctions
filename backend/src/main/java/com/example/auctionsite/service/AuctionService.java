package com.example.auctionsite.service;

import com.example.auctionsite.controller.dto.BidRequest;
import com.example.auctionsite.model.AuctionItem;
import com.example.auctionsite.model.Bid;
import com.example.auctionsite.model.User;
import com.example.auctionsite.repository.AuctionItemRepository;
import com.example.auctionsite.repository.BidRepository;
import com.example.auctionsite.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AuctionService {

    private final AuctionItemRepository auctionItemRepository;
    private final BidRepository bidRepository;
    private final UserRepository userRepository;

    public AuctionService(AuctionItemRepository auctionItemRepository, BidRepository bidRepository, UserRepository userRepository) {
        this.auctionItemRepository = auctionItemRepository;
        this.bidRepository = bidRepository;
        this.userRepository = userRepository;
    }

    public List<AuctionItem> getAllAuctionItems() {
        return auctionItemRepository.findAll();
    }

    public Optional<AuctionItem> getAuctionItemById(Long id) {
        return auctionItemRepository.findById(id);
    }

    @Transactional
    public Bid placeBid(Long auctionId, BidRequest bidRequest) {
        AuctionItem auctionItem = auctionItemRepository.findById(auctionId)
                .orElseThrow(() -> new IllegalArgumentException("Auction not found"));

        User user = userRepository.findById(bidRequest.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (bidRequest.getAmount().compareTo(auctionItem.getCurrentPrice()) <= 0) {
            throw new IllegalArgumentException("Bid amount must be higher than the current price.");
        }

        auctionItem.setCurrentPrice(bidRequest.getAmount());
        auctionItemRepository.save(auctionItem);

        Bid bid = new Bid();
        bid.setAuctionItem(auctionItem);
        bid.setUser(user);
        bid.setAmount(bidRequest.getAmount());
        bid.setBidTime(LocalDateTime.now());

        return bidRepository.save(bid);
    }
}
