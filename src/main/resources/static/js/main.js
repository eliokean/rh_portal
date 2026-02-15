// Toast Notifications
function showToast(message, type = 'success') {
    const container = document.getElementById('toast-container');
    if (!container) return;
    
    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    
    const icon = type === 'success' ? 'ph-check-circle' : 'ph-warning-circle';
    
    toast.innerHTML = `
        <i class="ph ${icon}"></i>
        <span>${message}</span>
    `;
    
    container.appendChild(toast);
    
    setTimeout(() => {
        toast.style.opacity = '0';
        toast.style.transform = 'translateX(100%)';
        setTimeout(() => toast.remove(), 300);
    }, 3000);
}

// Modal Confirmation Suppression
let deleteUrl = null;

function confirmDelete(url) {
    deleteUrl = url;
    document.getElementById('delete-modal').classList.add('active');
}

function closeModal() {
    document.getElementById('delete-modal').classList.remove('active');
    deleteUrl = null;
}

document.getElementById('confirm-delete-btn')?.addEventListener('click', function() {
    if (deleteUrl) {
        window.location.href = deleteUrl;
    }
});

// Fermer modal en cliquant sur l'overlay
document.getElementById('delete-modal')?.addEventListener('click', function(e) {
    if (e.target === this) {
        closeModal();
    }
});