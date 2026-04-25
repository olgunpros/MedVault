// Tum frontend akislarini tek merkezden yonetir.
const state = {
    patients: [],
    doctors: [],
    reports: [],
    prescriptions: []
};

// Sayfa acildiginda gerekli veriler yuklenir ve event'ler baglanir.
document.addEventListener("DOMContentLoaded", async () => {
    bindFormEvents();
    bindRefreshButtons();
    await refreshAll();
});

// Form ve buton event'lerini merkezi olarak kaydeder.
function bindFormEvents() {
    document.getElementById("patientForm").addEventListener("submit", handlePatientSubmit);
    document.getElementById("doctorForm").addEventListener("submit", handleDoctorSubmit);
    document.getElementById("reportForm").addEventListener("submit", handleReportSubmit);
    document.getElementById("prescriptionForm").addEventListener("submit", handlePrescriptionSubmit);
    document.getElementById("verifyReportForm").addEventListener("submit", handleReportVerification);
    document.getElementById("verifyPrescriptionForm").addEventListener("submit", handlePrescriptionVerification);
    document.getElementById("clearLog").addEventListener("click", () => {
        document.getElementById("activityLog").textContent = "";
    });
}

// Liste yenileme dugmeleri yeniden sorgu atar.
function bindRefreshButtons() {
    document.getElementById("refreshPatients").addEventListener("click", loadPatients);
    document.getElementById("refreshDoctors").addEventListener("click", loadDoctors);
    document.getElementById("refreshReports").addEventListener("click", loadReports);
    document.getElementById("refreshPrescriptions").addEventListener("click", loadPrescriptions);
}

// Tum ekran verilerini birlikte yukler.
async function refreshAll() {
    await Promise.all([
        loadOverview(),
        loadPatients(),
        loadDoctors(),
        loadReports(),
        loadPrescriptions()
    ]);
    fillUserSelects();
}

// Dashboard metriklerini ceker.
async function loadOverview() {
    const data = await apiFetch("/api/v1/dashboard/overview");
    document.getElementById("patientCount").textContent = data.patientCount;
    document.getElementById("doctorCount").textContent = data.doctorCount;
    document.getElementById("reportCount").textContent = data.reportCount;
    document.getElementById("prescriptionCount").textContent = data.prescriptionCount;
}

// Hasta listesini ceker ve ekrana basar.
async function loadPatients() {
    state.patients = await apiFetch("/api/v1/users/patients");
    renderSimpleList("patientList", state.patients, item =>
        `<strong>${escapeHtml(item.fullName)}</strong><div class="meta">${escapeHtml(item.email)}\nPoliçe: ${escapeHtml(item.secondaryValue)}</div>`
    );
}

// Doktor listesini ceker ve ekrana basar.
async function loadDoctors() {
    state.doctors = await apiFetch("/api/v1/users/doctors");
    renderSimpleList("doctorList", state.doctors, item =>
        `<strong>${escapeHtml(item.fullName)}</strong><div class="meta">${escapeHtml(item.email)}\nSicil: ${escapeHtml(item.secondaryValue)}</div>`
    );
}

// Rapor listesini ceker ve ekrana basar.
async function loadReports() {
    state.reports = await apiFetch("/api/v1/reports");
    renderSimpleList("reportList", state.reports, item =>
        `<strong>#${item.id} - ${escapeHtml(item.title)}</strong><div class="meta">${escapeHtml(item.type)} | ${escapeHtml(item.doctorName)} -> ${escapeHtml(item.patientName)}\n${escapeHtml(item.content)}\nSHA-256: ${escapeHtml(item.sha256DigestHex)}</div>`
    );
}

// Recete listesini ceker ve ekrana basar.
async function loadPrescriptions() {
    state.prescriptions = await apiFetch("/api/v1/prescriptions");
    renderSimpleList("prescriptionList", state.prescriptions, item =>
        `<strong>#${item.id} - ${escapeHtml(item.title)}</strong><div class="meta">${escapeHtml(item.doctorName)} -> ${escapeHtml(item.patientName)}\n${escapeHtml(item.medicationDetails)}\nSHA-256: ${escapeHtml(item.sha256DigestHex)}</div>`
    );
}

// Kayitli kullanicilari secim kutularina doldurur.
function fillUserSelects() {
    fillSelect("reportPatientSelect", state.patients);
    fillSelect("prescriptionPatientSelect", state.patients);
    fillSelect("reportDoctorSelect", state.doctors);
    fillSelect("prescriptionDoctorSelect", state.doctors);
}

// Genel secim kutusu doldurma yardimcisi.
function fillSelect(selectId, items) {
    const select = document.getElementById(selectId);
    const currentValue = select.value;
    const options = ['<option value="">Seciniz</option>']
        .concat(items.map(item => `<option value="${item.id}">${escapeHtml(item.fullName)} (#${item.id})</option>`));
    select.innerHTML = options.join("");
    if (items.some(item => String(item.id) === currentValue)) {
        select.value = currentValue;
    }
}

