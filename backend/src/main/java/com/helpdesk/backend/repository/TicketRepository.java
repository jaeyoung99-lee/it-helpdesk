
package com.helpdesk.backend.repository;

import com.helpdesk.backend.entity.Ticket;
import com.helpdesk.backend.enums.TicketStatus;
import com.helpdesk.backend.enums.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    // 제목 검색
    List<Ticket> findByTitleContainingIgnoreCase(String title);

    // 상태별 조회
    List<Ticket> findByStatus(TicketStatus status);

    // 문의 및 장애 유형별 조회
    List<Ticket> findByType(TicketType type);

    // 상태별 건수 조회
    long countByStatus(TicketStatus status);
}
