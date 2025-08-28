package co.com.crediya.model.user.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class Role {
    private Long id;
    private String roleName;
    private String description;
}
