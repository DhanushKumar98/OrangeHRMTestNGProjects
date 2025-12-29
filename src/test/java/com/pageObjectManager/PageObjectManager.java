package com.pageObjectManager;

import com.PageObjectModel.LoginTest;
import com.utility.FileReaderManager;

public class PageObjectManager {
	
	private FileReaderManager fileReaderManager;
	private LoginTest loginTestPage;
	
	
	public FileReaderManager getFileReaderManager() {
		if(fileReaderManager == null) {
			fileReaderManager = new FileReaderManager();
		}
		return fileReaderManager;
	}
	public LoginTest getLoginTestPage() {
		if(loginTestPage == null) {
			loginTestPage = new LoginTest();
		}
		return loginTestPage;
	}
	
	
	
	
	
	

}
