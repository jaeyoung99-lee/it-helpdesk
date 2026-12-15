
package com.helpdesk.backend.dto;

import com.helpdesk.backend.enums.TicketType;
import com.helpdesk.backend.enums.TicketStatus;
import com.helpdesk.backend.enums.TicketPriority;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketUpdateRequest {

    @NotBlank(message = "제목을 입력해주세요.")
    @Size(max = 200, message = "제목은 200자 이하로 입력해주세요.")
    private String title;

    @NotBlank(message = "상세 내용을 입력해주세요.")
    private String description;

    @NotNull(message = "문의 유형을 선택해주세요.")
    private TicketType type;

    @NotNull(message = "처리 상태를 선택해주세요.")
    private TicketStatus status;

    @NotNull(message = "우선순위를 선택해주세요.")
    private TicketPriority priority;

    @NotBlank(message = "요청자를 입력해주세요.")
    @Size(max = 100, message = "요청자는 100자 이하로 입력해주세요.")
    private String requesterName;

    @Size(max = 100, message = "담당자는 100자 이하로 입력해주세요.")
    private String assigneeName;

    private String resolution;
}
