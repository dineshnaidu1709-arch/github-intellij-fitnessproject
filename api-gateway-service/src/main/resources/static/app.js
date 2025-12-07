// ================== CONFIG ==================
// If you open index.html with Live Server at 5500, use full URL:
const API_BASE = "http://localhost:8089/api/v1";
// If you ever serve frontend from gateway itself, you could use: const API_BASE = "/api/v1";


// ================== UTILITIES ==================

function getUserId() {
    const val = document.getElementById("userIdInput").value;
    return parseInt(val, 10) || 1;
}

function setTodayDates() {
    const today = new Date().toISOString().substring(0, 10);
    const ids = ["activityDate", "summaryDate", "mealDate", "nutritionSummaryDate"];
    ids.forEach(id => {
        const el = document.getElementById(id);
        if (el && !el.value) {
            el.value = today;
        }
    });
}
setTodayDates();

function setMessage(id, text, isError) {
    const el = document.getElementById(id);
    el.textContent = text || "";
    el.className = "message";
    if (!text) return;
    el.classList.add(isError ? "error" : "success");
}


// ================== USER PROFILE (user-service) ==================

// POST /users/{userId}/profile
document.getElementById("profileForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const userId = getUserId();

    const payload = {
        displayName: document.getElementById("displayName").value,
        age: parseInt(document.getElementById("age").value, 10),
        heightCm: parseFloat(document.getElementById("heightCm").value),
        currentWeightKg: parseFloat(document.getElementById("currentWeightKg").value),
        targetWeightKg: parseFloat(document.getElementById("targetWeightKg").value),
        activityLevel: document.getElementById("activityLevel").value,
        preferredUnitSystem: "METRIC",
        timeZoneId: "UTC"
    };

    setMessage("profileMessage", "");

    try {
        const resp = await fetch(`${API_BASE}/users/${userId}/profile`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        if (!resp.ok) throw new Error(await resp.text());
        setMessage("profileMessage", "Profile saved", false);
    } catch (err) {
        setMessage("profileMessage", "Error: " + err.message, true);
    }
});

// GET /users/{userId}/profile
document.getElementById("loadProfileBtn").addEventListener("click", async () => {
    const userId = getUserId();
    setMessage("profileMessage", "");

    try {
        const resp = await fetch(`${API_BASE}/users/${userId}/profile`);
        if (!resp.ok) throw new Error("Failed to load profile");
        const data = await resp.json();
        document.getElementById("displayName").value = data.displayName ?? "";
        document.getElementById("age").value = data.age ?? "";
        document.getElementById("heightCm").value = data.heightCm ?? "";
        document.getElementById("currentWeightKg").value = data.currentWeightKg ?? "";
        document.getElementById("targetWeightKg").value = data.targetWeightKg ?? "";
        if (data.activityLevel) {
            document.getElementById("activityLevel").value = data.activityLevel;
        }
        setMessage("profileMessage", "Profile loaded", false);
    } catch (err) {
        setMessage("profileMessage", "Error: " + err.message, true);
    }
});


// ================== ACTIVITY (activity-service) ==================

// POST /activities
document.getElementById("activityForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const userId = getUserId();

    const payload = {
        userId: userId,
        activityDate: document.getElementById("activityDate").value,
        activityType: document.getElementById("activityType").value,
        durationMinutes: parseInt(document.getElementById("durationMinutes").value || "0", 10) || null,
        steps: parseInt(document.getElementById("steps").value || "0", 10) || null,
        calories: parseInt(document.getElementById("calories").value || "0", 10) || null,
        source: "MANUAL"
    };

    setMessage("activityMessage", "");

    try {
        const resp = await fetch(`${API_BASE}/activities`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        if (!resp.ok) throw new Error(await resp.text());
        setMessage("activityMessage", "Activity saved", false);
    } catch (err) {
        setMessage("activityMessage", "Error: " + err.message, true);
    }
});

// GET /activities/daily-summary?userId=&date=
document.getElementById("loadSummaryBtn").addEventListener("click", async () => {
    const userId = getUserId();
    const date = document.getElementById("summaryDate").value;

    if (!date) {
        alert("Please select a date for activity summary.");
        return;
    }

    try {
        const resp = await fetch(
            `${API_BASE}/activities/daily-summary?userId=${userId}&date=${date}`
        );
        if (!resp.ok) throw new Error("Failed to load activity summary");
        const data = await resp.json();

        document.getElementById("summaryDateText").textContent = data.activityDate ?? date;
        document.getElementById("summarySteps").textContent = data.totalSteps ?? 0;
        document.getElementById("summaryCalories").textContent = data.totalCalories ?? 0;
        document.getElementById("summaryDuration").textContent = data.totalDurationMinutes ?? 0;
    } catch (err) {
        alert("Error loading activity summary: " + err.message);
    }
});


// ================== PROGRESS (progress-service) ==================

// POST /progress/weight-entries
document.getElementById("weightForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const userId = getUserId();
    const weight = parseFloat(document.getElementById("weightKg").value);

    const payload = { userId: userId, weightKg: weight };

    setMessage("progressMessage", "");

    try {
        const resp = await fetch(`${API_BASE}/progress/weight-entries`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        if (!resp.ok) throw new Error(await resp.text());
        setMessage("progressMessage", "Weight entry added", false);
    } catch (err) {
        setMessage("progressMessage", "Error: " + err.message, true);
    }
});

