/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.tools;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class Message {
    private Enum object;
    private Object content;
    private Object content2;

    public Message(Enum object, Object content) {
        this.object = object;
        this.content = content;
    }
}
