package tech.mhuang.pacebox.mq.admin.external;

import com.alibaba.fastjson2.JSONObject;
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
    default List<JSONObject> generator(MqConsumerBean consumerBean) {
        return null;
    }
}
