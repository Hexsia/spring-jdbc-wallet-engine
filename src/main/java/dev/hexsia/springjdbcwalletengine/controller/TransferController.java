package dev.hexsia.springjdbcwalletengine.controller;


import dev.hexsia.springjdbcwalletengine.model.TransferRequest;
import dev.hexsia.springjdbcwalletengine.model.TransferResponse;
import dev.hexsia.springjdbcwalletengine.service.TransferService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    public ResponseEntity<TransferResponse> executeTransfer(@RequestBody TransferRequest request) {
        try {
            // Hand request to service
            transferService.executeTransfer(request);

            // Success response
            TransferResponse response = new TransferResponse(
                    "SUCCESS",
                    "Transfer completed successfully",
                    request.idempotencyKey()
            );
            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            // Fail response
            TransferResponse errorResponse = new TransferResponse(
                    "FAILED",
                    e.getMessage(),
                    request.idempotencyKey()
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }
}
