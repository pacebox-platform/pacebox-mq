package tech.mhuang.pacebox.mq.consumer.bean;


import lombok.Data;
import lombok.EqualsAndHashCode;
import tech.mhuang.pacebox.core.builder.BaseBuilder;

import java.io.Serializable;

/**
 * mq接收消息对象
 *
 * @author mhuang
 * @since 1.0.0
 */

public class MqReceiveBean implements Serializable {

    /**
     * 接收主题
     */
    private String topic;

    /**
     * 接收的消息id
     */
    private String msgId;

    /**
     * 偏移
     */
    private long offset;

    /**
     * 分区
     */
    private int partition;

    /**
     * 时间戳
     */
    public long timestamp;

    /**
     * 消息key
     */
    private Object key;

    /**
     * 接收到的消息
     */
    private Object msg;


    public static class Builder implements BaseBuilder<MqReceiveBean> {
        private final MqReceiveBean bean;

        public Builder() {
            this.bean = new MqReceiveBean();
        }

        public Builder topic(String topic) {
            bean.setTopic(topic);
            return this;
        }

        public Builder msgId(String msgId) {
            bean.setMsgId(msgId);
            return this;
        }

        public Builder partition(int partition) {
            bean.setPartition(partition);
            return this;
        }

        public Builder timestamp(long timestamp) {
            bean.setTimestamp(timestamp);
            return this;
        }

        public Builder offset(long offset) {
            bean.setOffset(offset);
            return this;
        }

        public Builder key(Object key) {
            this.bean.setKey(key);
            return this;
        }

        public Builder msg(Object msg) {
            this.bean.setMsg(msg);
            return this;
        }


        @Override
        public MqReceiveBean builder() {
            return this.bean;
        }
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getMsgId() {
        return msgId;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public long getOffset() {
        return offset;
    }

    public void setOffset(long offset) {
        this.offset = offset;
    }

    public int getPartition() {
        return partition;
    }

    public void setPartition(int partition) {
        this.partition = partition;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public Object getKey() {
        return key;
    }

    public void setKey(Object key) {
        this.key = key;
    }

    public Object getMsg() {
        return msg;
    }

    public void setMsg(Object msg) {
        this.msg = msg;
    }
}