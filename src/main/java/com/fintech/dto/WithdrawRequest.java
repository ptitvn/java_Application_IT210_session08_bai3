package com.fintech.dto;

import com.fintech.annotation.MultipleOfTenThousand;

public class WithdrawRequest {

    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
