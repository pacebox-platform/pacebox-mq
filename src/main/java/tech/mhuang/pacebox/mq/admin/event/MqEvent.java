package tech.mhuang.pacebox.mq.admin.event;

/**
 * mq 事件
 *
 * @author mhuang
 * @since 1.0.0
 */
public enum MqEvent {

    /**
     * 暂停
     */
    PAUSE,
    /**
     * 继续
     */
    PROCEED,
    /**
     * 销毁
     */
    DESTROY,
    /**
     * 创建
     */
    CREATE
}
