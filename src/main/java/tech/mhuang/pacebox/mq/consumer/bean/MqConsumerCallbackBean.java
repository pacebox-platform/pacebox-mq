package tech.mhuang.pacebox.mq.consumer.bean;


import java.io.Serializable;

/**
 * 消息接收完成后回调
 *
 * @author mhuang
 * @since 1.0.0
 */
public class MqConsumerCallbackBean implements Serializable {

    private String topic;

    private Integer partition;

    private Long offset;

    private Exception exception;

    public MqConsumerCallbackBean() {
    }

    public MqConsumerCallbackBean(String topic, Integer partition, Long offset, Exception exception) {
        this.topic = topic;
        this.partition = partition;
        this.offset = offset;
        this.exception = exception;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public Integer getPartition() {
        return partition;
    }

    public void setPartition(Integer partition) {
        this.partition = partition;
    }

    public Long getOffset() {
        return offset;
    }

    public void setOffset(Long offset) {
        this.offset = offset;
    }

    public Exception getException() {
        return exception;
    }

    public void setException(Exception exception) {
        this.exception = exception;
    }
}
