
package com.helpdesk.backend.service;

import com.helpdesk.backend.entity.Ticket;
import com.helpdesk.backend.enums.TicketStatus;
import com.helpdesk.backend.enums.TicketType;
import com.helpdesk.backend.repository.TicketRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TicketService {

    private final TicketRepository ticketRepository;

    // 1. 전체 목록 조회
    public List<Ticket> getTickets() {
        return ticketRepository.findAll(
                Sort.by(Sort.Direction.DESC, "createdAt")
        );
    }

    // 2. ID 기준 상세 조회
    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "문의·장애 정보를 찾을 수 없습니다. ID: " + id
                        )
                );
    }

    // 3. 신규 문의·장애 등록
    @Transactional
    public Ticket createTicket(Ticket ticket) {

        ticket.setId(null);
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setAssigneeName(null);
        ticket.setResolution(null);

        return ticketRepository.save(ticket);
    }

    // 4. 기존 문의·장애 수정
    @Transactional
    public Ticket updateTicket(Long id, Ticket ticket) {

        Ticket existingTicket = getTicketById(id);

        existingTicket.setTitle(ticket.getTitle());
        existingTicket.setDescription(ticket.getDescription());
        existingTicket.setType(ticket.getType());
        existingTicket.setStatus(ticket.getStatus());
        existingTicket.setPriority(ticket.getPriority());
        existingTicket.setRequesterName(ticket.getRequesterName());
        existingTicket.setAssigneeName(ticket.getAssigneeName());
        existingTicket.setResolution(ticket.getResolution());

        return ticketRepository.save(existingTicket);
    }

    // 5. 문의·장애 삭제
    @Transactional
    public void deleteTicket(Long id) {

        Ticket ticket = getTicketById(id);

        ticketRepository.delete(ticket);
    }

    // 6. 제목 검색
    public List<Ticket> searchTickets(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return getTickets();
        }

        return ticketRepository
                .findByTitleContainingIgnoreCase(keyword.trim());
    }

    // 7. 상태별 조회
    public List<Ticket> getTicketsByStatus(TicketStatus status) {

        return ticketRepository.findByStatus(status);
    }

    // 8. 유형별 조회
    public List<Ticket> getTicketsByType(TicketType type) {

        return ticketRepository.findByType(type);
    }

    // 9. 상태별 건수 조회
    public long countTicketsByStatus(TicketStatus status) {

        return ticketRepository.countByStatus(status);
    }
}
