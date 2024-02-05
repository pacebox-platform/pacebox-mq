package tech.mhuang.pacebox.mq.admin.external;

import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.consumer.bean.MqConsumerBean;

import java.util.List;

/**
 * 分片服务
 */
public interface BaseMqPartitionGeneratorService {

    /**
     * 分片生成
     *
     * @param consumerBean 消费者bean
     * @return 分片
     */
    default List<BasicDict> generator(MqConsumerBean consumerBean, BaseJsonService jsonConverter) {
        return null;
    }
}