// Hasta kaydi backend'e gonderilir.
async function handlePatientSubmit(event) {
    event.preventDefault();
    const payload = formToJson(event.currentTarget);
    await apiFetch("/api/v1/registrations/patients", "POST", payload);
    logActivity("Hasta kaydi tamamlandi.");
    event.currentTarget.reset();
    await refreshAll();
}

// Doktor kaydi backend'e gonderilir.
async function handleDoctorSubmit(event) {
    event.preventDefault();
    const payload = formToJson(event.currentTarget);
    await apiFetch("/api/v1/registrations/doctors", "POST", payload);
    logActivity("Doktor kaydi tamamlandi.");
    event.currentTarget.reset();
    await refreshAll();
}

// Rapor verisi sifreleme ve imzalama akisi icin backend'e gonderilir.
async function handleReportSubmit(event) {
    event.preventDefault();
    const payload = numericIdFields(formToJson(event.currentTarget), ["patientId", "doctorId"]);
    const response = await apiFetch("/api/v1/reports", "POST", payload);
    logActivity(`Rapor kaydedildi. ID=${response.id}, SHA-256=${response.sha256DigestHex}`);
    event.currentTarget.reset();
    await refreshAll();
}

// Recete verisi backend'e gonderilir.
async function handlePrescriptionSubmit(event) {
    event.preventDefault();
    const payload = numericIdFields(formToJson(event.currentTarget), ["patientId", "doctorId"]);
    const response = await apiFetch("/api/v1/prescriptions", "POST", payload);
    logActivity(`Recete kaydedildi. ID=${response.id}, SHA-256=${response.sha256DigestHex}`);
    event.currentTarget.reset();
    await refreshAll();
}

// Rapor imza dogrulama sonucu log ekranina yazilir.
async function handleReportVerification(event) {
    event.preventDefault();
    const reportId = new FormData(event.currentTarget).get("reportId");
    const result = await apiFetch(`/api/v1/reports/${reportId}/verify-signature`);
    logActivity(`Rapor #${reportId} imza sonucu: ${result ? "GECERLI" : "GECERSIZ"}`);
}

// Recete imza dogrulama sonucu log ekranina yazilir.
async function handlePrescriptionVerification(event) {
    event.preventDefault();
    const prescriptionId = new FormData(event.currentTarget).get("prescriptionId");
    const result = await apiFetch(`/api/v1/prescriptions/${prescriptionId}/verify-signature`);
    logActivity(`Recete #${prescriptionId} imza sonucu: ${result ? "GECERLI" : "GECERSIZ"}`);
}

// Fetch cagrilarini ortak hata isleme ile yapar.
async function apiFetch(url, method = "GET", payload) {
    const response = await fetch(url, {
        method,
        headers: {
            "Content-Type": "application/json"
        },
        body: payload ? JSON.stringify(payload) : undefined
    });

    if (!response.ok) {
        const errorBody = await safeJson(response);
        const details = errorBody?.details?.length ? ` (${errorBody.details.join(", ")})` : "";
        const message = errorBody?.message || "Bilinmeyen hata";
        logActivity(`Hata: ${message}${details}`);
        throw new Error(message);
    }

    return response.headers.get("content-type")?.includes("application/json")
        ? response.json()
        : response.text();
}

// Form verisini duz JSON nesnesine cevirir.
function formToJson(form) {
    const formData = new FormData(form);
    return Object.fromEntries(formData.entries());
}

// Numeric ID alanlarini sayiya donusturur.
function numericIdFields(payload, fieldNames) {
    fieldNames.forEach(fieldName => {
        payload[fieldName] = Number(payload[fieldName]);
    });
    return payload;
}

// Liste bilesenlerini ortak bir yardimci ile render eder.
function renderSimpleList(containerId, items, templateFn) {
    const container = document.getElementById(containerId);
    if (!items.length) {
        container.innerHTML = '<div class="list-item"><div class="meta">Kayit bulunamadi.</div></div>';
        return;
    }
    container.innerHTML = items.map(item => `<article class="list-item">${templateFn(item)}</article>`).join("");
}

// Islem gunlugune zaman damgali satir ekler.
function logActivity(message) {
    const log = document.getElementById("activityLog");
    const now = new Date().toLocaleTimeString("tr-TR");
    log.textContent = `[${now}] ${message}\n${log.textContent}`;
}

// Hata cevabi JSON degilse patlamayi engeller.
async function safeJson(response) {
    try {
        return await response.json();
    } catch (error) {
        return null;
    }
}

// Basit XSS korumasi icin HTML kacislamasi yapar.
function escapeHtml(value) {
    return String(value ?? "")
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#39;");
}
