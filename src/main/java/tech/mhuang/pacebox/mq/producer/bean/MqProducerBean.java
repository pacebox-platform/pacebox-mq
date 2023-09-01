package tech.mhuang.pacebox.mq.producer.bean;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import tech.mhuang.pacebox.core.dict.BasicDict;

import java.io.Serializable;

@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(callSuper = false)
public class MqProducerBean implements Serializable {

    /**
     * 是否开启生产者
     */
    private boolean enable;

    /**
     * 链接地址
     */
    private String servers;

    /**
     * 组
     */
    @Builder.Default
    private String group = "default";

    /**
     * 发送超时时间(毫秒）
     */
    @Builder.Default
    private int sendMsgTimeout = 10 * 1000;

    /**
     * 重置失败次数
     */
    @Builder.Default
    private int retryWhenSendFailed = 3;

    /**
     * 扩展参数
     */
    private BasicDict extParam;
}
