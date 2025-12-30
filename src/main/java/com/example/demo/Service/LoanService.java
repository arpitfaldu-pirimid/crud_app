package com.example.demo.Service;

import com.example.demo.DTO.LoanInfoDTO;
import com.example.demo.Entity.Loan;
import com.example.demo.Entity.User;
import com.example.demo.Repository.LoanRepository;
import com.example.demo.Repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;

    public LoanService(LoanRepository loanRepository, UserRepository userRepository) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
    }

    public Loan createLoanForUser(Long userId, Loan loan) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        loan.setUser(user);
        loan.setstatus("PENDING");
        return loanRepository.save(loan);
    }

    public List<LoanInfoDTO> getLoansByStatus(String status) {
        status = status.trim().toUpperCase();
        if (!status.equals("PENDING") &&
                !status.equals("APPROVED") &&
                !status.equals("REJECTED")) {
            throw new IllegalArgumentException(
                    "Invalid status. Allowed values: PENDING, APPROVED, REJECTED");
        }
        List<Loan> loans = loanRepository.findByStatus(status);
        return loans.stream()
                .map(loan -> new LoanInfoDTO(
                        loan.getLid(),
                        loan.getUser().getName(),
                        loan.getUser().getEmail(),
                        loan.getAmount(),
                        loan.getStatus()
                ))
                .collect(Collectors.toList());
    }

    public void deleteLoanById(Long lid) {
        Loan loan = loanRepository.findById(lid).orElseThrow(() -> new RuntimeException("Loan not found"));
        loanRepository.delete(loan);
    }

    public Loan updateLoanAmount(Long lid, Loan updatedloan) {
        Loan loan = loanRepository.findById(lid).orElseThrow(() -> new RuntimeException("Loan not found"));
        loan.setAmount(updatedloan.getAmount());
        return loanRepository.save(loan);
    }
}