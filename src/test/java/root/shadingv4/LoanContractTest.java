package root.shadingv4;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.shardingsphere.infra.hint.HintManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import root.shadingv4.entity.LoanContract;
import root.shadingv4.mapper.LoanContractMapper;

import java.util.List;

@SpringBootTest
public class LoanContractTest {
    @Autowired
    public LoanContractMapper mapper;
    @Test
    public void addData(){
        for (int i = 0; i < 10; i++) {
            LoanContract contract = new LoanContract();
            contract.setName("测试"+i);
            contract.setCustomerId(Long.parseLong(i+""));
            mapper.insert(contract);
        }
    }
    @Test
    public void queryData(){
        try (HintManager manager = HintManager.getInstance()){
                manager.addTableShardingValue("loan_contract","1");
            LambdaQueryWrapper<LoanContract> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(LoanContract::getLoanContractId,1216417095600832513L);
            List<LoanContract> loanContracts = mapper.selectList(queryWrapper);
            System.out.println(loanContracts);
        }

    }

}
