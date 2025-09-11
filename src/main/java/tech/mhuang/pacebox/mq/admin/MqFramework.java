package tech.mhuang.pacebox.mq.admin;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tech.mhuang.pacebox.core.check.CheckAssert;
import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.core.exception.BusinessException;
import tech.mhuang.pacebox.core.pool.BaseExecutor;
import tech.mhuang.pacebox.core.util.CollectionUtil;
import tech.mhuang.pacebox.core.util.StringUtil;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.admin.bean.MqInfo;
import tech.mhuang.pacebox.mq.admin.external.BaseMqConsumer;
import tech.mhuang.pacebox.mq.admin.external.BaseMqExternal;
import tech.mhuang.pacebox.mq.admin.external.BaseMqPartitionGeneratorService;
import tech.mhuang.pacebox.mq.admin.external.BaseMqProducer;
import tech.mhuang.pacebox.mq.consumer.bean.MqConsumerBean;
import tech.mhuang.pacebox.mq.global.constans.MqGlobal;
import tech.mhuang.pacebox.mq.producer.bean.MqProducerBean;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * mq平台
 *
 * @author mhuang
 * @since 1.0.0
 */
public class MqFramework {
    private static Logger logger = LoggerFactory.getLogger(MqFramework.class);
    private final MqInfo mqInfo;

    /**
     * 线程池（消费者使用）
     */
    private BaseExecutor executorService;

    /**
     * 提供生产、消费bean扩展（可自定义生产、消费处理等方式）
     */
    private BaseMqExternal mqExternal;

    private BaseMqPartitionGeneratorService mqPartitionGeneratorService;


    /**
     * 启动成功的生产者（可用于获取变更等进行处理）
     */
    private final Map<String, BaseMqProducer> successProducerMap = new ConcurrentHashMap<>();

    /**
     * 启动成功的消费者（可用于获取变更等进行处理）
     */
    private final Map<String, BaseMqConsumer> successConsumerMap = new ConcurrentHashMap<>();

    private final AtomicBoolean started = new AtomicBoolean(Boolean.FALSE);

    private BaseJsonService jsonConverter;

    public MqFramework(MqInfo mqInfo) {
        this.mqInfo = mqInfo;
    }

    public MqFramework executorService(BaseExecutor executorService) {
        this.executorService = executorService;
        return this;
    }

    public MqFramework mqPartitionGeneratorService(BaseMqPartitionGeneratorService mqPartitionGeneratorService) {
        this.mqPartitionGeneratorService = mqPartitionGeneratorService;
        return this;
    }

    public MqFramework mqExternal(BaseMqExternal mqExternal) {
        this.mqExternal = mqExternal;
        return this;
    }

    public MqFramework jsonConverter(BaseJsonService jsonService) {
        this.jsonConverter = jsonService;
        return this;
    }

    /**
     * 启动mq
     */
    public void start() {
        if (started.compareAndSet(false, true)) {
            logger.debug("startup mq client");

            if (mqExternal == null) {
                mqExternal = new BaseMqExternal() {
                };
            }
            if (mqInfo.isEnableProducer()) {
                logger.debug("startup mq producer");
                if (CollectionUtil.isEmpty(mqInfo.getProducerMap())) {
                    throw new BusinessException("mq producer invalid properties");
                }
                for (Map.Entry<String, MqProducerBean> entry : mqInfo.getProducerMap().entrySet()) {
                    String key = entry.getKey();
                    MqProducerBean value = entry.getValue();
                    if (value.isEnable()) {
                        logger.debug("loading mq producer[{}] config", key);
                        generatorProducer(key, value);
                        logger.debug("load mq producer[{}] config success", key);
                    }
                }
                logger.debug("start mq producer success");
            }
            if (mqInfo.isEnableConsumer()) {
                logger.debug("startup mq consumer");
                if (CollectionUtil.isEmpty(mqInfo.getConsumerMap())) {
                    throw new BusinessException("mq consumer invalid properties");
                }
                for (Map.Entry<String, MqConsumerBean> entry : mqInfo.getConsumerMap().entrySet()) {
                    String key = entry.getKey();
                    MqConsumerBean value = entry.getValue();
                    if (value.isEnable()) {
                        logger.debug("loading mq consumer[{}] config", key);
                        generatorConsumer(key, value);
                        logger.debug("load mq consumer[{}] config success", key);
                    }
                }
                logger.debug("start mq consumer success");
            }
            logger.debug("start mq client success");
            return;
        }
        throw new BusinessException("mq already started...");
    }

