document.addEventListener('DOMContentLoaded', () => {
    const auctionDetails = document.getElementById('auction-details');
    const urlParams = new URLSearchParams(window.location.search);
    const auctionId = urlParams.get('id');

    if (!auctionId) {
        auctionDetails.innerHTML = '<p>No auction ID provided.</p>';
        return;
    }

    fetch(`/api/auctions/${auctionId}`)
        .then(response => {
            if (!response.ok) {
                throw new Error('Auction not found');
            }
            return response.json();
        })
        .then(item => {
            auctionDetails.innerHTML = `
                <div class="auction-item-details">
                    <img src="${item.imageUrl}" alt="${item.name}">
                    <div class="info">
                        <h2>${item.name}</h2>
                        <p>${item.description}</p>
                        <div class="price">Current Price: $${item.currentPrice.toFixed(2)}</div>
                        <div class="timer" id="timer-${item.id}"></div>
                        <form id="bid-form">
                            <input type="number" id="bid-amount" placeholder="Enter your bid" step="0.01" required>
                            <input type="hidden" id="user-id" value="1"> <!-- Hardcoded user ID for now -->
                            <button type="submit" class="btn">Place Bid</button>
                        </form>
                        <div id="bid-message"></div>
                    </div>
                </div>
            `;
            updateTimer(item.id, item.endTime);
            setupBidForm(item.id);
        })
        .catch(error => {
            auctionDetails.innerHTML = `<p>${error.message}</p>`;
        });

    function updateTimer(itemId, endTime) {
        const timerElement = document.getElementById(`timer-${itemId}`);
        const end = new Date(endTime).getTime();

        const interval = setInterval(() => {
            const now = new Date().getTime();
            const distance = end - now;

            if (distance < 0) {
                clearInterval(interval);
                timerElement.innerHTML = 'Auction Ended';
                return;
            }

            const days = Math.floor(distance / (1000 * 60 * 60 * 24));
            const hours = Math.floor((distance % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60));
            const minutes = Math.floor((distance % (1000 * 60 * 60)) / (1000 * 60));
            const seconds = Math.floor((distance % (1000 * 60)) / 1000);

            timerElement.innerHTML = `Time left: ${days}d ${hours}h ${minutes}m ${seconds}s`;
        }, 1000);
    }

    function setupBidForm(auctionId) {
        const bidForm = document.getElementById('bid-form');
        const bidMessage = document.getElementById('bid-message');

        bidForm.addEventListener('submit', event => {
            event.preventDefault();
            const bidAmount = document.getElementById('bid-amount').value;
            const userId = document.getElementById('user-id').value;

            fetch(`/api/auctions/${auctionId}/bids`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    amount: parseFloat(bidAmount),
                    userId: parseInt(userId)
                }),
            })
            .then(response => {
                if (response.ok) {
                    bidMessage.textContent = 'Bid placed successfully!';
                    bidMessage.style.color = 'green';
                    // Refresh the page to see the new price
                    setTimeout(() => window.location.reload(), 2000);
                } else {
                    bidMessage.textContent = 'Error placing bid. Your bid may be too low.';
                    bidMessage.style.color = 'red';
                }
            });
        });
    }
});
