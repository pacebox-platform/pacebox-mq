package tech.mhuang.pacebox.mq.producer.bean;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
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
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(callSuper = false)
public class MqSendRequestMessage implements Serializable {

    /**
     * 消息类型
     */
    @Builder.Default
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
}
