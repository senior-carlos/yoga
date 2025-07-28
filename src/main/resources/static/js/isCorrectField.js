class Validation {
    validateEmail() {
        const emailInput = document.getElementById('email');
        const emailValue = emailInput.value;
        const emailError = document.getElementById('emailError');
        //TODO латинские буквы посты
        const emailRegex = new RegExp("^(?=.{1,254}$)(?=.{1,64}@)[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        if (emailValue === "") {
            emailError.textContent = "Необходимо ввести email";
            emailInput.classList.add("invalid");
            return false;

        } else if (!emailRegex.test(emailValue)) {
            emailError.textContent = "Некорректный email";
            emailInput.classList.add("invalid");
            return false;
        } else {
            emailError.textContent = "";
            emailInput.classList.remove("invalid");
            return true;
        }
    }

    validateName() {
        const nameInput = document.getElementById('name');
        const nameValue = nameInput.value;
        const nameError = document.getElementById('nameError');
        console.log("nameInput=");
        console.log(nameInput);
        const nameRegex = new RegExp("^(?:[a-zA-Z -]+|[а-яА-ЯёЁ -]+)$");
        if (!nameValue || nameValue === "") {
            nameError.textContent = "Необходимо ввести имя";
            nameInput.classList.add("invalid"); // Добавляем класс для стилизации ошибки
            return false; // Предотвращаем отправку формы
        } else if (!nameRegex.test(nameValue)) {
            nameError.textContent = "Имя должно содержать только буквы латиницы или кириллицы";
            nameInput.classList.add("invalid");
            return false;
        } else {
            nameError.textContent = "";
            nameInput.classList.remove("invalid");
            return true;
        }
    }


    validateCourse() {
        console.log("validateCourse вызвана");
        const courseInput = document.getElementById('course');
        const courseValue = courseInput.value;
        const courseError = document.getElementById('courseErrorFront');

        console.log("Selected course value:", courseValue); // Отладка
        console.log(document.getElementById('courseErrorFront'));
        console.log(courseValue);
        if (!courseValue || courseValue === "" || courseValue === null || courseValue === undefined) { // Проверка на пустое значение
            courseError.textContent = "Выберите курс";
            console.log("пустой элемент");
            console.log(courseValue);
            courseInput.classList.add("invalid");
            return false;
        } else {
            courseError.textContent = "";
            courseInput.classList.remove("invalid");
            return true;
        }
    }
}

const validation = new Validation();


window.validateName = validation.validateName.bind(validation);
window.validateEmail = validation.validateEmail.bind(validation);
window.validateCourse = validation.validateCourse.bind(validation);


document.getElementById('userForm').addEventListener('submit', function(event) {
    event.preventDefault();

    let nameValid = validateName();
    let emailValid = validateEmail();
    let courseValid = validateCourse();

    if (nameValid && emailValid && courseValid) {

        this.submit();
    } else {
        if (!nameValid) {
            nameValid;
        }
        if (!emailValid) {
            emailValid
        }
        if (!courseValid) {
            courseValid
        }
    }
});