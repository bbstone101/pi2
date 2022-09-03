package cn.bbstone.pisces2.client.executor;

import cn.bbstone.pisces2.client.FileClient;

public class ClientExecutor implements Runnable{

    @Override
    public void run() {
        FileClient fileClient = new FileClient();
        fileClient.startup();
    }
}
