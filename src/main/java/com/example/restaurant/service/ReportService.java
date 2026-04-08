package com.example.restaurant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.restaurant.repository.OrderRepository;
import com.example.restaurant.repository.PaymentRepository;
import com.example.restaurant.repository.ReportRepository;
import com.example.restaurant.repository.ReservationRepository;
import com.example.restaurant.repository.ShiftRepository;
import com.example.restaurant.repository.StaffRepository;
import com.example.restaurant.repository.TableRepository;

@Service
public class ReportService {
    
    private OrderRepository orderRepository;
    private PaymentRepository paymentRepository;
    private StaffRepository staffRepository;
    private ShiftRepository shiftRepository;
    private TableRepository tableRepository;
    private ReservationRepository reservationRepository;

    @Autowired
    public ReportService(
        OrderRepository orderRepository,
        PaymentRepository paymentRepository,
        StaffRepository staffRepository,
        ShiftRepository shiftRepository,
        TableRepository tableRepository,
        ReservationRepository reservationRepository
    ) {
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
        this.staffRepository = staffRepository;
        this.shiftRepository = shiftRepository;
        this.tableRepository = tableRepository;
        this.reservationRepository = reservationRepository;
    }
}
