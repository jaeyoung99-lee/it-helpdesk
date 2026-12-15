
package com.helpdesk.backend.dto;

import com.helpdesk.backend.entity.Ticket;
import com.helpdesk.backend.enums.TicketType;
import com.helpdesk.backend.enums.TicketStatus;
import com.helpdesk.backend.enums.TicketPriority;

import lombok.Getter;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class TicketResponse {

    private Long id;
    private String ticketNumber;
    private String title;
    private String description;
    private TicketType type;
    private TicketStatus status;
    private TicketPriority priority;
    private String requesterName;
    private String assigneeName;
    private String resolution;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static TicketResponse from(Ticket ticket) {

        return new TicketResponse(
                ticket.getId(),
                String.format("TKT-%05d", ticket.getId()),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getType(),
                ticket.getStatus(),
                ticket.getPriority(),
                ticket.getRequesterName(),
                ticket.getAssigneeName(),
                ticket.getResolution(),
                ticket.getCreatedAt(),
                ticket.getUpdatedAt()
        );
    }
}
