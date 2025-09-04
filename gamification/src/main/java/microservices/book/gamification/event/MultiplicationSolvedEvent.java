package microservices.book.gamification.event;

import lombok.*;

import java.io.Serializable;

@Data
@NoArgsConstructor(force = true)   // 👈 adds a default constructor that sets null/false
@AllArgsConstructor
@EqualsAndHashCode
@ToString
class MultiplicationSolvedEvent implements Serializable {

    private final Long multiplicationResultAttemptId;
    private final Long userId;
    private final boolean correct;

}
