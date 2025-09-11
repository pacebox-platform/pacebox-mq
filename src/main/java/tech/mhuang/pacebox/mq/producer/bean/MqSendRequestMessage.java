package tech.mhuang.pacebox.mq.producer.bean;

import tech.mhuang.pacebox.mq.admin.transaction.MqTransactionListener;
import tech.mhuang.pacebox.mq.global.constans.MsgType;

import java.io.Serializable;
import java.util.Map;

/**
 * 发送消息的数据集
 *
 * @author mhuang
 * @since 1.0.0
 */
public class MqSendRequestMessage implements Serializable {

    /**
     * 消息类型
     */
    private MsgType msgType = MsgType.NORMAL;
    /**
     * 主题
     */
    private String topic;

    /**
     * key
     */
    private String key;

    /**
     * tag
     */
    private String tag;

    /**
     * 内容
     */
    private String body;

    /**
     * 分片数
     */
    private int partition;

    /**
     * 发送时间
     */
    private long timestamp;

    private String arg;

    private MqTransactionListener transactionListener;
    /**
     * 扩展参数支持
     */
    private Map<String, String> properties;

    public MsgType getMsgType() {
        return msgType;
    }

    public void setMsgType(MsgType msgType) {
        this.msgType = msgType;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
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

    public String getArg() {
        return arg;
    }

    public void setArg(String arg) {
        this.arg = arg;
    }

    public MqTransactionListener getTransactionListener() {
        return transactionListener;
    }

    public void setTransactionListener(MqTransactionListener transactionListener) {
        this.transactionListener = transactionListener;
    }

    public Map<String, String> getProperties() {
        return properties;
    }

    public void setProperties(Map<String, String> properties) {
        this.properties = properties;
    }
}
