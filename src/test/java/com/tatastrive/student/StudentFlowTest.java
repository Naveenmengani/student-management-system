package com.tatastrive.student;

import java.time.LocalDate;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class StudentFlowTest {
    @Autowired StudentService service;
    @Autowired Validator validator;

    @Test
    void createEditDeleteAndRejectMissingId() {
        var input = new StudentRequest("Asha Rao", "IT", "asha@example.com", LocalDate.of(2004, 5, 12));
        assertTrue(validator.validate(input).isEmpty());
        int id = service.create(input).getId();
        service.update(id, new StudentRequest("Asha Rao", "IT", "new@example.com", LocalDate.of(2004, 5, 12)));
        var saved = service.find(id);
        assertEquals("new@example.com", saved.getEmail());
        service.delete(id);
        var error = assertThrows(ResponseStatusException.class, () -> service.find(id));
        assertEquals(404, error.getStatusCode().value());
    }

    @Test
    void rejectsBlankName() {
        assertFalse(validator.validate(new StudentRequest(" ", "IT", "asha@example.com", LocalDate.of(2004, 5, 12))).isEmpty());
    }
}
