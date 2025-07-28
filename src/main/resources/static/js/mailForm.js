document.addEventListener('DOMContentLoaded', function() {
    // Получение элементов DOM
    const form = document.getElementById('mailForm');
    const sendNowRadio = document.getElementById('sendNow');
    const sendScheduledRadio = document.getElementById('sendScheduled');
    const scheduledTimeGroup = document.getElementById('scheduledTimeGroup');
    const scheduledTimeInput = document.getElementById('scheduledTime');
    const previewButton = document.getElementById('previewButton');
    const previewModal = document.getElementById('previewModal');
    const closeModal = document.querySelector('.close');
    const resultDiv = document.getElementById('result');
    const loadAllUsersBtn = document.getElementById('loadAllUsers');
    const loadUsersWithCoursesBtn = document.getElementById('loadUsersWithCourses');
    const sendButton = document.getElementById('sendButton');

    // Инициализация
    init();

    function init() {
        // Установка минимальной даты для планировщика
        const now = new Date();
        now.setMinutes(now.getMinutes() + 5); // Минимум через 5 минут
        scheduledTimeInput.min = now.toISOString().slice(0, 16);

        // Привязка событий
        bindEvents();
    }

    function bindEvents() {
        // Переключение типа отправки
        sendScheduledRadio.addEventListener('change', handleScheduledChange);
        sendNowRadio.addEventListener('change', handleNowChange);