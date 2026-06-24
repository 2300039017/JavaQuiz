let questions = [];
let interval;
let timeLeft = 1800;

// ---------------- SIGNUP ----------------
function signup() {
    fetch("/auth/signup", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            username: document.getElementById("username").value,
            email: document.getElementById("email").value,
            password: document.getElementById("password").value
        })
    })
    .then(res => {
        if (res.ok) {
            alert("Signup Successful!");
            window.location = "login.html";
        } else {
            alert("Email already registered");
        }
    })
    .catch(() => alert("Signup Failed"));
}

// ---------------- LOGIN ----------------
function login() {
    fetch("/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            email: document.getElementById("email").value,
            password: document.getElementById("password").value
        })
    })
    .then(res => {
        if (!res.ok) throw new Error();
        return res.json();
    })
    .then(user => {
        localStorage.setItem("user", JSON.stringify(user));
        window.location = "quiz.html";
    })
    .catch(() => alert("Invalid credentials"));
}

// ---------------- INIT QUIZ PAGE ----------------
if (window.location.pathname.includes("quiz.html")) {

    const user = JSON.parse(localStorage.getItem("user"));

    if (!user) {
        alert("Please login first");
        window.location = "login.html";
    } else {
        document.getElementById("welcomeUser").innerText =
            "Welcome, " + user.username;

        fetch("/questions")
            .then(res => res.json())
            .then(data => {
                questions = data.sort(() => Math.random() - 0.5);
                renderQuiz();
                startTimer();
            })
            .catch(() => alert("Failed to load questions"));
    }
}

// ---------------- RENDER QUIZ ----------------
function renderQuiz() {
    const box = document.getElementById("quizBox");
    box.innerHTML = "";

    questions.forEach((q, i) => {

        // ✅ STEP 1: collect options
        let options = [
            q.optionA,
            q.optionB,
            q.optionC,
            q.optionD
        ];

        // 🔀 STEP 2: shuffle options (jumble)
        options = options.sort(() => Math.random() - 0.5);

        // ✅ STEP 3: build UI
        box.innerHTML += `
        <div class="card">
            <h3>Question ${i + 1}</h3>
            <p><b>${q.question}</b></p>

            ${options.map(opt => `
                <label class="option">
                    <input type="radio" name="q${i}" value="${opt}">
                    ${opt}
                </label>
            `).join("")}

        </div>`;
    });
}
// ---------------- TIMER ----------------
function startTimer() {
    const timer = document.getElementById("timer");

    interval = setInterval(() => {

        let m = Math.floor(timeLeft / 60);
        let s = timeLeft % 60;

        timer.innerText = `Time Left: ${m}:${s < 10 ? "0" : ""}${s}`;

        timeLeft--;

        if (timeLeft < 0) {
            clearInterval(interval);
            submitQuiz();
        }

    }, 1000);
}


function checkAnswer(selectedLabel, correctAnswer, index) {

    let options = document.querySelectorAll(`input[name="q${index}"]`);

    options.forEach(input => {
        let label = input.parentElement;

        label.classList.remove("correct", "wrong");

        if (label.innerText.trim() === correctAnswer) {
            label.classList.add("correct");
        }

        if (label === selectedLabel && label.innerText.trim() !== correctAnswer) {
            label.classList.add("wrong");
        }
    });
}
// ---------------- SUBMIT QUIZ ----------------
function submitQuiz() {

    let score = 0;

    // Check unanswered questions
    for (let i = 0; i < questions.length; i++) {
        let selected = document.querySelector(`input[name="q${i}"]:checked`);

        if (!selected) {
            alert(`⚠️ Please attempt all questions before submitting!\nMissing Question: ${i + 1}`);
            return;
        }
    }

    let resultHTML = `<h2 class="score-title">Quiz Results</h2>`;

    questions.forEach((q, i) => {

        let selected = document.querySelector(`input[name="q${i}"]:checked`);
        let userAns = selected.value;

        let isCorrect =
            userAns.trim().toLowerCase() ===
            q.correctAnswer.trim().toLowerCase();

        if (isCorrect) score++;

        resultHTML += `
        <div class="card">

            <h3>Q${i + 1}</h3>

            <p><b>${q.question}</b></p>

            <p style="
                color:${isCorrect ? '#22c55e' : '#ef4444'};
                font-weight:bold;
                font-size:20px;
                margin-top:10px;
            ">
                ${isCorrect ? "✔ Correct" : "✖ Wrong"}
            </p>

            <p style="
                color:${isCorrect ? '#22c55e' : '#ef4444'};
                font-weight:bold;
            ">
                ${isCorrect ? "✔" : "✖"} Your Answer:
                ${userAns}
            </p>

            <p style="
                color:#22c55e;
                font-weight:bold;
            ">
                ✔ Correct Answer:
                ${q.correctAnswer}
            </p>

            <p>
                <b>Explanation:</b>
                ${q.correctExplanation}
            </p>

        </div>`;
    });

    let percent = ((score / questions.length) * 100).toFixed(2);

    resultHTML += `
    <div class="score-card">
        <h2>Final Score</h2>

        <h1>${score}/${questions.length}</h1>

        <h2>${percent}%</h2>

        <button onclick="location.reload()">
            Restart Quiz
        </button>
    </div>`;

    document.getElementById("quizBox").innerHTML = resultHTML;
}
// ---------------- LOGOUT ----------------
function logout() {
    localStorage.removeItem("user");
    window.location = "login.html";
}