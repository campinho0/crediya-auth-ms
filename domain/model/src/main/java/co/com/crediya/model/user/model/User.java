package co.com.crediya.model.user.model;
import lombok.*;

import java.time.OffsetDateTime;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class User {
    private Long id;
    @NonNull()
    private String name;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Integer salary;
    private String userIdentityDoc;
    private Role roleId;
}
