package tech.mhuang.pacebox.mq.admin.external;

import tech.mhuang.pacebox.core.observer.BaseObServer;
import tech.mhuang.pacebox.mq.producer.bean.BaseMqSendResponseCallback;
import tech.mhuang.pacebox.mq.producer.bean.MqSendRequestMessage;
import tech.mhuang.pacebox.mq.producer.bean.MqSendResponseMessage;
import tech.mhuang.pacebox.mq.producer.bean.MqSendResponseSyncMessage;

import java.util.Map;

/**
 * 生产者接口
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface BaseMqProducer<K, V, T> extends BaseObServer<T> {

    /**
     * 添加或更新配置
     *
     * @param key   传入的key
     * @param value 设置的值
     */
    void setProperty(String key, Object value);

    /**
     * 添加或更新配置
     *
     * @param map 设置的map集合
     */
    void setProperty(Map<String, Object> map);

    void stop();

    MqSendResponseSyncMessage send(String topic, K key, V value);

    MqSendResponseSyncMessage send(MqSendRequestMessage message);

    void send(MqSendRequestMessage message, BaseMqSendResponseCallback callback);

    void send(String topic, K key, V value, BaseMqSendResponseCallback callback);

}