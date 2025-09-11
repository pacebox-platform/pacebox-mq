package tech.mhuang.pacebox.mq.producer.bean;


/**
 * 同步应答请求
 */

public class MqSendResponseSyncMessage {

    /**
     * 消息id
     */
    private String msgId;

    /**
     * 分片数
     */
    private int partition;

    /**
     * 主题
     */
    private String topic;

    /**
     * 位置
     */
    private long offset;

    /**
     * 时间
     */
    private long timestamp;

    private Throwable error;

    public String getMsgId() {
        return msgId;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public int getPartition() {
        return partition;
    }

    public void setPartition(int partition) {
        this.partition = partition;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public long getOffset() {
        return offset;
    }

    public void setOffset(long offset) {
        this.offset = offset;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public Throwable getError() {
        return error;
    }

    public void setError(Throwable error) {
        this.error = error;
    }
}
