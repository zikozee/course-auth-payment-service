package com.zee.course.auth.payment.authpaymentservice.controller;


import com.zee.course.auth.payment.authpaymentservice.datatype.MessageType;
import com.zee.course.auth.payment.authpaymentservice.dto.ApiResponse;
import com.zee.course.auth.payment.authpaymentservice.dto.CreatePaymentRequestDto;
import com.zee.course.auth.payment.authpaymentservice.dto.CreatePaymentResponseDto;
import com.zee.course.auth.payment.authpaymentservice.dto.StatusResponseDto;
import com.zee.course.auth.payment.authpaymentservice.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @dev : Ezekiel Eromosei
 * @date : 29 Sep, 2026
 */

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "v1", produces = MediaType.APPLICATION_JSON_VALUE)
public class PaymentController {
    private final PaymentService paymentService;


    @PostMapping(path = "initiate", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<CreatePaymentResponseDto>> initiatePayment(@Valid @RequestBody CreatePaymentRequestDto requestDto){
        return new ResponseEntity<>(
                ApiResponse.<CreatePaymentResponseDto>builder()
                        .successful(true)
                        .messageType(MessageType.SUCCESS)
                        .data(paymentService.initiatePayment(requestDto))
                        .build(),
                HttpStatus.OK
        );
    }


    @GetMapping(path = "status")
    public ResponseEntity<ApiResponse<StatusResponseDto>> status(@RequestParam("transactionReference") String transactionReference){
        return new ResponseEntity<>(
                ApiResponse.<StatusResponseDto>builder()
                        .successful(true)
                        .messageType(MessageType.SUCCESS)
                        .data(paymentService.getPaymentStatus(transactionReference))
                        .build(),
                HttpStatus.OK
        );
    }

}
