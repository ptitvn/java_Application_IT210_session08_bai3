package com.fintech.controller;

import com.fintech.dto.WithdrawRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/withdraw")
public class WithdrawController {

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("withdrawRequest", new WithdrawRequest());
        return "withdraw-form";
    }

    @PostMapping("/submit")
    public String submitWithdraw(@Valid @ModelAttribute("withdrawRequest") WithdrawRequest request,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            return "withdraw-form"; // hiển thị lại form với lỗi
        }
        model.addAttribute("message", "Yêu cầu rút tiền hợp lệ!");
        return "withdraw-form";
    }
}
