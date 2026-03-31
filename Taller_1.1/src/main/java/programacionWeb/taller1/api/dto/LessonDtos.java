package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.util.UUID;

public class LessonDtos {
    public record LessonResponse(UUID id, String title, String description, UUID courseId, int orderIndex) implements Serializable{};
    public record LessonRequest(String title, String description, int orderIndex) implements Serializable{};
}
