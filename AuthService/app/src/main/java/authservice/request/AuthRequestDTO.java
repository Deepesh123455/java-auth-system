package authservice.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthRequestDTO {

    @NotBlank(message = "Please Enter The UserName Blank Not Allowed")
    private String username;
    @NotBlank(message = "Password Must Not Be Blank")
    @Size(message = "Minimum Length Must Be 8")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).*$", message = "Password Must Have 1 Number 1 Small Letter 1 Upper Letter 1 Special Symbol")
    private String password;
}
