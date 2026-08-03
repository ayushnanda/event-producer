package ecomm.event_producer.controller;

import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.JsonNode;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("/event")
public class EventProducer {

    public final EventProducer eventProducer ;

    public EventProducer(EventProducer eventProducer) {
        this.eventProducer = eventProducer;
    }

    public ResponseEntity<Map<String , Object>> eventMessage(@RequestBody JSONObject event){
        log.debug("Event Payload:"+event.toString());
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("success", true);
        responseBody.put("message", "Event logged and processed successfully");
        responseBody.put("statusCode", 200);
        return ResponseEntity.ok(responseBody);
    }
}
