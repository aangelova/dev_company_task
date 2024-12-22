const scrollArrow = document.getElementById('scroll-arrow');
const exportSection = document.getElementById('export-section');

let isAtBottom = false;

scrollArrow.addEventListener('click', () => {
    if (!isAtBottom) {
        exportSection.scrollIntoView({ behavior: 'smooth' });
        isAtBottom = true;
        scrollArrow.classList.remove('down');
        scrollArrow.classList.add('up');
    } else {
        window.scrollTo({ top: 0, behavior: 'smooth' });
        isAtBottom = false;
        scrollArrow.classList.remove('up');
        scrollArrow.classList.add('down');
    }
});

window.addEventListener('scroll', () => {
    const exportSectionTop = exportSection.getBoundingClientRect().top;
    const windowHeight = window.innerHeight;

    if (exportSectionTop <= windowHeight / 2) {
        scrollArrow.classList.remove('down');
        scrollArrow.classList.add('up');
        isAtBottom = true;
    } else {
        scrollArrow.classList.remove('up');
        scrollArrow.classList.add('down');
        isAtBottom = false;
    }
});
