package tech.mhuang.pacebox.mq.consumer.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 消息接收完成后回调
 */
@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@NoArgsConstructor
public class MqConsumerCallbackBean implements Serializable {

    private String topic;

    private Integer partition;

    private Long offset;

    private Exception exception;
}
