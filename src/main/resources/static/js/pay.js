document.addEventListener('DOMContentLoaded', function () {
    // ===================== XỬ LÝ CHECKBOX SHIPPING =====================
    const checkbox = document.getElementById('different-shipping');
    const shippingInfo = document.getElementById('shipping-info');

    if (checkbox && shippingInfo) {
        const shippingInputs = shippingInfo.querySelectorAll('input');

        checkbox.addEventListener('change', function () {
            if (checkbox.checked) {
                shippingInfo.classList.remove('hidden');
                shippingInputs.forEach(input => input.disabled = false);
            } else {
                shippingInfo.classList.add('hidden');
                shippingInputs.forEach(input => input.disabled = true);
            }
        });
    }

    // ===================== BANNER TỰ ĐỘNG CHẠY =====================
    const wrapper = document.getElementById("slideWrapper");
    const slides = document.querySelectorAll(".bannerSlide");
    const slideCount = slides.length;
    const slideWidth = 100;

    let currentIndex = 0;
    let intervalId;

    function updatePosition(animate = true) {
        wrapper.style.transition = animate ? "transform 0.4s ease" : "none";
        wrapper.style.transform = `translateX(-${currentIndex * slideWidth}%)`;
    }

    function startAutoSlide() {
        intervalId = setInterval(() => {
            currentIndex++;
            updatePosition(true);

            if (currentIndex === slideCount - 1) {
                setTimeout(() => {
                    wrapper.style.transition = "none";
                    currentIndex = 0;
                    updatePosition(false);
                }, 400);
            }
        }, 10000);
    }

    if (wrapper && slides.length > 0) {
        updatePosition(false);
        startAutoSlide();
    }
});

// tính tổng tiền đơn hàng
document.addEventListener("DOMContentLoaded", function () {
    let totalCells = document.querySelectorAll("#total-cell");
    let grandTotal = 0;

    totalCells.forEach(cell => {
        // Xóa dấu chấm/thanh phân cách nếu có, rồi parse thành số
        let value = cell.textContent.replace(/\./g, "").trim();
        grandTotal += parseInt(value, 10) || 0;
    });

    // Hiển thị vào ô "Tổng cộng"
    let tongCongCell = document.querySelector(".tong-cong");
    if (tongCongCell) {
        tongCongCell.textContent = grandTotal.toLocaleString("vi-VN");
    }
});
