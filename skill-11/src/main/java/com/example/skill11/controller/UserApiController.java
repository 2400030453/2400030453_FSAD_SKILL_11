package com.example.skill11.controller;

import com.example.skill11.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserApiController {

    @GetMapping
    public List<User> getUsers() {
        return Arrays.asList(
            new User(1, "Leanne Graham", "Sincere@april.biz", "1-770-736-8031 x56442"),
            new User(2, "Ervin Howell", "Shanna@melissa.tv", "010-692-6593 x09125"),
            new User(3, "Clementine Bauch", "Nathan@yesenia.net", "1-463-123-4447"),
            new User(4, "Patricia Lebsack", "Julianne.OConner@kory.org", "493-170-9623 x156"),
            new User(5, "Chelsey Dietrich", "Lucio_Hettinger@annie.ca", "(254)954-1289"),
            new User(6, "Mrs. Dennis Schulist", "Karley_Dach@jasper.info", "1-477-935-8478 x6430"),
            new User(7, "Kurtis Weissnat", "Telly.Hoeger@billy.biz", "210.067.6132"),
            new User(8, "Nicholas Runolfsdottir V", "Sherwood@rosamond.me", "586.493.6943 x140"),
            new User(9, "Glenna Reichert", "Chaim_McDermott@dana.io", "(775)976-6794 x41206"),
            new User(10, "Clementina DuBuque", "Rey.Padberg@karina.biz", "024-648-3804")
        );
    }
}
