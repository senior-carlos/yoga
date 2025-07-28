document.addEventListener('DOMContentLoaded', function() {
    // Обработчики для кнопок редактирования
    document.querySelectorAll('.edit-btn').forEach(btn => {
        btn.addEventListener('click', function() {
            const userId = this.dataset.userId;
            enableEditMode(userId);
        });
    });

    // Обработчики для кнопок сохранения
    document.querySelectorAll('.save-btn').forEach(btn => {
        btn.addEventListener('click', function() {
            const userId = this.dataset.userId;
            saveUserChanges(userId);
        });
    });

    // Обработчики для кнопок отмены
    document.querySelectorAll('.cancel-btn').forEach(btn => {
        btn.addEventListener('click', function() {
            const row = this.closest('tr');
            cancelEditMode(row);
        });
    });

    // Обработчики для кнопок удаления
    document.querySelectorAll('.delete-btn').forEach(btn => {
        btn.addEventListener('click', function() {
            const userId = this.dataset.userId;
            if (confirm('Вы уверены, что хотите удалить этого пользователя?')) {
                deleteUser(userId);
            }
        });
    });

    // Включение режима редактирования
    function enableEditMode(userId) {
        const row = document.querySelector(`tr[data-user-id="${userId}"]`) ||
            document.querySelector(`.edit-btn[data-user-id="${userId}"]`).closest('tr');

        // Скрываем обычные элементы и показываем поля редактирования
        row.querySelector('.user-name').style.display = 'none';
        row.querySelector('.edit-name').style.display = 'block';
        row.querySelector('.user-courses').style.display = 'none';
        row.querySelector('.edit-courses').style.display = 'block';

        // Переключаем кнопки
        row.querySelector('.edit-btn').style.display = 'none';
        row.querySelector('.save-btn').style.display = 'inline-block';
        row.querySelector('.cancel-btn').style.display = 'inline-block';
        row.querySelector('.delete-btn').style.display = 'none';
    }

    // Отмена редактирования
    function cancelEditMode(row) {
        // Показываем обычные элементы и скрываем поля редактирования
        row.querySelector('.user-name').style.display = 'block';
        row.querySelector('.edit-name').style.display = 'none';
        row.querySelector('.user-courses').style.display = 'block';
        row.querySelector('.edit-courses').style.display = 'none';

        // Переключаем кнопки
        row.querySelector('.edit-btn').style.display = 'inline-block';
        row.querySelector('.save-btn').style.display = 'none';
        row.querySelector('.cancel-btn').style.display = 'none';
        row.querySelector('.delete-btn').style.display = 'inline-block';
    }

    // Сохранение изменений
    function saveUserChanges(userId) {
        const row = document.querySelector(`.save-btn[data-user-id="${userId}"]`).closest('tr');
        const newName = row.querySelector('.edit-name').value;
        const selectedCourses = Array.from(row.querySelector('.edit-courses').selectedOptions)
            .map(option => option.value);

        // Отправка данных на сервер
        fetch(`/admin/users/${userId}/update`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'X-CSRF-TOKEN': document.querySelector('input[name="_csrf"]').value
            },
            body: JSON.stringify({
                name: newName,
                courses: selectedCourses
            })
        })
            .then(response => {
                if (response.ok) {
                    // Обновляем данные в таблице без перезагрузки страницы
                    row.querySelector('.user-name').textContent = newName;
                    row.querySelector('.user-courses').textContent = selectedCourses.join(', ');
                    cancelEditMode(row);

                    // Показываем уведомление об успехе
                    alert('Изменения сохранены успешно!');
                } else {
                    throw new Error('Ошибка при сохранении');
                }
            })
            .catch(error => {
                console.error('Ошибка:', error);
                alert('Произошла ошибка при сохранении изменений');
                cancelEditMode(row);
            });
    }

    // Удаление пользователя
    function deleteUser(userId) {
        fetch(`/admin/users/${userId}/delete`, {
            method: 'POST',
            headers: {
                'X-CSRF-TOKEN': document.querySelector('input[name="_csrf"]').value
            }
        })
            .then(response => {
                if (response.ok) {
                    // Удаляем строку из таблицы
                    document.querySelector(`tr[data-user-id="${userId}"]`).remove();
                    alert('Пользователь успешно удален');
                } else {
                    throw new Error('Ошибка при удалении');
                }
            })
            .catch(error => {
                console.error('Ошибка:', error);
                alert('Произошла ошибка при удалении пользователя');
            });
    }
});