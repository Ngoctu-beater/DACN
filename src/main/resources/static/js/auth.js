document.addEventListener("DOMContentLoaded", function () {
    // Validate form đăng ký
    const registerForm = document.getElementById("register-form");
    if (registerForm) {
        registerForm.addEventListener("submit", function (e) {
            const email = document.getElementById("register-email").value.trim();
            const password = document.getElementById("register-password").value;
            const confirmPassword = document.getElementById("confirm-password").value;

            // Kiểm tra bắt buộc
            if (!email || !password || !confirmPassword) {
                e.preventDefault();
                alert("Vui lòng điền đầy đủ thông tin để đăng ký.");
                return;
            }

            // Kiểm tra email
            const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!emailPattern.test(email)) {
                e.preventDefault();
                alert("Email không hợp lệ.");
                return;
            }

            if (password.length < 6) {
                e.preventDefault();
                alert("Mật khẩu phải có ít nhất 6 ký tự.");
                return;
            }

            if (password !== confirmPassword) {
                e.preventDefault();
                alert("Mật khẩu xác nhận không khớp.");
                return;
            }
        });
    }

    // Validate form đăng nhập
    const loginForm = document.getElementById("login-form");
    if (loginForm) {
        loginForm.addEventListener("submit", function (e) {
            const loginEmail = document.getElementById("login-email").value.trim();
            const loginPassword = document.getElementById("login-password").value;

            if (!loginEmail || !loginPassword) {
                e.preventDefault();
                alert("Vui lòng không để trống email và mật khẩu.");
                return;
            }
        });
    }
});

document.addEventListener("DOMContentLoaded", function () {
    // Chuyển giữa đăng ký và đăng nhập
    const showRegister = document.getElementById("show-register");
    const showLogin = document.getElementById("show-login");
    const banner = document.getElementById("banner");

    showRegister.addEventListener("click", () => banner.classList.add("right"));
    showLogin.addEventListener("click", () => banner.classList.remove("right"));
});

const params = new URLSearchParams(window.location.search);
const formType = params.get("form");

if (formType === "register") {
    document.getElementById("banner").classList.add("right");   // mở form đăng ký
} else {
    document.getElementById("banner").classList.remove("right"); // mặc định login
}

// const urlParams = new URLSearchParams(window.location.search);
// const formType = urlParams.get("form"); // lấy giá trị form=login/register
//
// if (formType === "register") {
//     banner?.classList.add("right");  // show form register
// } else if (formType === "login") {
//     banner?.classList.remove("right"); // show form login
// }