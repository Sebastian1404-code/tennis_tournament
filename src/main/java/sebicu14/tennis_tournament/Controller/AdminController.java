package sebicu14.tennis_tournament.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sebicu14.tennis_tournament.Model.UserEntity;
import sebicu14.tennis_tournament.Service.MatchService;
import sebicu14.tennis_tournament.Service.UserService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {


    @Autowired
    private final UserService userService;

    @Autowired
    private final MatchService matchService;

    @Autowired
    public AdminController(UserService userService, MatchService matchService) {
        this.userService = userService;
        this.matchService = matchService;
    }

    // ✅ Get all users
    @GetMapping("/users")
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        return userService.displayUsers();
    }

    // 🗑️ Delete user by ID
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

    // Controller method remains mostly the same
    @GetMapping("/export-matches")
    public ResponseEntity<Resource> exportMatches(
            @RequestParam(defaultValue = "csv") String format,
            @RequestParam(required = false) String tournamentId
    ) throws IOException {
        return matchService.exportMatches(format, tournamentId);
    }




}
