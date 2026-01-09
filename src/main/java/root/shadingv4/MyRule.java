package root.shadingv4;

import org.apache.shardingsphere.sharding.api.sharding.hint.HintShardingAlgorithm;
import org.apache.shardingsphere.sharding.api.sharding.hint.HintShardingValue;

import java.util.*;
import java.util.stream.Collectors;

public class MyRule implements HintShardingAlgorithm<Long> {
    @Override
    public void init(Properties properties) {

    }

    @Override
    public String getType() {
        return "CUSTOM_HINT";
    }

    @Override
    public Properties getProps() {
        return new Properties();
    }

    @Override
    public Collection<String> doSharding(Collection<String> availableTargetNames, HintShardingValue<Long> shardingValue) {
        System.out.println("进来了");
        // 根据customer_id取模2来决定表名，这里简化处理，直接返回所有可用表

        Optional<Long> first = shardingValue.getValues().stream().findFirst();
        if(first.isPresent()) {
            return Collections.singletonList(shardingValue.getLogicTableName() + "_" + first.get());
        }
        return availableTargetNames;
    }
}
