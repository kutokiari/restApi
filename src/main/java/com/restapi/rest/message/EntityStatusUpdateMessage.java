package com.restapi.rest.message;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntityStatusUpdateMessage implements Serializable {

    private Integer entityId;
    private String newStatus;
    private String oldStatus;
}
