package cn.bbstone.pisces2.service;

import java.util.List;

import cn.bbstone.pisces2.model.FileListItem;

public interface FileListService {
	
	public List<FileListItem> findAll();
	
	public int itemCount();
}
