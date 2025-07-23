package patterns.architectural.microservicesuicomposition.components;

import patterns.architectural.microservicesuicomposition.services.UserService;

public class UserComponent {
    private final UserService userService;

    public UserComponent(UserService userService) {
        this.userService = userService;
    }

    public String render() {
        return userService.getUserInfo();
    }
}