// GET /progress/summary?userId=
document.getElementById("loadProgressBtn").addEventListener("click", async () => {
    const userId = getUserId();

    try {
        const resp = await fetch(`${API_BASE}/progress/summary?userId=${userId}`);
        if (!resp.ok) throw new Error("Failed to load progress summary");
        const data = await resp.json();
        document.getElementById("latestWeight").textContent = data.latestWeightKg ?? "-";
        document.getElementById("bmi").textContent = data.bmi ?? "-";
        document.getElementById("weightChange").textContent = data.weightChangeLast7Days ?? "-";
    } catch (err) {
        alert("Error loading progress summary: " + err.message);
    }
});


// ================== NUTRITION (nutrition-service) ==================

// POST /nutrition/meals  (backend expects entryDate)
document.getElementById("mealForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const userId = getUserId();
    const mealDate = document.getElementById("mealDate").value;

    if (!mealDate) {
        alert("Please select a Meal Date before saving.");
        return;
    }

    const payload = {
        userId: userId,
        entryDate: mealDate, // 👈 matches backend DTO field name
        mealType: document.getElementById("mealType").value,
        calories: parseInt(document.getElementById("mealCalories").value || "0", 10) || 0,
        proteinGrams: parseInt(document.getElementById("mealProtein").value || "0", 10) || 0,
        carbsGrams: parseInt(document.getElementById("mealCarbs").value || "0", 10) || 0,
        fatGrams: parseInt(document.getElementById("mealFat").value || "0", 10) || 0,
        notes: document.getElementById("mealNotes").value || null
    };

    setMessage("mealMessage", "");

    try {
        const resp = await fetch(`${API_BASE}/nutrition/meals`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        if (!resp.ok) throw new Error(await resp.text());
        setMessage("mealMessage", "Meal saved", false);

        // auto-fill summary date if empty
        const summaryDateInput = document.getElementById("nutritionSummaryDate");
        if (summaryDateInput && !summaryDateInput.value) {
            summaryDateInput.value = mealDate;
        }
    } catch (err) {
        setMessage("mealMessage", "Error: " + err.message, true);
    }
});

// GET /nutrition/daily-summary?userId=&date=
document.getElementById("loadNutritionSummaryBtn").addEventListener("click", async () => {
    const userId = getUserId();
    const date = document.getElementById("nutritionSummaryDate").value;

    if (!date) {
        alert("Please select a date for the nutrition summary.");
        return;
    }

    const url = `${API_BASE}/nutrition/daily-summary?userId=${userId}&date=${date}`;
    console.log("Calling nutrition summary:", url);

    try {
        const resp = await fetch(url);

        if (!resp.ok) {
            const text = await resp.text();
            console.error("Nutrition summary failed:", resp.status, text);
            throw new Error("Failed to load nutrition summary");
        }

        const data = await resp.json();
        console.log("Nutrition summary data:", data);

        const summary = Array.isArray(data) ? data[0] : data;

        document.getElementById("nutritionSummaryDateText").textContent =
            summary.entryDate ?? summary.mealDate ?? date;

        document.getElementById("totalCalories").textContent =
            summary.totalCalories ?? 0;
        document.getElementById("totalProtein").textContent =
            summary.totalProteinGrams ?? 0;
        document.getElementById("totalCarbs").textContent =
            summary.totalCarbsGrams ?? 0;
        document.getElementById("totalFat").textContent =
            summary.totalFatGrams ?? 0;
    } catch (err) {
        alert("Error loading nutrition summary: " + err.message);
    }
});


// ================== NOTIFICATIONS (notification-service) ==================

// POST /notifications/test-email
document.getElementById("testEmailForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const email = document.getElementById("recipientEmail").value;
    const subject = document.getElementById("emailSubject").value;
    const body = document.getElementById("emailBody").value;

    const payload = {
        toEmail: email,
        subject: subject,
        body: body
    };

    setMessage("emailMessage", "");

    try {
        const resp = await fetch(`${API_BASE}/notifications/test-email`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        if (!resp.ok) throw new Error(await resp.text());
        setMessage("emailMessage", "Test email sent (check your inbox)", false);
    } catch (err) {
        setMessage("emailMessage", "Error: " + err.message, true);
    }
});

// POST /notifications/weekly-progress?userId=
document.getElementById("sendWeeklyProgressBtn").addEventListener("click", async () => {
    const userId = getUserId();
    setMessage("weeklyEmailMessage", "");

    try {
        const resp = await fetch(
            `${API_BASE}/notifications/weekly-progress?userId=${userId}`,
            { method: "POST" }
        );
        if (!resp.ok) throw new Error(await resp.text());
        setMessage("weeklyEmailMessage", "Weekly progress email triggered", false);
    } catch (err) {
        setMessage("weeklyEmailMessage", "Error: " + err.message, true);
    }
});


// ================== ALL USERS (user-service) ==================

// GET /users   → list all users
document.getElementById("loadAllUsersBtn").addEventListener("click", async () => {
    try {
        const resp = await fetch(`${API_BASE}/users`);
        if (!resp.ok) throw new Error("Failed to load users: " + resp.status);

        const users = await resp.json();
        const tbody = document.getElementById("usersTableBody");
        tbody.innerHTML = ""; // clear old rows

        users.forEach(u => {
            const tr = document.createElement("tr");
            tr.innerHTML = `
                <td>${u.id ?? ""}</td>
                <td>${u.displayName ?? ""}</td>
                <td>${u.age ?? ""}</td>
                <td>${u.heightCm ?? ""}</td>
                <td>${u.currentWeightKg ?? ""}</td>
            `;
            tbody.appendChild(tr);
        });
    } catch (err) {
        alert("Error loading users: " + err.message);
    }
});
