package tech.mhuang.pacebox.mq.admin.external;

import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.client.DefaultConsumer;
import tech.mhuang.pacebox.mq.client.DefaultProducer;

/**
 * Kafka扩展服务
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface BaseMqExternal {

    /**
     * 对外提供创建生产者方式.
     *
     * @param key 产生的key
     * @return kafka生产者接口
     */
    default BaseMqProducer createProducer(String key, BaseJsonService jsonConverter) {
        return new DefaultProducer();
    }

    /**
     * 对外提供创建消费者方式
     *
     * @param key 产生的key
     * @return kafka消费者接口
     */
    default BaseMqConsumer createConsumer(String key, BaseJsonService jsonConverter) {
        return new DefaultConsumer();
    }
}
