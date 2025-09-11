package tech.mhuang.pacebox.mq.admin.bean;

import tech.mhuang.pacebox.mq.consumer.bean.MqConsumerBean;
import tech.mhuang.pacebox.mq.producer.bean.MqProducerBean;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * mq基础配置
 *
 * @author mhuang
 * @since 1.0.0
 */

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
    private Map<String, MqProducerBean> producerMap = new ConcurrentHashMap<>();

    /**
     * 消费者信息对应多个或者单个
     */
    private Map<String, MqConsumerBean> consumerMap = new ConcurrentHashMap<>();

    public String getServers() {
        return servers;
    }

    public void setServers(String servers) {
        this.servers = servers;
    }

    public boolean isEnableProducer() {
        return enableProducer;
    }

    public void setEnableProducer(boolean enableProducer) {
        this.enableProducer = enableProducer;
    }

    public boolean isEnableConsumer() {
        return enableConsumer;
    }

    public void setEnableConsumer(boolean enableConsumer) {
        this.enableConsumer = enableConsumer;
    }

    public Map<String, MqProducerBean> getProducerMap() {
        return producerMap;
    }

    public void setProducerMap(Map<String, MqProducerBean> producerMap) {
        this.producerMap = producerMap;
    }

    public Map<String, MqConsumerBean> getConsumerMap() {
        return consumerMap;
    }

    public void setConsumerMap(Map<String, MqConsumerBean> consumerMap) {
        this.consumerMap = consumerMap;
    }
}