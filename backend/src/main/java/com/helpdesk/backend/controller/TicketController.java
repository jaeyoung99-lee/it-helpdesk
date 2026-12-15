
package com.helpdesk.backend.controller;

import com.helpdesk.backend.dto.TicketCreateRequest;
import com.helpdesk.backend.dto.TicketUpdateRequest;
import com.helpdesk.backend.dto.TicketResponse;

import com.helpdesk.backend.entity.Ticket;
import com.helpdesk.backend.enums.TicketStatus;
import com.helpdesk.backend.enums.TicketType;
import com.helpdesk.backend.service.TicketService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    // 1. 전체 목록 조회
    @GetMapping
    public List<TicketResponse> getTickets() {

        return ticketService.getTickets()
                .stream()
                .map(TicketResponse::from)
                .toList();
    }

    // 2. 상세 조회
    @GetMapping("/{id}")
    public TicketResponse getTicketById(
            @PathVariable("id") Long id) {

        return TicketResponse.from(
                ticketService.getTicketById(id)
        );
    }

    // 3. 신규 등록
    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(
            @Valid @RequestBody TicketCreateRequest request) {

        Ticket ticket = new Ticket();

        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setType(request.getType());
        ticket.setPriority(request.getPriority());
        ticket.setRequesterName(request.getRequesterName());

        Ticket savedTicket = ticketService.createTicket(ticket);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(TicketResponse.from(savedTicket));
    }

    // 4. 기존 데이터 수정
    @PutMapping("/{id}")
    public TicketResponse updateTicket(
            @PathVariable("id") Long id,
            @Valid @RequestBody TicketUpdateRequest request) {

        Ticket ticket = new Ticket();

        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setType(request.getType());
        ticket.setStatus(request.getStatus());
        ticket.setPriority(request.getPriority());
        ticket.setRequesterName(request.getRequesterName());
        ticket.setAssigneeName(request.getAssigneeName());
        ticket.setResolution(request.getResolution());

        Ticket updatedTicket =
                ticketService.updateTicket(id, ticket);

        return TicketResponse.from(updatedTicket);
    }

    // 5. 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(
            @PathVariable("id") Long id) {

        ticketService.deleteTicket(id);

        return ResponseEntity.noContent().build();
    }

    // 6. 제목 검색
    @GetMapping("/search")
    public List<TicketResponse> searchTickets(
            @RequestParam(name = "keyword",
                    required = false) String keyword) {

        return ticketService.searchTickets(keyword)
                .stream()
                .map(TicketResponse::from)
                .toList();
    }

    // 7. 상태별 조회
    @GetMapping("/status/{status}")
    public List<TicketResponse> getTicketsByStatus(
            @PathVariable("status") TicketStatus status) {

        return ticketService.getTicketsByStatus(status)
                .stream()
                .map(TicketResponse::from)
                .toList();
    }

    // 8. 유형별 조회
    @GetMapping("/type/{type}")
    public List<TicketResponse> getTicketsByType(
            @PathVariable("type") TicketType type) {

        return ticketService.getTicketsByType(type)
                .stream()
                .map(TicketResponse::from)
                .toList();
    }

    // 9. 상태별 건수 조회
    @GetMapping("/count")
    public Map<String, Object> countTicketsByStatus(
            @RequestParam("status") TicketStatus status) {

        return Map.of(
                "status", status,
                "count", ticketService.countTicketsByStatus(status)
        );
    }
}
