package tech.mhuang.pacebox.mq.admin.external;

import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.core.util.CollectionUtil;
import tech.mhuang.pacebox.core.util.StringUtil;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.admin.event.MqEvent;
import tech.mhuang.pacebox.mq.consumer.bean.MqConsumerBean;
import tech.mhuang.pacebox.mq.global.constans.MqGlobal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        List<BasicDict> result = new ArrayList<>();
        Map map = jsonConverter.toMap(consumerBean);
        String[] topics = StringUtil.split(consumerBean.getTopic(), ",");
        if (CollectionUtil.isNotEmpty(topics)) {
            for (String topic : topics) {
                initTopic(map, topic, consumerBean, result);
            }
        }
        return result;
    }
    private static void initTopic(Map<String, Object> props, String topic, MqConsumerBean consumerBean, List result) {
        //解决除数为0的情况下
        Map<String, Object> cloneProps = new HashMap<>(props);
        cloneProps.put("group.id", "1"+"-group-"+ topic);
        result.add(initPartition(cloneProps, topic, consumerBean));
    }
    private static BasicDict initPartition(Map<String, Object> props,String topic, MqConsumerBean consumerBean) {
        BasicDict params = new BasicDict(8);
        params.put(MqGlobal.ACTION, MqEvent.CREATE);
        params.put(MqGlobal.TOPIC, topic);
        params.put(MqGlobal.PARTITION_ID, props.get("group.id"));
        params.put("consumerMap", props);
        params.put("consumerBean", consumerBean);
        return params;
    }
}
