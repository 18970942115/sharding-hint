package root.shadingv4;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import root.shadingv4.entity.LoanContract;
import root.shadingv4.mapper.LoanContractMapper;

import java.util.List;

@Component
public class OnceTestService implements CommandLineRunner {

    @Autowired
    public LoanContractMapper mapper;

    @Override
    public void run(String... args) throws Exception {
        LambdaQueryWrapper<LoanContract> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LoanContract::getLoanContractId,1216417095600832513L);
        List<LoanContract> loanContracts = mapper.selectList(queryWrapper);
        System.out.println(loanContracts);
    }
}
