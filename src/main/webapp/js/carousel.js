// Carosello Automatico Recensioni
document.addEventListener('DOMContentLoaded', function() {
    const reviews = document.querySelectorAll('.review');
    if (reviews.length <= 1) return; // Se c'è solo una o nessuna recensione, non fa nulla
    
    let currentIndex = 0;
    
    function showReview(index) {
        reviews.forEach((review, i) => {
            review.classList.remove('active');
        });
        reviews[index].classList.add('active');
    }
    
    function nextReview() {
        currentIndex = (currentIndex + 1) % reviews.length;
        showReview(currentIndex);
    }
    
    // Cambia recensione ogni 5 secondi
    setInterval(nextReview, 5000);
});
