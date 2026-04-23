const AuthAPI = {
    async getStatus() {
        const res = await fetch('/api/auth/status');
        return await res.json();
    }
};