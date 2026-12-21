/**
 * Sandeep Hotel & Luxury Suites - Interactive Frontend JavaScript
 */

document.addEventListener('DOMContentLoaded', () => {
    initBookingFormCalculations();
});

function initBookingFormCalculations() {
    const checkInInput = document.getElementById('checkIn');
    const checkOutInput = document.getElementById('checkOut');
    const totalPriceElem = document.getElementById('totalPrice');

    if (!checkInInput || !checkOutInput || !totalPriceElem) return;

    const today = new Date().toISOString().split('T')[0];
    checkInInput.min = today;

    function calculateTotal() {
        const checkInDate = new Date(checkInInput.value);
        const checkOutDate = new Date(checkOutInput.value);
        const pricePerNight = 220; // Default suite rate

        if (checkInInput.value) {
            const nextDay = new Date(checkInDate);
            nextDay.setDate(nextDay.getDate() + 1);
            checkOutInput.min = nextDay.toISOString().split('T')[0];
        }

        if (checkInDate && checkOutDate && checkOutDate > checkInDate) {
            const timeDiff = checkOutDate.getTime() - checkInDate.getTime();
            const nights = Math.ceil(timeDiff / (1000 * 3600 * 24));
            const total = nights * pricePerNight;
            totalPriceElem.innerText = `$${total.toFixed(2)} (${nights} nights)`;
        } else {
            totalPriceElem.innerText = `$0.00`;
        }
    }

    checkInInput.addEventListener('change', calculateTotal);
    checkOutInput.addEventListener('change', calculateTotal);
}
