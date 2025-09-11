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

public class MqConsumerBean implements Serializable {

    /**
     * 组
     */
    private String group;

    /**
     * 链接地址
     */
    private String servers;

    private String username;

    private String password;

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

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getServers() {
        return servers;
    }

    public void setServers(String servers) {
        this.servers = servers;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public Long getPull() {
        return pull;
    }

    public void setPull(Long pull) {
        this.pull = pull;
    }

    public BasicDict getExtParam() {
        return extParam;
    }

    public void setExtParam(BasicDict extParam) {
        this.extParam = extParam;
    }

    public Integer getThreadPartitionNum() {
        return threadPartitionNum;
    }

    public void setThreadPartitionNum(Integer threadPartitionNum) {
        this.threadPartitionNum = threadPartitionNum;
    }

    public String getInvokeBeanName() {
        return invokeBeanName;
    }

    public void setInvokeBeanName(String invokeBeanName) {
        this.invokeBeanName = invokeBeanName;
    }

    public String getInvokeMethodName() {
        return invokeMethodName;
    }

    public void setInvokeMethodName(String invokeMethodName) {
        this.invokeMethodName = invokeMethodName;
    }

    public String getInvokeCallback() {
        return invokeCallback;
    }

    public void setInvokeCallback(String invokeCallback) {
        this.invokeCallback = invokeCallback;
    }
}
