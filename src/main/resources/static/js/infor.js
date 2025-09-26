document.addEventListener("DOMContentLoaded", function () {
    window.updateQuantity = function (change) {
        const input = document.getElementById("quantity");
        let value = parseInt(input.value) + change;
        if (value < 1) value = 1;
        input.value = value;
    };
});
