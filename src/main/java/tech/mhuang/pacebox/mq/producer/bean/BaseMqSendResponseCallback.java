package tech.mhuang.pacebox.mq.producer.bean;

/**
 * mq发送消息异步回调
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface BaseMqSendResponseCallback {

    /**
     * 消息回调
     *
     * @param messsage 消息体
     * @param e        异常
     */
    void onCompletion(MqSendResponseMessage messsage, Throwable e);
}
