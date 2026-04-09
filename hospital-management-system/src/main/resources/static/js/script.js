// 🚀 Run after page load
document.addEventListener("DOMContentLoaded", function () {

    console.log("HMS JS Loaded ✅");

    // 🧑 Patient Form Validation
    const patientForm = document.querySelector("form[action='/patients/save']");
    if (patientForm) {
        patientForm.addEventListener("submit", function (e) {

            const name = document.querySelector("input[name='name']").value.trim();
            const age = document.querySelector("input[name='age']").value;
            const phone = document.querySelector("input[name='phone']")?.value;

            if (name.length < 3) {
                alert("Name must be at least 3 characters");
                e.preventDefault();
            }

            if (age <= 0 || age > 120) {
                alert("Enter valid age");
                e.preventDefault();
            }

            if (phone && phone.length !== 10) {
                alert("Phone must be 10 digits");
                e.preventDefault();
            }
        });
    }

    // 🧑‍⚕️ Doctor Form Validation
    const doctorForm = document.querySelector("form[action='/doctors/save']");
    if (doctorForm) {
        doctorForm.addEventListener("submit", function (e) {

            const name = document.querySelector("input[name='name']").value.trim();
            const exp = document.querySelector("input[name='experience']").value;

            if (name === "") {
                alert("Doctor name is required");
                e.preventDefault();
            }

            if (exp < 0) {
                alert("Experience cannot be negative");
                e.preventDefault();
            }
        });
    }

    // 📅 Appointment Validation
    const appointmentForm = document.querySelector("form[action='/appointments/save']");
    if (appointmentForm) {
        appointmentForm.addEventListener("submit", function (e) {

            const date = document.querySelector("input[name='appointmentDate']").value;

            if (!date) {
                alert("Please select a date");
                e.preventDefault();
            }

            const selectedDate = new Date(date);
            const today = new Date();

            if (selectedDate < today) {
                alert("Appointment date cannot be in the past");
                e.preventDefault();
            }
        });
    }

    // 💰 Billing Confirmation
    const payButtons = document.querySelectorAll("a[href*='/billing/pay']");
    payButtons.forEach(btn => {
        btn.addEventListener("click", function (e) {
            const confirmPay = confirm("Are you sure you want to pay?");
            if (!confirmPay) {
                e.preventDefault();
            }
        });
    });

    // 🌟 Smooth Fade-in Effect
    document.body.style.opacity = 0;
    setTimeout(() => {
        document.body.style.opacity = 1;
    }, 200);

});