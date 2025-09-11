package tech.mhuang.pacebox.mq.admin.transaction;

import tech.mhuang.pacebox.core.dict.BasicDict;


public class TransactionMessage {

    private String topic;
    private String transactionId;
    private String msgId;
    private String data;
    private BasicDict properties;

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getMsgId() {
        return msgId;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public BasicDict getProperties() {
        return properties;
    }

    public void setProperties(BasicDict properties) {
        this.properties = properties;
    }
}
