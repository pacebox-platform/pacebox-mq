package tech.mhuang.pacebox.mq.client;

import tech.mhuang.pacebox.core.reflect.BaseReflectInvoke;
import tech.mhuang.pacebox.mq.admin.external.BaseMqConsumer;

public class DefaultConsumer implements BaseMqConsumer {

    @Override
    public BaseMqConsumer invoke(BaseReflectInvoke invoke) {
        return null;
    }

    @Override
    public void execute(Object data) {

    }

    @Override
    public void stop() {

    }

    @Override
    public void run() {

    }
}
