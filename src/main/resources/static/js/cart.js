document.addEventListener('DOMContentLoaded', function () {

    // Hover sản phẩm
    document.querySelectorAll('.product-card').forEach(card => {
        card.addEventListener('mouseenter', () => card.classList.add('shadow-md'));
        card.addEventListener('mouseleave', () => card.classList.remove('shadow-md'));
        card.addEventListener('click', () => {
            const productName = card.querySelector('h3')?.textContent || '';
            const productPrice = card.querySelector('p')?.textContent || '';
        });
    });

    function updateCartTotal() {
        let total = 0;
        document.querySelectorAll('.item-subtotal').forEach(el => {
            total += parseCurrency(el.textContent);
        });

        const formatted = formatCurrency(total) + ' đ';
        const subtotalElement = document.querySelector('.cart-subtotal');
        const totalElement = document.querySelector('.cart-total');
        if (subtotalElement) subtotalElement.textContent = formatted;
        if (totalElement) totalElement.textContent = formatted;
    }

    function formatCurrency(amount) {
        return amount.toString().replace(/\B(?=(\d{3})+(?!\d))/g, '.');
    }

    function parseCurrency(str) {
        return parseInt(str.replace(/\./g, '').replace(' đ', '').trim()) || 0;
    }
});



document.addEventListener("DOMContentLoaded", function () {
    const checkboxes = document.querySelectorAll(".select-item");
    const cartSummary = document.getElementById("cart-summary");

    checkboxes.forEach(checkbox => {
        checkbox.addEventListener("change", function () {
            const isAnyChecked = Array.from(checkboxes).some(cb => cb.checked);
            if (isAnyChecked) {
                cartSummary.classList.remove("hidden");
            } else {
                cartSummary.classList.add("hidden");
            }
        });
    });
});

// xử lý khi tích chọn sản phẩm
document.addEventListener("DOMContentLoaded", function () {
    const checkboxes = document.querySelectorAll(".select-item");
    const summary1 = document.getElementById("cart-summary-1");
    const summary2 = document.getElementById("cart-summary");
    const subtotalEls = document.querySelectorAll(".cart-subtotal");
    const totalEls = document.querySelectorAll(".cart-total");

    function updateSummaryBox() {
        let tong = 0;
        let coChon = false;

        checkboxes.forEach((cb) => {
            if (cb.checked) {
                coChon = true;
                // Tìm dòng hiện tại
                const row = cb.closest("tr");
                // Lấy giá và số lượng
                const giaText = row.querySelector(".text-orange")?.textContent || "0";
                const gia = parseInt(giaText.replace(/\D/g, "")) || 0;
                const soLuong = parseInt(row.querySelector(".quantity-input")?.value || "1");
                tong += gia * soLuong;
            }
        });

        if (coChon) {
            summary1.classList.add("hidden");
            summary2.classList.remove("hidden");
            subtotalEls.forEach(el => el.textContent = tong.toLocaleString("vi-VN") + " đ");
            totalEls.forEach(el => el.textContent = tong.toLocaleString("vi-VN") + " đ");
        } else {
            summary1.classList.remove("hidden");
            summary2.classList.add("hidden");
            subtotalEls.forEach(el => el.textContent = "0 đ");
            totalEls.forEach(el => el.textContent = "0 đ");
        }
    }

    // Gắn sự kiện cho tất cả checkbox
    checkboxes.forEach(cb => cb.addEventListener("change", updateSummaryBox));
    // Gọi khi load trang
    updateSummaryBox();

    // Nút thanh toán ở #cart-summary-1
    document.querySelector("#cart-summary-1 button")?.addEventListener("click", function (e) {
        const coChon = Array.from(checkboxes).some(cb => cb.checked);
        if (!coChon) {
            e.preventDefault();
            const tb = document.getElementById("thongBao");
            tb.classList.remove("hidden");
            setTimeout(() => tb.classList.add("hidden"), 2000);
        }
    });
});

const csrfToken = document.querySelector('meta[name="_csrf"]').getAttribute("content");
const csrfHeader = document.querySelector('meta[name="_csrf_header"]').getAttribute("content");


// tăng giảm số lượng
document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll(".increase-quantity, .decrease-quantity").forEach(btn => {
        btn.addEventListener("click", function () {
            const row = btn.closest("tr");
            const input = row.querySelector(".quantity-input");
            let value = parseInt(input.value) || 1;
            value += btn.classList.contains("increase-quantity") ? 1 : -1;
            if (value < 1) value = 1;
            input.value = value;

            // Lấy đúng petId từ <tr>
            const petId = row.getAttribute("data-id");
            fetch("/pets/user/updatecart", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    [csrfHeader]: csrfToken
                },
                body: JSON.stringify({petId: petId, quantity: value})
            }).then(() => {
                // Cập nhật tạm tính và tổng tiền như trước
                const priceText = row.querySelector(".text-orange")?.textContent || "0";
                const price = parseInt(priceText.replace(/\D/g, "")) || 0;
                row.querySelector(".tam-tinh").textContent = (price * value).toLocaleString("vi-VN") + "₫";
                if (typeof updateSummaryBox === "function") updateSummaryBox();
            });
        });
    });
});

// xóa sản phẩm khỏi giỏ hàng
document.querySelectorAll('.remove-btn').forEach(btn => {
    btn.addEventListener('click', function() {
        if (confirm('Bạn có chắc chắn muốn xoá sản phẩm này khỏi giỏ hàng?')) {
            const row = btn.closest('tr');
            const petId = row.getAttribute('data-id');
            fetch("/pets/user/removecart", {
                method: "DELETE",
                headers: {
                    "Content-Type": "application/json",
                    [csrfHeader]: csrfToken
                },
                body: JSON.stringify({petId: petId})
            }).then(() => {
                row.remove();
            });
        }
    });
});

// nút thanh toán
async function proceedToCheckout() {
    // Lấy danh sách item được chọn trong giỏ hàng
    const checkboxes = document.querySelectorAll('.select-item:checked');

    // Tạo danh sách item JSON
    const selectedItems = Array.from(checkboxes).map(cb => {
        const row = cb.closest("tr");

        return {
            name: row.querySelector(".product-name").textContent,
            price: parseFloat(row.querySelector(".text-orange").dataset.price),
            quantity: parseInt(row.querySelector(".quantity-input").value),
            total: parseFloat((row.querySelector(".text-orange").textContent).replace(/\./g, "")) * parseInt(row.querySelector(".quantity-input").value)
        };
    });

    try {
        const res = await fetch("/pets/user/checkout", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                [csrfHeader]: csrfToken
            },
            body: JSON.stringify(selectedItems)
        });

        const data = await res.json();

        if (data.ok) {
            // Chuyển hướng sang trang thanh toán
            window.location.href = data.redirect;
        } else {
            alert("Có lỗi xảy ra khi chuyển sang thanh toán!");
        }
    } catch (err) {
        console.error("Lỗi khi gửi request checkout:", err);
        alert("Không thể kết nối đến server!");
    }
}