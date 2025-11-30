document.addEventListener('DOMContentLoaded', () => {
    // Get elements from the DOM
    const accessMessage = document.getElementById('access-message');
    const adminStatusMessage = document.getElementById('admin-status');
    const adminFeatures = document.getElementById('admin-features');

    // Check if the user is logged in as an admin from localStorage
    const userRole = localStorage.getItem('userRole');

    if (userRole === 'admin') {
        // Show admin status message
        adminStatusMessage.style.display = 'block';
        adminStatusMessage.textContent = 'Logged in as Admin';
        accessMessage.textContent = 'Welcome, Admin!';
        accessMessage.style.color = 'green';

        // Show admin panel features
        if (adminFeatures) {
            adminFeatures.style.display = 'block';
        }

        // Add event listeners for admin buttons
        const manageUsersBtn = document.getElementById('manage-users');
        const systemSettingsBtn = document.getElementById('system-settings');
        const viewReportsBtn = document.getElementById('view-reports');
        const logoutBtn = document.getElementById('logout');

        if (manageUsersBtn) {
            manageUsersBtn.addEventListener('click', () => {
                alert('Manage Users feature is clicked!');
                // Implement further action like navigating to the manage users page
                window.location.href = '/admin/manage-users';  // Assuming there's a controller for managing users
            });
        }

        if (systemSettingsBtn) {
            systemSettingsBtn.addEventListener('click', () => {
                alert('System Settings feature is clicked!');
                // Implement further action like navigating to the settings page
                window.location.href = '/admin/settings';  // Assuming there's a controller for system settings
            });
        }

        if (viewReportsBtn) {
            viewReportsBtn.addEventListener('click', () => {
                alert('View Reports feature is clicked!');
                // Implement further action like navigating to reports page
                window.location.href = '/admin/reports';  // Assuming there's a controller for reports
            });
        }

        if (logoutBtn) {
            logoutBtn.addEventListener('click', () => {
                // Log out by removing userRole from localStorage
                localStorage.removeItem('userRole');
                localStorage.removeItem('sessionData'); // If you store any session-related data, remove it
                alert('You have logged out successfully.');

                // Clear any session or cookies if needed (optional)
                // document.cookie = "userRole=; expires=Thu, 01 Jan 1970 00:00:00 UTC; path=/;";

                // Redirect to login page (Ensure the route is correct for your login page)
                window.location.href = '/login';  // Ensure this path matches your Spring Boot login route
            });
        }
    }
});
