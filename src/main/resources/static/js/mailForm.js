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

    // Элементы для бокового меню почты
    const mailMenuItems = document.querySelectorAll('.mail-menu-item');
    const tabContents = document.querySelectorAll('.tab-content');

    // Инициализация
    init();

    function init() {
        // Установка минимальной даты для планировщика
        const now = new Date();
        now.setMinutes(now.getMinutes() + 5);
        scheduledTimeInput.min = now.toISOString().slice(0, 16);

        // Привязка событий
        bindEvents();

        // Загрузка начальных данных
        loadInitialData();
    }

    function bindEvents() {
        // Боковое меню почты
        mailMenuItems.forEach(item => {
            item.addEventListener('click', handleMailMenuClick);
        });

        // Форма отправки
        sendScheduledRadio.addEventListener('change', handleScheduledChange);
        sendNowRadio.addEventListener('change', handleNowChange);
        previewButton.addEventListener('click', handlePreview);
        closeModal.addEventListener('click', closePreviewModal);
        loadAllUsersBtn.addEventListener('click', loadAllUsers);
        loadUsersWithCoursesBtn.addEventListener('click', loadUsersWithCourses);
        form.addEventListener('submit', handleFormSubmit);

        // Закрытие модального окна
        window.addEventListener('click', function(event) {
            if (event.target === previewModal) {
                closePreviewModal();
            }
        });
    }

    function loadInitialData() {
        // Загрузка данных для активной вкладки
        const activeTab = document.querySelector('.mail-menu-item.active').getAttribute('data-tab');
        loadTabData(activeTab);
    }

    // Обработчики бокового меню почты
    function handleMailMenuClick() {
        // Убираем активный класс у всех пунктов меню
        mailMenuItems.forEach(menuItem => menuItem.classList.remove('active'));

        // Добавляем активный класс к текущему пункту
        this.classList.add('active');

        // Скрываем все вкладки контента
        tabContents.forEach(content => content.classList.remove('active'));

        // Показываем соответствующую вкладку
        const tabId = this.getAttribute('data-tab');
        document.getElementById(tabId).classList.add('active');

        // Загружаем данные для вкладки
        loadTabData(tabId);
    }

    function loadTabData(tabId) {
        switch(tabId) {
            case 'sent':
                loadSentEmails();
                break;
            case 'scheduled':
                loadScheduledEmails();
                break;
            case 'drafts':
                loadDrafts();
                break;
        }
    }

    // Функционал формы отправки (ваш существующий код)
    function handleScheduledChange() {
        scheduledTimeGroup.style.display = 'block';
    }

    function handleNowChange() {
        scheduledTimeGroup.style.display = 'none';
    }

    function handlePreview() {
        const recipients = document.getElementById('recipients').value;
        const subject = document.getElementById('subject').value;
        const text = document.getElementById('text').value;

        document.getElementById('previewRecipients').textContent = recipients;
        document.getElementById('previewSubject').textContent = subject;
        document.getElementById('previewText').textContent = text;

        previewModal.style.display = 'block';
    }

    function closePreviewModal() {
        previewModal.style.display = 'none';
    }

    function loadAllUsers() {
        fetch('/admin/api/users/all')
            .then(response => response.json())
            .then(users => {
                const emails = users.map(user => user.email).join(', ');
                document.getElementById('recipients').value = emails;
            })
            .catch(error => {
                console.error('Error loading users:', error);
                showResult('Ошибка загрузки пользователей', 'error');
            });
    }

    function loadUsersWithCourses() {
        fetch('/admin/api/users/with-courses')
            .then(response => response.json())
            .then(users => {
                const emails = users.map(user => user.email).join(', ');
                document.getElementById('recipients').value = emails;
            })
            .catch(error => {
                console.error('Error loading users with courses:', error);
                showResult('Ошибка загрузки пользователей с курсами', 'error');
            });
    }

    function handleFormSubmit(event) {
        event.preventDefault();

        const formData = {
            recipients: document.getElementById('recipients').value,
            subject: document.getElementById('subject').value,
            text: document.getElementById('text').value,
            sendType: document.querySelector('input[name="sendType"]:checked').value,
            scheduledTime: document.getElementById('scheduledTime').value
        };

        sendEmail(formData);
    }

    function sendEmail(formData) {
        fetch('/admin/api/send-email', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(formData)
        })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    showResult('Письма успешно отправлены!', 'success');
                    form.reset();
                    // Обновляем список отправленных писем
                    loadSentEmails();
                } else {
                    showResult('Ошибка отправки: ' + data.message, 'error');
                }
            })
            .catch(error => {
                console.error('Error sending email:', error);
                showResult('Ошибка отправки письма', 'error');
            });
    }

    // Функции загрузки данных для вкладок
    function loadSentEmails() {
        fetch('/admin/api/emails/sent')
            .then(response => response.json())
            .then(emails => {
                updateSentEmailsList(emails);
            })
            .catch(error => console.error('Error loading sent emails:', error));
    }

    function loadScheduledEmails() {
        fetch('/admin/api/emails/scheduled')
            .then(response => response.json())
            .then(emails => {
                updateScheduledEmailsList(emails);
            })
            .catch(error => console.error('Error loading scheduled emails:', error));
    }

    function loadDrafts() {
        fetch('/admin/api/emails/drafts')
            .then(response => response.json())
            .then(drafts => {
                updateDraftsList(drafts);
            })
            .catch(error => console.error('Error loading drafts:', error));
    }

    // Функции обновления интерфейса
    function updateSentEmailsList(emails) {
        const container = document.getElementById('sentEmailsList');
        container.innerHTML = emails.map(email => `
            <div class="mail-item">
                <div class="mail-header">
                    <span class="mail-subject">${email.subject}</span>
                    <span class="mail-date">${new Date(email.sentAt).toLocaleString()}</span>
                </div>
                <div class="mail-recipients">Получатели: ${email.recipientCount} пользователей</div>
                <div class="mail-preview">${email.text.substring(0, 100)}...</div>
            </div>
        `).join('');
    }

    function updateScheduledEmailsList(emails) {
        const container = document.getElementById('scheduledEmailsList');
        container.innerHTML = emails.map(email => `
            <div class="mail-item">
                <div class="mail-header">
                    <span class="mail-subject">${email.subject}</span>
                    <span class="mail-date">Запланировано на: ${new Date(email.scheduledFor).toLocaleString()}</span>
                </div>
                <div class="mail-actions">
                    <button class="btn-small" onclick="editScheduledEmail(${email.id})">Редактировать</button>
                    <button class="btn-small btn-cancel" onclick="cancelScheduledEmail(${email.id})">Отменить</button>
                </div>
            </div>
        `).join('');
    }

    function updateDraftsList(drafts) {
        const container = document.getElementById('draftsList');
        container.innerHTML = drafts.map(draft => `
            <div class="mail-item">
                <div class="mail-header">
                    <span class="mail-subject">${draft.subject}</span>
                    <span class="mail-date">Сохранено: ${new Date(draft.savedAt).toLocaleString()}</span>
                </div>
                <div class="mail-actions">
                    <button class="btn-small" onclick="continueDraft(${draft.id})">Продолжить</button>
                    <button class="btn-small btn-delete" onclick="deleteDraft(${draft.id})">Удалить</button>
                </div>
            </div>
        `).join('');
    }

    function showResult(message, type) {
        resultDiv.textContent = message;
        resultDiv.className = `result-message ${type}`;
        resultDiv.style.display = 'block';

        setTimeout(() => {
            resultDiv.style.display = 'none';
        }, 5000);
    }
});