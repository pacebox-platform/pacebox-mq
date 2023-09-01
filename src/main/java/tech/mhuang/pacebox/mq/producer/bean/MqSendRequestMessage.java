package tech.mhuang.pacebox.mq.producer.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Map;

/**
 * 发送消息的数据集
 *
 * @author mhuang
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class MqSendRequestMessage implements Serializable {

    /**
     * 主题
     */
    private String topic;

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

    /**
     * 扩展参数支持
     */
    private Map<String, String> properties;
}
