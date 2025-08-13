package poly.cafe.util;

import poly.cafe.entity.User;

public class XAuth {
    public static User user = User.builder()
            .Username("user1@gmail.com")
            .Password("123")
            .Enabled(true)
            .Manager(true)
            .Fullname("Nguyễn Văn Tèo")
            .Photo("trump-small.png")
            .build();
}