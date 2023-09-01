package tech.mhuang.pacebox.mq.producer.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * mq发送接收消息
 *
 * @author mhuang
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class MqSendResponseMessage implements Serializable {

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
}