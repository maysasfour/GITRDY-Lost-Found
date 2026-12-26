package com.gitrdy.lostfound.users;

public sealed class User permits Admin {
    public final long userId;
    public final String username;
    public final String email;

    public User(long userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
    }

    public UserRole role() {
        return UserRole.USER;
    }
}
