package in.balu.producer;

import in.balu.dto.AuditLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AuditAsyncPublisher {

    @Autowired
    private KafkaTemplate<String, AuditLog> kafkaTemplate;

    public void publishEvent(AuditLog auditLog) {
        kafkaTemplate.send("audit-topic", auditLog);
    }

}
