package tech.mhuang.pacebox.mq.consumer.bean;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import tech.mhuang.pacebox.core.dict.BasicDict;

import java.io.Serializable;

/**
 * 消费者bean
 *
 * @author mhuang
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Builder
public class MqConsumerBean implements Serializable {

    /**
     * 组
     */
    private String group;

    /**
     * 链接地址
     */
    private String servers;

    /**
     * 是否开启消费者
     */
    private boolean enable;

    /**
     * 订阅的topic，多个主题逗号隔开
     */
    private String topic;

    /**
     * 订阅的tag
     */
    private String tag;

    /**
     * 拉取数据的间隔（毫秒）
     */
    private Long pull;

    /**
     * 扩展参数
     */
    private BasicDict extParam;


    /**
     * 自定义分片数
     */
    private Integer threadPartitionNum;

    /**
     * 消费的bean
     */
    private String invokeBeanName;

    /**
     * 消费的方法
     */
    private String invokeMethodName;

    /**
     * 消费后的回调方法名
     */
    private String invokeCallback;
}
