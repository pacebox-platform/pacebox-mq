package tech.mhuang.pacebox.mq.admin.external;

import tech.mhuang.pacebox.core.reflect.BaseReflectInvoke;

/**
 * 消费者接口
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface BaseMqConsumer<T> extends Runnable {

    /**
     * 回调的消费者
     *
     * @param invoke 反射调用抽象
     * @return 消费者
     */
    BaseMqConsumer<T> invoke(BaseReflectInvoke invoke);

    /**
     * 执行
     *
     * @param data 数据
     */
    void execute(T data);

    void stop();
}