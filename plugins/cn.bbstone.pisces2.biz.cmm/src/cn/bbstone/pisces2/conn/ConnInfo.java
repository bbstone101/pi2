package cn.bbstone.pisces2.conn;

import java.util.ArrayList;
import java.util.List;

/**
 * Connection Information
 * 
 * @author bbstone
 *
 */
public class ConnInfo {

	private int serverPort;
	private String serverHost;
	private List<String> clientAddrList = new ArrayList<>();

	public int getServerPort() {
		return serverPort;
	}

	public void setServerPort(int serverPort) {
		this.serverPort = serverPort;
	}

	public String getServerHost() {
		return serverHost;
	}

	public void setServerHost(String serverHost) {
		this.serverHost = serverHost;
	}

	public List<String> getClientAddrList() {
		return clientAddrList;
	}

	public void setClientAddrList(List<String> clientAddrList) {
		this.clientAddrList = clientAddrList;
	}

}
