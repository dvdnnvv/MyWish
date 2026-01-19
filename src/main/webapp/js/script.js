
function confirmReserve() {
    return confirm('Вы точно хотите забронировать этот подарок?');
}


function validatePassword() {
    var password = document.getElementById('password').value;
    if (password.length < 6) {
        alert('Пароль должен быть не менее 6 символов');
        return false;
    }
    return true;
}


function validateWishlistTitle() {
    var title = document.getElementById('title').value.trim();
    if (title === '') {
        alert('Введите название вишлиста');
        return false;
    }
    return true;
}