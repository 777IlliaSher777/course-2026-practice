package ua.com.kisit.course2026practice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.com.kisit.course2026practice.entity.IbanTransfer;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.repository.UserRepository;
import ua.com.kisit.course2026practice.service.IbanTransferService;
import ua.com.kisit.course2026practice.repository.IbanTransferRepository;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/iban-transfers")
public class IbanTransferController {

    private final IbanTransferService ibanTransferService;
    private final UserRepository userRepository;
    private final IbanTransferRepository ibanTransferRepository;

    public IbanTransferController(IbanTransferService ibanTransferService,
                                  UserRepository userRepository,
                                  IbanTransferRepository ibanTransferRepository) {
        this.ibanTransferService = ibanTransferService;
        this.userRepository = userRepository;
        this.ibanTransferRepository = ibanTransferRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody IbanTransfer transfer, Principal principal) {
        if (principal == null || principal.getName() == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        try {
            User user = userRepository.findByUsername(principal.getName())
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));

            // Очистка системних полів
            transfer.setId(null);
            transfer.setStatus(null);
            transfer.setCreatedAt(null);

            // Виклик сервісу з userId
            IbanTransfer saved = ibanTransferService.createIbanTransfer(user.getId(), transfer);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }

    @GetMapping
    public ResponseEntity<?> list(Principal principal) {
        if (principal == null || principal.getName() == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        try {
            User user = userRepository.findByUsername(principal.getName())
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));

            List<IbanTransfer> transfers = ibanTransferService.listByUser(user.getId());
            return ResponseEntity.ok(transfers);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }

    /**
     * Автопідставлення даних отримувача за IBAN.
     */
    @GetMapping("/lookup/{iban}")
    public ResponseEntity<?> lookupByIban(@PathVariable String iban, Principal principal) {
        if (principal == null || principal.getName() == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        try {
            IbanTransfer transfer = ibanTransferRepository
                    .findFirstByIbanOrderByCreatedAtDesc(iban.toUpperCase())
                    .orElse(null);
            if (transfer == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(Map.of(
                    "recipientName", transfer.getRecipientName(),
                    "recipientIdn", transfer.getRecipientIdn()
            ));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
}
