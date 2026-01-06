const API_BASE = "http://localhost:8080";

async function uploadResume() {
    const fileInput = document.getElementById("resumeFile");
    const file = fileInput.files[0];

    if (!file) {
        alert("Please select a file");
        return;
    }

    const formData = new FormData();
    formData.append("file", file);

    const response = await fetch(`${API_BASE}/api/resumes/upload`, {
        method: "POST",
        body: formData
    });

    const data = await response.json();
    alert("Resume uploaded: " + data.filename);

    loadResumes();
}

async function loadResumes() {
    const response = await fetch(`${API_BASE}/api/resumes`);
    const resumes = await response.json();

    const select = document.getElementById("resumeSelect");
    select.innerHTML = "";

    resumes.forEach(r => {
        const option = document.createElement("option");
        option.value = r.id;
        option.text = `${r.id} - ${r.filename}`;
        select.add(option);
    });
}
async function addJD() {
    const title = document.getElementById("jdTitle").value;
    const content = document.getElementById("jdContent").value;

    if (!title || !content) {
        alert("Please provide both JD title and content");
        return;
    }

    const response = await fetch(
        `${API_BASE}/api/jds?title=${encodeURIComponent(title)}`,
        {
            method: "POST",
            headers: {
                "Content-Type": "text/plain"
            },
            body: content
        }
    );

    const data = await response.json();
    alert("JD saved: " + data.title);

    document.getElementById("jdTitle").value = "";
    document.getElementById("jdContent").value = "";

    loadJDs();
}

async function loadJDs() {
    const response = await fetch(`${API_BASE}/api/jds`);
    const jds = await response.json();

    const select = document.getElementById("jdSelect");
    select.innerHTML = "";

    jds.forEach(jd => {
        const option = document.createElement("option");
        option.value = jd.id;
        option.text = `${jd.id} - ${jd.title}`;
        select.add(option);
    });
}

async function runMatch() {

    const resumeId = document.getElementById("resumeSelect").value;
    const jdId = document.getElementById("jdSelect").value;

    if (!resumeId || !jdId) {
        alert("Please select Resume and Job Description");
        return;
    }

    const response = await fetch(
        `/api/match?resumeId=${resumeId}&jdId=${jdId}`,
        { method: "POST" }
    );

    const data = await response.json();

    renderResult(data);
}

function renderResult(data) {

    document.getElementById("matchResult").classList.remove("hidden");

    // Score
    const score = data.semanticScore;
    const bubble = document.getElementById("scoreBubble");
    bubble.innerText = score + "%";

    bubble.className = "score-bubble";
    if (score < 40) bubble.classList.add("score-low");
    else if (score < 70) bubble.classList.add("score-mid");
    else bubble.classList.add("score-high");

    // Explanation
    document.getElementById("aiExplanation").innerText =
        data.explanation || "No explanation available";

    // Missing skills
    const skillsDiv = document.getElementById("missingSkills");
    skillsDiv.innerHTML = "";

    if (data.missingSkills.length === 0) {
        skillsDiv.innerHTML = "<span>No major skills missing 🎉</span>";
    } else {
        data.missingSkills.forEach(skill => {
            const span = document.createElement("span");
            span.className = "skill-chip";
            span.innerText = skill;
            skillsDiv.appendChild(span);
        });
    }
}


window.onload = () => {
    loadResumes();
    loadJDs();
};
