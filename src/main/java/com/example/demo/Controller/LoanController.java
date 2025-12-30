package com.example.demo.Controller;

import com.example.demo.DTO.LoanInfoDTO;
import com.example.demo.Entity.Loan;
import com.example.demo.Service.LoanService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/apply/{userId}")
    public Loan applyLoan(@PathVariable Long userId,@RequestBody Loan loan) {
        return loanService.createLoanForUser(userId, loan);
    }

    @GetMapping("/status/{status}")
    public List<LoanInfoDTO> getLoansByStatus(@PathVariable String status) {
        return loanService.getLoansByStatus(status);
    }

    @DeleteMapping("/{lid}")
    public void deleteLoan(@PathVariable Long lid) {
        loanService.deleteLoanById(lid);
    }

    @PutMapping("/{lid}")
    public Loan updateLoanAmount(@PathVariable Long lid,@RequestBody Loan loan) {
        return loanService.updateLoanAmount(lid, loan);
    }
}