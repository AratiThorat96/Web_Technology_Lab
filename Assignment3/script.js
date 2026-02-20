// script.js
const form = document.getElementById('registrationForm');
const username = document.getElementById('username');
const email = document.getElementById('email');
const password = document.getElementById('password');

form.addEventListener('submit', (e) => {
    e.preventDefault(); // Stop form from refreshing the page
    
    checkInputs();
});

function checkInputs() {
    const usernameValue = username.value.trim();
    const emailValue = email.value.trim();
    const passwordValue = password.value.trim();

    // Username Validation
    if (usernameValue === '') {
        setError(username, 'Username cannot be blank');
    } else {
        setSuccess(username);
    }

    // Email Validation (Basic Regex)
    if (emailValue === '') {
        setError(email, 'Email cannot be blank');
    } else if (!isEmail(emailValue)) {
        setError(email, 'Not a valid email');
    } else {
        setSuccess(email);
    }

    // Password Validation
    if (passwordValue.length < 8) {
        setError(password, 'Password must be at least 8 characters');
    } else {
        setSuccess(password);
    }
}

function setError(input, message) {
    const inputGroup = input.parentElement;
    const small = inputGroup.querySelector('.error-msg');
    input.className = 'error';
    small.innerText = message;
    small.style.visibility = 'visible';
}

function setSuccess(input) {
    const inputGroup = input.parentElement;
    const small = inputGroup.querySelector('.error-msg');
    input.className = '';
    small.style.visibility = 'hidden';
}

function isEmail(email) {
    return /^(([^<>()\[\]\\.,;:\s@"]+(\.[^<>()\[\]\\.,;:\s@"]+)*)|(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/.test(email);
}