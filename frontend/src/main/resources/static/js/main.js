document.addEventListener('DOMContentLoaded', () => {
    const auctionList = document.getElementById('auction-list');

    fetch('/api/auctions')
        .then(response => response.json())
        .then(data => {
            if (data.length === 0) {
                auctionList.innerHTML = '<p>No auction items available.</p>';
                return;
            }

            const html = data.map(item => `
                <div class="auction-item">
                    <img src="${item.imageUrl}" alt="${item.name}">
                    <h2>${item.name}</h2>
                    <div class="price">Current Price: $${item.currentPrice.toFixed(2)}</div>
                    <div class="timer" id="timer-${item.id}"></div>
                    <a href="auction.html?id=${item.id}" class="btn">View Details</a>
                </div>
            `).join('');
            auctionList.innerHTML = html;

            data.forEach(item => {
                updateTimer(item.id, item.endTime);
            });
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
});
