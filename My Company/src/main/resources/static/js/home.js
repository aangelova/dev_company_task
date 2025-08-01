const scrollArrow = document.getElementById('scroll-arrow');
const welcomeSection = document.querySelector('.welcome-section');
const aboutSection = document.getElementById('about-section');
const exportSection = document.getElementById('export-section');

let currentSection = 'welcome';

scrollArrow.addEventListener('click', () => {
    if (currentSection === 'welcome') {
        aboutSection.scrollIntoView({ behavior: 'smooth' });
        currentSection = 'about';
    } else if (currentSection === 'about') {
        exportSection.scrollIntoView({ behavior: 'smooth' });
        currentSection = 'export';
    } else {
        window.scrollTo({ top: 0, behavior: 'smooth' });
        currentSection = 'welcome';
    }
});

window.addEventListener('scroll', () => {
    const aboutTop = aboutSection.getBoundingClientRect().top;
    const exportTop = exportSection.getBoundingClientRect().top;
    const windowHeight = window.innerHeight;

    if (exportTop <= windowHeight / 2) {
        currentSection = 'export';
        scrollArrow.classList.remove('down');
        scrollArrow.classList.add('up');
    } else if (aboutTop <= windowHeight / 2) {
        currentSection = 'about';
        scrollArrow.classList.remove('up');
        scrollArrow.classList.add('down');
    } else {
        currentSection = 'welcome';
        scrollArrow.classList.remove('up');
        scrollArrow.classList.add('down');
    }
});
