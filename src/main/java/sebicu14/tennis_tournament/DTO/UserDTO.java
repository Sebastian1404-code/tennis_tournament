package sebicu14.tennis_tournament.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import sebicu14.tennis_tournament.Model.Role;

@Getter
@Setter
@Data
public class UserDTO {
    private String username;
    private String email;
    private String password;
    private String role;  // Add role field

    // Getters and setters
//    public String getUsername() {
//        return username;
//    }
//
//    public void setUsername(String username) {
//        this.username = username;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public String getRole() {
//        return role;
//    }
//
//    public void setRole(String role) {
//        this.role = role;
//    }
}
