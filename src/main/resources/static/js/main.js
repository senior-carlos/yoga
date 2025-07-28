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