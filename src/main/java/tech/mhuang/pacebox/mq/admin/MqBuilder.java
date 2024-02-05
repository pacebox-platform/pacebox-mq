package tech.mhuang.pacebox.mq.admin;

import tech.mhuang.pacebox.core.builder.BaseBuilder;
import tech.mhuang.pacebox.mq.admin.bean.MqInfo;
import tech.mhuang.pacebox.mq.consumer.bean.MqConsumerBean;
import tech.mhuang.pacebox.mq.producer.bean.MqProducerBean;

/**
 * mq构造者类
 *
 * @author mhuang
 * @since 1.0.0
 */
public class MqBuilder implements BaseBuilder<MqFramework> {

    private final MqInfo mqInfo;

    public MqBuilder() {
        this.mqInfo = new MqInfo();
    }

    public MqBuilder enableProducer(Boolean enableProducer) {
        mqInfo.setEnableProducer(enableProducer);
        return this;
    }

    public MqBuilder enableConsumer(Boolean enableConsumer) {
        mqInfo.setEnableConsumer(enableConsumer);
        return this;
    }

    public MqBuilder bindProducer(String key, MqProducerBean value) {
        mqInfo.getProducerMap().put(key, value);
        return this;
    }

    public MqBuilder bindConsumer(String key, MqConsumerBean value) {
        mqInfo.getConsumerMap().put(key, value);
        return this;
    }

    public MqProducerBean.MqProducerBeanBuilder createProducerBuilder() {
        return MqProducerBean.builder();
    }

    public MqConsumerBean.MqConsumerBeanBuilder createConsumerBuilder() {
        return MqConsumerBean.builder();
    }

    @Override
    public MqFramework builder() {
        return new MqFramework(mqInfo);
    }
}
