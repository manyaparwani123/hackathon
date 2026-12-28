
document.addEventListener("DOMContentLoaded", function () {

    // =====================================
    // USER DETAILS FROM LOGIN
    // =====================================

    const fullName = sessionStorage.getItem("fullName");
    const role = sessionStorage.getItem("role");

    const profileName = document.getElementById("profileName");
    const profileRole = document.getElementById("profileRole");
    const welcomeHeading = document.getElementById("welcomeHeading");

    if (fullName) {
        profileName.textContent = fullName;

        welcomeHeading.textContent =
            "Welcome, " + fullName + "!";
    }

    if (role) {
        const formattedRole =
            role.charAt(0).toUpperCase() +
            role.slice(1).toLowerCase();

        profileRole.textContent = formattedRole;
    }


    // =====================================
    // CURRENT DATE AND GREETING
    // =====================================

    const dateElement = document.getElementById("current-date");

    const today = new Date();

    const hours = today.getHours();

    let greeting = "Good Morning";

    if (hours >= 12 && hours < 17) {
        greeting = "Good Afternoon";
    } else if (hours >= 17) {
        greeting = "Good Evening";
    }

    if (!fullName) {
        welcomeHeading.textContent =
            greeting + "! Welcome to ApnaKhayaal.";
    }

    const formattedDate = today.toLocaleDateString("en-IN", {
        weekday: "long",
        day: "numeric",
        month: "long",
        year: "numeric"
    });

    dateElement.textContent =
        formattedDate + " · Everything looks calm and on track today.";


    // =====================================
    // ASK APNAKHAYAAL
    // =====================================

    const askBtn = document.getElementById("askBtn");

    const question = document.getElementById("chatQuestion");

    const answer = document.getElementById("chatAnswer");

    function askQuestion() {

        const userQuestion = question.value.trim();

        if (userQuestion === "") {

            answer.textContent =
                "Please enter your health-related question.";

            return;
        }

        answer.textContent =
            "Your question has been received. The health assistant feature is not connected yet.";

        question.value = "";
    }

    askBtn.addEventListener("click", askQuestion);

    question.addEventListener("keydown", function (event) {

        if (event.key === "Enter") {
            askQuestion();
        }

    });


    // =====================================
    // NOTIFICATIONS
    // =====================================

    const notificationBtn =
        document.getElementById("notificationBtn");

    notificationBtn.addEventListener("click", function () {

        alert("You have a missed medicine reminder to review.");

    });


    // =====================================
    // REVIEW MEDICINE SCHEDULE
    // =====================================

    const reviewScheduleBtn =
        document.getElementById("reviewScheduleBtn");

    reviewScheduleBtn.addEventListener("click", function () {

        window.location.href = "medicines.html";

    });


    // =====================================
    // MARK MEDICINE AS TAKEN
    // =====================================

    const takenBtn = document.getElementById("takenBtn");

    takenBtn.addEventListener("click", function () {

        takenBtn.textContent = "Taken ✓";

        takenBtn.disabled = true;

        alert(
            "Medicine marked as taken in this demo."
        );

    });


    // =====================================
    // SNOOZE MEDICINE
    // =====================================

    const snoozeBtn = document.getElementById("snoozeBtn");

    snoozeBtn.addEventListener("click", function () {

        snoozeBtn.textContent = "Snoozed";

        snoozeBtn.disabled = true;

        alert(
            "Reminder snoozed in this demo. A real 15-minute reminder needs notification functionality."
        );

    });


    // =====================================
    // LOGOUT
    // =====================================

    const logoutLink = document.getElementById("logoutLink");

    logoutLink.addEventListener("click", function () {

        sessionStorage.clear();

    });

});
