package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.util.UUID;

public class LessonDtos {
    public record LessonResponse(UUID id, String title, int orderIndex, UUID courseId) implements Serializable{};
    public record LessonCreateRequest(String title, int orderIndex, UUID courseId) implements Serializable{};
}
