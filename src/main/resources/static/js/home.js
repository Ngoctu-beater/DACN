// Ấn sản phầm bất kì thì chuyển sang trang thông tin chi tiết
document.addEventListener("DOMContentLoaded", function () {
    const productCards = document.querySelectorAll(".product-card");

    productCards.forEach(function (card) {
        card.style.cursor = "pointer"; // Con trỏ bàn tay
        card.addEventListener("click", function () {
            const petId = card.dataset.id; // Lấy ID từ data-id
            window.location.href = `/pets/infor/${petId}`; // Điều hướng đến trang chi tiết
        });
    });
});

//   Banner chuyển động
const wrapper = document.getElementById("slideWrapper");
const slides = document.querySelectorAll(".bannerSlide");
const slideCount = slides.length;
const slideWidth = 100; // %
let currentIndex = 0;
let intervalId;

function updatePosition(animate = true) {
    wrapper.style.transition = animate ? "transform 1.5s ease" : "none";
    wrapper.style.transform = `translateX(-${currentIndex * slideWidth}%)`;
}

function startAutoSlide() {
    intervalId = setInterval(() => {
        currentIndex++;
        updatePosition(true);

        if (currentIndex === slideCount - 1) {
            // Khi đến ảnh clone, nhảy lại ảnh đầu (index = 0) sau hiệu ứng
            setTimeout(() => {
                wrapper.style.transition = "none";
                currentIndex = 0;
                updatePosition(false);
            }, 400); // 0.4s khớp thời gian transition
        }
    }, 10000);
}

updatePosition(false);
startAutoSlide();