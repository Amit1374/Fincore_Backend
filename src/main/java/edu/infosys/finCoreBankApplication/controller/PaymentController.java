package edu.infosys.finCoreBankApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.infosys.finCoreBankApplication.bean.Payment;
import edu.infosys.finCoreBankApplication.dao.PaymentDao;
import edu.infosys.finCoreBankApplication.service.PaymentService;

@RestController
@RequestMapping("/fincore")
@CrossOrigin(
        origins = "http://localhost:3737",
        allowCredentials = "true"
)
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private PaymentDao paymentDao;


    // =====================================================
    // MAKE PAYMENT
    // =====================================================

    @PostMapping("/pay")
    public ResponseEntity<?> makePayment(
            @RequestBody Payment payment) {

        try {

            Payment savedPayment =
                    paymentService.makePayment(payment);

            return ResponseEntity.ok(
                    savedPayment
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());

        } catch (Exception e) {

            return ResponseEntity
                    .internalServerError()
                    .body(
                            "Payment failed: "
                            + e.getMessage()
                    );
        }
    }


    // =====================================================
    // GET PAYMENT BY ID
    // =====================================================

    @GetMapping("/pay/{id}")
    public Payment getPaymentById(
            @PathVariable Long id) {

        return paymentDao.getPaymentById(id);
    }


    // =====================================================
    // GENERATE PAYMENT ID
    // =====================================================

    @GetMapping("/pay-id")
    public Long generatePaymentId() {

        return paymentService.generatePaymentId();
    }


    // =====================================================
    // GET PAYMENTS BY CUSTOMER ID
    // =====================================================

    @GetMapping("/pay-cus/{id}")
    public List<Payment> getPaymentByCustomerId(
            @PathVariable Long id) {

        return paymentDao.getPaymentByCustomerId(id);
    }


    // =====================================================
    // GET PAYMENTS BY CUSTOMER LOAN ID
    // =====================================================

    @GetMapping("/pay-loan/{id}")
    public List<Payment> getPaymentByCustomerLoanId(
            @PathVariable String id) {

        return paymentDao.getPaymentByCustomerLoanId(id);
    }

}