// Shared interactive helpers for Meshtastic Turkish Articles
document.addEventListener("DOMContentLoaded", () => {
  // 1. BOM Checklist with localStorage persistence
  const pageKey = "mesh_bom_" + location.pathname.split("/").pop();
  let saved = {};
  try { saved = JSON.parse(localStorage.getItem(pageKey) || "{}"); } catch {}

  const bomItems = document.querySelectorAll(".bom-item input[type='checkbox']");
  const bomBar = document.getElementById("bomBar");
  const bomPct = document.getElementById("bomPct");

  function updateBom() {
    if (!bomItems.length) return;
    let done = 0;
    bomItems.forEach((cb, i) => {
      const li = cb.closest(".bom-item");
      if (cb.checked) { done++; li.classList.add("done"); }
      else { li.classList.remove("done"); }
      saved[i] = cb.checked;
    });
    try { localStorage.setItem(pageKey, JSON.stringify(saved)); } catch {}
    const pct = Math.round((done / bomItems.length) * 100);
    if (bomBar) bomBar.style.width = pct + "%";
    if (bomPct) bomPct.textContent = `${done}/${bomItems.length} hazır (${pct}%)`;
  }

  bomItems.forEach((cb, i) => {
    if (saved[i]) cb.checked = true;
    cb.addEventListener("change", updateBom);
  });
  updateBom();

  // 2. Copy buttons for code blocks
  document.querySelectorAll(".copy-btn").forEach(btn => {
    btn.addEventListener("click", () => {
      const pre = btn.parentElement.querySelector("pre");
      if (!pre) return;
      navigator.clipboard.writeText(pre.innerText).then(() => {
        const old = btn.textContent;
        btn.textContent = "✓ Kopyalandı";
        setTimeout(() => btn.textContent = old, 1400);
      });
    });
  });

  // 3. Lightbox for schematic image
  const imgWrap = document.querySelector(".schema-img-wrap");
  const lb = document.getElementById("lightbox");
  const lbImg = document.getElementById("lbImg");
  let scale = 1;

  if (imgWrap && lb && lbImg) {
    const srcImg = imgWrap.querySelector("img");
    imgWrap.addEventListener("click", () => {
      lbImg.src = srcImg.src;
      scale = 1;
      lbImg.style.transform = "scale(1)";
      lb.classList.add("open");
    });
    const setZoom = (s) => {
      scale = Math.max(0.5, Math.min(3, s));
      lbImg.style.transform = `scale(${scale})`;
    };
    document.getElementById("lbZoomIn")?.addEventListener("click", () => setZoom(scale + 0.25));
    document.getElementById("lbZoomOut")?.addEventListener("click", () => setZoom(scale - 0.25));
    document.getElementById("lbZoomReset")?.addEventListener("click", () => setZoom(1));
    document.getElementById("lbClose")?.addEventListener("click", () => lb.classList.remove("open"));
    lb.addEventListener("click", (e) => { if (e.target === lb) lb.classList.remove("open"); });
    document.addEventListener("keydown", (e) => { if (e.key === "Escape") lb.classList.remove("open"); });
  }

  // 4. Active TOC highlighting on scroll
  const tocLinks = document.querySelectorAll(".toc a");
  const sections = [...tocLinks].map(a => document.querySelector(a.getAttribute("href"))).filter(Boolean);
  if (sections.length) {
    const onScroll = () => {
      let current = sections[0].id;
      for (const sec of sections) {
        if (sec.getBoundingClientRect().top <= 130) current = sec.id;
      }
      tocLinks.forEach(a => a.classList.toggle("active", a.getAttribute("href") === "#" + current));
    };
    window.addEventListener("scroll", onScroll, { passive: true });
    onScroll();
  }
});
