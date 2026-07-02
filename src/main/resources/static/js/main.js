document.addEventListener("DOMContentLoaded", function() {
    const courseError = document.getElementById("courseErrorBack");
    if (courseError) {
        setTimeout(() => {
            courseError.classList.add('hide');
            console.log('hide error message');
            setTimeout(() => {
                console.log('delete message');
                courseError.remove();
            }, 300);
        }, 5000);
    }
});

let currentSlide = 0;
const totalSlides = 8; // Количество слайдов
let autoPlayInterval;
let isAutoPlayPaused = false;

// Функция для перемещения слайдов
function moveSlide(direction) {
    currentSlide += direction;

    // Зацикливание слайдов
    if (currentSlide >= totalSlides) {
        currentSlide = 0;
    } else if (currentSlide < 0) {
        currentSlide = totalSlides - 1;
    }

    updateSlidePosition();
    updateIndicators();
}

// Обновление позиции слайда
function updateSlidePosition() {
    const slide = document.querySelector('.carousel-slide');
    slide.style.transform = `translateX(-${currentSlide * 100}%)`;
}

// Обновление индикаторов
function updateIndicators() {
    const indicators = document.querySelectorAll('.carousel-indicator');
    indicators.forEach((indicator, index) => {
        indicator.classList.toggle('active', index === currentSlide);
    });
}

// Автоматическое перелистывание
function startAutoPlay() {
    autoPlayInterval = setInterval(() => {
        if (!isAutoPlayPaused) {
            moveSlide(1);
        }
    }, 4000); // Переключение каждые 4 секунды
}

// Инициализация при загрузке страницы - только часть с индикаторами
document.addEventListener('DOMContentLoaded', function() {
    // Добавляем индикаторы
    const carouselContainer = document.querySelector('.carousel-container');
    const indicatorsContainer = document.createElement('div');
    indicatorsContainer.className = 'carousel-indicators';

    for (let i = 0; i < totalSlides; i++) {
        const indicator = document.createElement('button');
        indicator.className = 'carousel-indicator';
        if (i === 0) indicator.classList.add('active');
        indicator.addEventListener('click', () => {
            currentSlide = i;
            updateSlidePosition();
            updateIndicators();
        });
        indicatorsContainer.appendChild(indicator);
    }

    carouselContainer.appendChild(indicatorsContainer);

    // Остальной код остается без изменений...
    // Запускаем автоматическое перелистывание
    startAutoPlay();

    // Пауза при наведении
    carouselContainer.addEventListener('mouseenter', () => {
        isAutoPlayPaused = true;
    });

    carouselContainer.addEventListener('mouseleave', () => {
        isAutoPlayPaused = false;
    });

    // Пауза при фокусе на элементах управления
    const controls = carouselContainer.querySelectorAll('button');
    controls.forEach(control => {
        control.addEventListener('focus', () => {
            isAutoPlayPaused = true;
        });

        control.addEventListener('blur', () => {
            isAutoPlayPaused = false;
        });
    });
});