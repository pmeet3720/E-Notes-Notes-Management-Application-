package com.royal.util;

import java.util.Comparator;

import com.royal.bean.UserNoteBean;

public class SortNoteByName implements Comparator<UserNoteBean>{

	@Override
	public int compare(UserNoteBean o1, UserNoteBean o2) {
		return o1.getTitle().compareTo(o2.getTitle());
	}

}
