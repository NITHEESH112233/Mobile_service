const Auth = {
    login: function(user) {
        localStorage.setItem('currentUser', JSON.stringify(user));
    },
    logout: function() {
        localStorage.removeItem('currentUser');
        window.location.href = '/auth.html';
    },
    getCurrentUser: function() {
        const userStr = localStorage.getItem('currentUser');
        return userStr ? JSON.parse(userStr) : null;
    },
    isLoggedIn: function() {
        return this.getCurrentUser() !== null;
    },
    requireAuth: function() {
        if (!this.isLoggedIn()) {
            window.location.href = '/auth.html';
        }
    },
    requireAdmin: function() {
        this.requireAuth();
        const user = this.getCurrentUser();
        if (user.role !== 'ADMIN') {
            alert('Access Denied: Admins Only');
            window.location.href = '/index.html';
        }
    },
    renderAuthUI: function() {
        // Will inject login/logout dynamically to the header
        const user = this.getCurrentUser();
        const header = document.querySelector('header');
        if (header && user) {
            let authPanel = document.createElement('div');
            authPanel.style.position = 'absolute';
            authPanel.style.top = '1rem';
            authPanel.style.right = '1rem';
            authPanel.style.textAlign = 'right';
            authPanel.innerHTML = `
                <div style="font-weight: 500; margin-bottom: 4px;">Logged in as: <span style="color:var(--primary-color)">${user.username}</span> (${user.role})</div>
                <button onclick="Auth.logout()" class="btn btn-secondary" style="padding: 0.25rem 0.5rem; font-size: 0.875rem;">Logout</button>
            `;
            header.appendChild(authPanel);
        }
    }
};

document.addEventListener('DOMContentLoaded', () => {
    Auth.renderAuthUI();
});
