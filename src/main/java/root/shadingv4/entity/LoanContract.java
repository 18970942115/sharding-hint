package root.shadingv4.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("loan_contract")
public class LoanContract {

    private Long customerId;
    private Long loanContractId;
    private String name;
}
