package tech.mhuang.pacebox.mq.admin.transaction;

/**
 * 事务监听器
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface MqTransactionListener {

    /**
     * 事务检查
     *
     * @param message 事务消息
     * @return true代表成功，false代表失败
     */
    boolean check(TransactionMessage message);

    /**
     * 事务执行
     *
     * @param message 事务消息
     * @return true代表成功，false代表失败
     */
    boolean execute(TransactionMessage message);
}
