package tech.mhuang.pacebox.mq.admin.bean;

import lombok.Data;
import tech.mhuang.pacebox.mq.consumer.bean.MqConsumerBean;
import tech.mhuang.pacebox.mq.producer.bean.MqProducerBean;

import java.util.HashMap;
import java.util.Map;

/**
 * mq基础配置
 *
 * @author mhuang
 * @since 1.0.0
 */
@Data
public class MqInfo {

    /**
     * 主机
     */
    private String servers;

    /**
     * 开启生产者
     */
    private boolean enableProducer;

    /**
     * 开启消费者
     */
    private boolean enableConsumer;

    /**
     * 生产者信息，对应多个或单个
     */
    private Map<String, MqProducerBean> producerMap = new HashMap<>();

    /**
     * 消费者信息对应多个或者单个
     */
    private Map<String, MqConsumerBean> consumerMap = new HashMap<>();

}
