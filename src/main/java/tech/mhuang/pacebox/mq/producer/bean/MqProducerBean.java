package tech.mhuang.pacebox.mq.producer.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;
import tech.mhuang.pacebox.core.dict.BasicDict;

import java.io.Serializable;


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
     * 账号
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 组
     */
    private String group = "default";

    /**
     * 发送超时时间(毫秒）
     */
    private int sendMsgTimeout = 10 * 1000;

    /**
     * 重置失败次数
     */
    private int retryWhenSendFailed = 3;

    /**
     * 扩展参数
     */
    private BasicDict extParam;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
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

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public int getSendMsgTimeout() {
        return sendMsgTimeout;
    }

    public void setSendMsgTimeout(int sendMsgTimeout) {
        this.sendMsgTimeout = sendMsgTimeout;
    }

    public int getRetryWhenSendFailed() {
        return retryWhenSendFailed;
    }

    public void setRetryWhenSendFailed(int retryWhenSendFailed) {
        this.retryWhenSendFailed = retryWhenSendFailed;
    }

    public BasicDict getExtParam() {
        return extParam;
    }

    public void setExtParam(BasicDict extParam) {
        this.extParam = extParam;
    }
}
