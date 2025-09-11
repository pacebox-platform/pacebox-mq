package tech.mhuang.pacebox.mq.global.constans;

/**
 * message type
 *
 * @author mhuang
 * @since 1.0.0
 */
public enum MsgType {

    /**
     * 普通消息
     */
    NORMAL,
    /**
     * 顺序
     */
    FIFO,
    /**
     * 延迟
     */
    DELAY,
    /**
     * 事务
     */
    TRANS
}
