package cn.bbstone.pisces2.ui.views.statusbar;

public enum OperationEnum {

	s1_initial("done initialize window."),
	
	s2_loading_server("server is starting..."),
	s2_loading_client("client is starting..."),
	
	s3_update_ui_after_startup("done update ui status after startup."),
	
	s4_done_startup_server("done server startup."),
	s4_done_startup_client("done client startup."),
	
	s5_client_connected("client connected."),
	
	s6_client_disconnected("client disconnected."),
	
	s7_config_updated("config updated"),
	
	Other("other");
	

	private String displayText;

	OperationEnum(String displayText) {
		this.displayText = displayText;
	}

	public String getDisplayText() {
		return this.displayText;
	}

}
