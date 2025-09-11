package tech.mhuang.pacebox.mq.admin.transaction;

import lombok.Data;
import tech.mhuang.pacebox.core.dict.BasicDict;


@Data
public class TransactionMessage {

    private String topic;
    private String transactionId;
    private String msgId;
    private String data;
    private BasicDict properties;
}
