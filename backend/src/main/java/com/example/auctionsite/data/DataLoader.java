package com.example.auctionsite.data;

import com.example.auctionsite.model.AuctionItem;
import com.example.auctionsite.model.User;
import com.example.auctionsite.repository.AuctionItemRepository;
import com.example.auctionsite.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final AuctionItemRepository auctionItemRepository;
    private final UserRepository userRepository;

    public DataLoader(AuctionItemRepository auctionItemRepository, UserRepository userRepository) {
        this.auctionItemRepository = auctionItemRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create users
        User user1 = new User();
        user1.setUsername("user1");
        user1.setPassword("password");
        userRepository.save(user1);

        User user2 = new User();
        user2.setUsername("user2");
        user2.setPassword("password");
        userRepository.save(user2);

        // Create auction items
        AuctionItem item1 = new AuctionItem();
        item1.setName("Vintage Camera");
        item1.setDescription("A classic vintage camera in working condition.");
        item1.setStartingPrice(new BigDecimal("100.00"));
        item1.setCurrentPrice(new BigDecimal("100.00"));
        item1.setStartTime(LocalDateTime.now());
        item1.setEndTime(LocalDateTime.now().plusDays(7));
        item1.setImageUrl("https://i.imgur.com/gT7h4aA.jpeg");
        auctionItemRepository.save(item1);

        AuctionItem item2 = new AuctionItem();
        item2.setName("Antique Pocket Watch");
        item2.setDescription("A beautiful gold-plated pocket watch from the 19th century.");
        item2.setStartingPrice(new BigDecimal("250.00"));
        item2.setCurrentPrice(new BigDecimal("250.00"));
        item2.setStartTime(LocalDateTime.now());
        item2.setEndTime(LocalDateTime.now().plusDays(10));
        item2.setImageUrl("https://i.imgur.com/A8CoQe4.jpeg");
        auctionItemRepository.save(item2);
    }
}
