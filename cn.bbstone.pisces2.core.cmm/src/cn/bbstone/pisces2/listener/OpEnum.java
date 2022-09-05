package cn.bbstone.pisces2.listener;

public enum OpEnum {
	
	loading_file_list("loading file list ..."),
	
	
	s101_server_shutdown("server is shutdonw."),
	s101_client_shutdown("client is shutdonw."),
	
	
    s1_initial("done initialize window."),

    s2_loading_server("server is starting..."),
    s2_loading_client("client is starting..."),

    s3_update_ui_savepoint_after_startup("done loading savepoint ui data after startup."),
    s3_update_ui_after_startup("done update ui status after startup."),

    s4_done_startup_server("done server startup."),
    s4_done_startup_client("done client startup."),

    s5_client_connected("client connected."),
    s6_client_disconnected("client disconnected."),
    s7_config_updated("config updated"),
    
    s99_server_shutdown("server shutdown."),
    s99_cient_shutdown("client shutdown."),

    Other("other");


    private String displayText;

    OpEnum(String displayText) {
        this.displayText = displayText;
    }

    public String getDisplayText() {
        return this.displayText;
    }

}
