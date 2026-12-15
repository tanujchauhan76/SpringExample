package com.loose.coupling;

public class UserManager {
    private final UserDataProvider userDataProvider;

    // UserManager class is designed to manage user information. It uses the UserDataProvider interface to retrieve user details, allowing for loose coupling between the UserManager and the specific data provider implementations. This design enables flexibility and easier maintenance, as different data providers can be swapped without modifying the UserManager class itself.
    public UserManager(UserDataProvider userDataProvider) {
        this.userDataProvider = userDataProvider;
    }

    public String getUserInfo() {
        return userDataProvider.getUserDetails();
    }
}
