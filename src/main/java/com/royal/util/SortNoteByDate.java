package com.royal.util;

import java.util.Comparator;

import com.royal.bean.UserNoteBean;

public class SortNoteByDate implements Comparator<UserNoteBean>{

	@Override
	public int compare(UserNoteBean o1, UserNoteBean o2) {
		return o2.getNotedate().compareTo(o1.getNotedate());
	}
	
}
