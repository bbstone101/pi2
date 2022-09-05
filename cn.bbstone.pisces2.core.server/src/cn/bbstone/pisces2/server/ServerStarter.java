package cn.bbstone.pisces2.server;

import cn.bbstone.pisces2.listener.IListenerRegister;
import cn.bbstone.pisces2.server.base.DefaultListenerRegister;

public class ServerStarter {
	static FileServer server;
    public static void main(String[] args) {
        startup(new DefaultListenerRegister());
    }
    
    public static void startup(IListenerRegister listenerRegister) {
    	long maxMem = Runtime.getRuntime().maxMemory()/(1024*1024);
        if (maxMem < 32) {// 32MB
            throw new RuntimeException("memory minimal 32 MB.");
        }
        server = new FileServer();
        server.startup(listenerRegister);
    }
    
    public static void shutdown() {
    	if (server != null)
    		server.shutdown();
    }
}
