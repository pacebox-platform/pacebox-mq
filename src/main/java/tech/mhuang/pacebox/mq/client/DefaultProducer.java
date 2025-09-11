package tech.mhuang.pacebox.mq.client;

import tech.mhuang.pacebox.core.observer.ObserverType;
import tech.mhuang.pacebox.mq.admin.external.BaseMqProducer;
import tech.mhuang.pacebox.mq.producer.bean.BaseMqSendResponseCallback;
import tech.mhuang.pacebox.mq.producer.bean.MqSendRequestMessage;
import tech.mhuang.pacebox.mq.producer.bean.MqSendResponseSyncMessage;

import java.util.Map;

public class DefaultProducer implements BaseMqProducer {
    @Override
    public String getName() {
        return null;
    }

    @Override
    public ObserverType getType() {
        return null;
    }

    @Override
    public void execute(Object data) {

    }

    @Override
    public void setProperty(String key, Object value) {

    }

    @Override
    public void stop() {

    }

    @Override
    public MqSendResponseSyncMessage send(String topic, Object key, Object value) {
        return null;
    }

    @Override
    public MqSendResponseSyncMessage send(MqSendRequestMessage message) {
        return null;
    }

    @Override
    public void send(MqSendRequestMessage message, BaseMqSendResponseCallback callback) {

    }

    @Override
    public void send(String topic, Object key, Object value, BaseMqSendResponseCallback callback) {

    }


    @Override
    public void setProperty(Map map) {

    }
}
