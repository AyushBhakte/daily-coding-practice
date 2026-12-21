/**
 * Sandeep Hotel & Luxury Suites - Interactive Frontend JavaScript
 */

document.addEventListener('DOMContentLoaded', () => {
    initBookingFormCalculations();
    initRoomFilters();
});

// Calculate booking total dynamic price based on check-in/out dates and room rate
function initBookingFormCalculations() {
    const checkInInput = document.getElementById('checkIn');
    const checkOutInput = document.getElementById('checkOut');
    const pricePerNightElem = document.getElementById('pricePerNight');
    const totalPriceElem = document.getElementById('totalPrice');
    const nightsCountElem = document.getElementById('nightsCount');

    if (!checkInInput || !checkOutInput || !pricePerNightElem || !totalPriceElem) return;

    // Set min date to today for check-in
    const today = new Date().toISOString().split('T')[0];
    checkInInput.min = today;
    
    function calculateTotal() {
        const checkInDate = new Date(checkInInput.value);
        const checkOutDate = new Date(checkOutInput.value);
        const pricePerNight = parseFloat(pricePerNightElem.dataset.price || pricePerNightElem.innerText.replace('$', ''));

        if (checkInInput.value) {
            // Check-out must be after check-in
            const nextDay = new Date(checkInDate);
            nextDay.setDate(nextDay.getDate() + 1);
            checkOutInput.min = nextDay.toISOString().split('T')[0];
        }

        if (checkInDate && checkOutDate && checkOutDate > checkInDate) {
            const timeDiff = checkOutDate.getTime() - checkInDate.getTime();
            const nights = Math.ceil(timeDiff / (1000 * 3600 * 24));
            const total = nights * pricePerNight;

            if (nightsCountElem) nightsCountElem.innerText = `${nights} night${nights > 1 ? 's' : ''}`;
            totalPriceElem.innerText = `$${total.toFixed(2)}`;
        } else {
            if (nightsCountElem) nightsCountElem.innerText = `0 nights`;
            totalPriceElem.innerText = `$0.00`;
        }
    }

    checkInInput.addEventListener('change', calculateTotal);
    checkOutInput.addEventListener('change', calculateTotal);
}

// Client side filtering for rooms page
function initRoomFilters() {
    const filterButtons = document.querySelectorAll('.filter-btn');
    const roomCards = document.querySelectorAll('.room-card');

    if (!filterButtons.length || !roomCards.length) return;

    filterButtons.forEach(btn => {
        btn.addEventListener('click', () => {
            filterButtons.forEach(b => b.classList.remove('active'));
            btn.classList.add('active');

            const category = btn.dataset.category;

            roomCards.forEach(card => {
                if (category === 'all' || card.dataset.category === category) {
                    card.style.display = 'flex';
                } else {
                    card.style.display = 'none';
                }
            });
        });
    });
}
