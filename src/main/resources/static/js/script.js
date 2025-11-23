document.addEventListener('DOMContentLoaded', function() {

    const header = document.querySelector('.header');
    if (header) {
        window.addEventListener('scroll', () => {
            if (window.scrollY > 20) {
                header.classList.add('scrolled');
            } else {
                header.classList.remove('scrolled');
            }
        });
    }

    const observerOptions = {
        root: null,
        rootMargin: '0px',
        threshold: 0.1
    };

    const observerCallback = (entries, observer) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('in-view');
                observer.unobserve(entry.target);
            }
        });
    };

    const observer = new IntersectionObserver(observerCallback, observerOptions);

    const elementsToAnimate = document.querySelectorAll('.animate-on-scroll');
    elementsToAnimate.forEach(el => observer.observe(el));

    const dateInputs = document.querySelectorAll('input[type="date"]');
    const today = new Date().toISOString().split('T')[0];
    dateInputs.forEach(input => {
        input.setAttribute('min', today);
    });

    const dataEntrada = document.getElementById('dataEntrada');
    const dataSaida = document.getElementById('dataSaida');

    if (dataEntrada && dataSaida) {
        dataEntrada.addEventListener('change', () => {
            if (dataEntrada.value) {
                let minSaida = new Date(dataEntrada.value);
                minSaida.setDate(minSaida.getDate() + 2);
                dataSaida.setAttribute('min', minSaida.toISOString().split('T')[0]);
                if (dataSaida.value && dataSaida.value <= dataEntrada.value) {
                    dataSaida.value = '';
                }
            }
        });
    }
});

document.addEventListener('DOMContentLoaded', function() {

    // Efeito de sombra no header ao rolar a página
    const header = document.querySelector('.header');
    if (header) {
        window.addEventListener('scroll', () => {
            if (window.scrollY > 20) {
                header.classList.add('scrolled');
            } else {
                header.classList.remove('scrolled');
            }
        });
    }

    // Animação de elementos ao aparecerem na tela
    const animatedElements = document.querySelectorAll('.animate-on-scroll');
    if (animatedElements.length > 0) {
        const observer = new IntersectionObserver((entries) => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    entry.target.classList.add('in-view');
                    observer.unobserve(entry.target);
                }
            });
        }, {
            threshold: 0.1
        });

        animatedElements.forEach(element => {
            observer.observe(element);
        });
    }
});