    /**
     * 停止mq
     */
    public void stop() {
        if (started.compareAndSet(true, false)) {
            logger.debug("stop mq client");

            mqInfo.getProducerMap().values().forEach(producer -> producer.setEnable(false));
            mqInfo.getConsumerMap().values().forEach(consumer -> consumer.setEnable(false));

            mqInfo.setEnableProducer(false);
            mqInfo.setEnableConsumer(false);

            successProducerMap.values().forEach(BaseMqProducer::stop);
            successConsumerMap.values().forEach(BaseMqConsumer::stop);

            successProducerMap.clear();
            successConsumerMap.clear();
            logger.debug("stop mq client success");
            return;
        }
        throw new BusinessException("mq already stopped...");
    }

    /**
     * 生成生产者
     *
     * @param key          生产者标识
     * @param producerBean 生产者配置
     */
    private void generatorProducer(String key, MqProducerBean producerBean) {
        if (StringUtil.isEmpty(mqInfo.getServers())) {
            CheckAssert.check(producerBean.getServers(), String.format("生产者%s:没有绑定对应的属性", key));
        }
        if (StringUtil.isEmpty(producerBean.getServers()) && StringUtil.isNotEmpty(mqInfo.getServers())) {
            producerBean.setServers(mqInfo.getServers());
        }
        BaseMqProducer mqProducer = mqExternal.createProducer(key,jsonConverter);
        mqProducer.execute(jsonConverter.toDict(producerBean));
        successProducerMap.put(key, mqProducer);
    }

    /**
     * 生成消费者
     *
     * @param key          消费者标识
     * @param consumerBean 消费者配置
     */
    private void generatorConsumer(String key, MqConsumerBean consumerBean) {
        if (StringUtil.isEmpty(consumerBean.getServers()) && StringUtil.isNotEmpty(mqInfo.getServers())) {
            consumerBean.setServers(mqInfo.getServers());
        }
        if (StringUtil.isEmpty(consumerBean.getServers())) {
            CheckAssert.check(consumerBean.getServers(), String.format("消费者%s:没有绑定对应实例", key));
        }
        CheckAssert.check(consumerBean.getTopic(), String.format("消费者%s:没有指定对应主题", key));
        CheckAssert.check(consumerBean.getInvokeBeanName(), String.format("消费者%s:没有指定对应的调用bean", key));
        CheckAssert.check(consumerBean.getInvokeMethodName(), String.format("消费者%s:没有指定对应的方法名", key));
        List<BasicDict> partionParamList = mqPartitionGeneratorService.generator(consumerBean, jsonConverter);
        if (CollectionUtil.isNotEmpty(partionParamList)) {
            partionParamList.forEach(partition -> {
                String createKey = partition.get(MqGlobal.PARTITION_ID, String.class);
                BaseMqConsumer mqConsumer = mqExternal.createConsumer(createKey, jsonConverter);
                mqConsumer.execute(partition);
                executorService.submit(mqConsumer);
                successConsumerMap.put(createKey, mqConsumer);
            });
        }
    }

    public static Logger getLogger() {
        return logger;
    }

    public static void setLogger(Logger logger) {
        MqFramework.logger = logger;
    }

    public MqInfo getMqInfo() {
        return mqInfo;
    }

    public BaseExecutor getExecutorService() {
        return executorService;
    }

    public void setExecutorService(BaseExecutor executorService) {
        this.executorService = executorService;
    }

    public BaseMqExternal getMqExternal() {
        return mqExternal;
    }

    public void setMqExternal(BaseMqExternal mqExternal) {
        this.mqExternal = mqExternal;
    }

    public BaseMqPartitionGeneratorService getMqPartitionGeneratorService() {
        return mqPartitionGeneratorService;
    }

    public void setMqPartitionGeneratorService(BaseMqPartitionGeneratorService mqPartitionGeneratorService) {
        this.mqPartitionGeneratorService = mqPartitionGeneratorService;
    }

    public Map<String, BaseMqProducer> getSuccessProducerMap() {
        return successProducerMap;
    }

    public Map<String, BaseMqConsumer> getSuccessConsumerMap() {
        return successConsumerMap;
    }

    public AtomicBoolean getStarted() {
        return started;
    }

    public BaseJsonService getJsonConverter() {
        return jsonConverter;
    }

    public void setJsonConverter(BaseJsonService jsonConverter) {
        this.jsonConverter = jsonConverter;
    }
}