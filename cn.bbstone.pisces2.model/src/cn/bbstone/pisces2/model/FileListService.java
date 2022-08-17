package cn.bbstone.pisces2.model;

import java.util.List;

public interface FileListService {
	
	public List<FileListItem> findAll();
	
	public int itemCount();
}
