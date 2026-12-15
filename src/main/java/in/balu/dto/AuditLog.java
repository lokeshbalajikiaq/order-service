package in.balu.dto;

import java.time.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AuditLog {

    private String id;

    private String serviceName;

    private Long userId;

    private String eventName;

    private LocalDateTime createdAt = LocalDateTime.now();

}