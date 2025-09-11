package tech.mhuang.pacebox.mq.producer.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 同步应答请求
 */
@Data
@EqualsAndHashCode(callSuper = false)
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
}
