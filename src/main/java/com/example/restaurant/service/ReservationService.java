package com.example.restaurant.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.restaurant.model.entity.Reservation;
import com.example.restaurant.model.entity.Table;
import com.example.restaurant.repository.ReservationRepository;
import com.example.restaurant.repository.TableRepository;

@Service
public class ReservationService {
    
    private ReservationRepository reservationRepository;
    private TableRepository tableRepository;

    @Autowired
    public ReservationService(ReservationRepository reservationRepository, TableRepository tableRepository) {
        this.reservationRepository = reservationRepository;
        this.tableRepository = tableRepository;
    }


    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public Optional<Reservation> getByCustomerName(String customerName) {
        return reservationRepository.findByCustomerName(customerName);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<Reservation> getByPhone(String phone) {
        return reservationRepository.findByPhone(phone);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<Reservation> getByPartySize(int partySize) {
        return reservationRepository.findByPartySize(partySize);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<Reservation> getByAssignedTable(Table assignedTable) {
        return reservationRepository.findByAssignedTable(assignedTable);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<Reservation> getBySpecialRequests(String specialRequests) {
        return reservationRepository.findBySpecialRequests(specialRequests);
    }


    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public Reservation updateReservation(Reservation updatedReservation) {
        Reservation reservation = reservationRepository
            .findByCustomerName(updatedReservation.getCustomerName())
            .orElseThrow(() -> new RuntimeException("Reservation not found"));
        
        reservation.setCustomerName(updatedReservation.getCustomerName());
        reservation.setPhone(updatedReservation.getPhone());
        reservation.setPartySize(updatedReservation.getPartySize());
        reservation.setDateTime(updatedReservation.getDateTime());
        reservation.setAssignedTable(updatedReservation.getAssignedTable());
        reservation.setStatus(updatedReservation.getStatus());
        reservation.setSpecialRequests(updatedReservation.getSpecialRequests());

        return reservation;
    }


    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByCustomerName(String customerName) {
        return reservationRepository.existsByCustomerName(customerName);
    }

    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByAssignedTable(Table assignedTable) {
        return reservationRepository.existsByAssignedTable(assignedTable);
    }


    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByCustomerName(String customerName) {
        reservationRepository.deleteByCustomerName(customerName);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByAssignedTable(Table assignedTable) {
        reservationRepository.deleteByAssignedTable(assignedTable);
    }
    
}
