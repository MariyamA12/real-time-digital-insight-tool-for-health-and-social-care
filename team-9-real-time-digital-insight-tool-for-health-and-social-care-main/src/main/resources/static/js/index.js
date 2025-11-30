document.addEventListener('DOMContentLoaded', () => {
    const loginAdmin = document.getElementById('login-admin');
    const loginCareProvider = document.getElementById('login-care-provider');
    const loginSocialService = document.getElementById('login-social-service');

    // Admin Login
    if (loginAdmin) {
        loginAdmin.addEventListener('click', () => {
            localStorage.setItem('userRole', 'admin');
            window.location.href = '/admin';  // Redirect to admin page
        });
    }

    // Care Provider Login
    if (loginCareProvider) {
        loginCareProvider.addEventListener('click', () => {
            localStorage.setItem('userRole', 'careProvider');
            window.location.href = '/care-provider';  // Redirect to care provider page
        });
    }

    // Social Service Login
    if (loginSocialService) {
        loginSocialService.addEventListener('click', () => {
            localStorage.setItem('userRole', 'socialService');
            window.location.href = '/social-service';  // Redirect to social service page
        });
    }
});
