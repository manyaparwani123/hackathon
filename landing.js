
/* =====================================
   APNAKHAYAAL JAVASCRIPT
===================================== */


/* =====================================
   1. MOBILE NAVIGATION
===================================== */

const menuBtn = document.getElementById("menuBtn");

const navLinks = document.getElementById("navLinks");


menuBtn.addEventListener("click", function () {

    navLinks.classList.toggle("open");

    const icon = menuBtn.querySelector("i");

    if (navLinks.classList.contains("open")) {

        icon.classList.replace("fa-bars", "fa-xmark");

    } else {

        icon.classList.replace("fa-xmark", "fa-bars");

    }

});


// Close menu after clicking a link

document.querySelectorAll(".nav-links a").forEach(link => {

    link.addEventListener("click", function () {

        navLinks.classList.remove("open");

        const icon = menuBtn.querySelector("i");

        icon.classList.replace("fa-xmark", "fa-bars");

    });

});



/* =====================================
   2. HERO ENTRANCE ANIMATION
===================================== */

document.addEventListener("DOMContentLoaded", function () {

    const heroContent = document.querySelector(".hero-content");

    const heroVisual = document.querySelector(".hero-visual");


    heroContent.classList.add("hero-hidden");

    heroVisual.classList.add("hero-hidden");


    setTimeout(function () {

        heroContent.classList.remove("hero-hidden");

        heroVisual.classList.remove("hero-hidden");

    }, 200);


});



/* =====================================
   3. SCROLL REVEAL ANIMATION
===================================== */

const revealElements = document.querySelectorAll(

    ".trust-item, .feature-card, .step-card, .about-image, .about-content, .cta-content"

);


revealElements.forEach(element => {

    element.classList.add("reveal");

});


const observer = new IntersectionObserver(

    function (entries) {

        entries.forEach(entry => {

            if (entry.isIntersecting) {

                entry.target.classList.add("show");

                observer.unobserve(entry.target);

            }

        });

    },

    {

        threshold: 0.15

    }

);


revealElements.forEach(element => {

    observer.observe(element);

});



/* =====================================
   4. FLOATING CARDS ANIMATION
===================================== */

const floatingCards = document.querySelectorAll(".floating-card");


floatingCards.forEach((card, index) => {

    let direction = index % 2 === 0 ? 1 : -1;

    let position = 0;


    function floatAnimation() {

        position += 0.15 * direction;

        if (position > 7 || position < -7) {

            direction *= -1;

        }

        card.style.transform = `translateY(${position}px)`;

        requestAnimationFrame(floatAnimation);

    }


    floatAnimation();

});



/* =====================================
   5. HERO IMAGE PARALLAX
===================================== */

const heroVisual = document.querySelector(".hero-visual");


heroVisual.addEventListener("mousemove", function (event) {

    if (window.innerWidth < 760) return;

    const rect = heroVisual.getBoundingClientRect();

    const x = (event.clientX - rect.left) / rect.width - 0.5;

    const y = (event.clientY - rect.top) / rect.height - 0.5;


    const heroImage = document.querySelector(".hero-image");

    heroImage.style.transform =

        `translate(${x * 10}px, ${y * 10}px)`;

});


heroVisual.addEventListener("mouseleave", function () {

    document.querySelector(".hero-image").style.transform = "translate(0, 0)";

});



/* =====================================
   6. ACTIVE NAVIGATION
===================================== */

const sections = document.querySelectorAll("section[id]");


window.addEventListener("scroll", function () {

    let currentSection = "";


    sections.forEach(section => {

        const sectionTop = section.offsetTop - 120;

        if (window.scrollY >= sectionTop) {

            currentSection = section.getAttribute("id");

        }

    });


    document.querySelectorAll(".nav-links a").forEach(link => {

        link.classList.remove("active-link");

        if (link.getAttribute("href") === "#" + currentSection) {

            link.classList.add("active-link");

        }

    });

});



/* =====================================
   7. REDUCE ANIMATION FOR ACCESSIBILITY
===================================== */

const reducedMotion = window.matchMedia(

    "(prefers-reduced-motion: reduce)"

);


if (reducedMotion.matches) {

    floatingCards.forEach(card => {

        card.style.transform = "none";

    });

}

console.log("ApnaKhayaal website loaded successfully!");
