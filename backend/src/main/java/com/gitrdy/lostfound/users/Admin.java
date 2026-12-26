package com.gitrdy.lostfound.users;

public final class Admin extends User {
    public Admin(long userId, String username, String email) {
        super(userId, username, email);
    }

    @Override
    public UserRole role() {
        return UserRole.ADMIN;
    }
}
