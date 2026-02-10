package com.codegnan.service;

import com.codegnan.model.Notice;
import com.codegnan.exception.NoticeNotFoundException;
import java.util.List;

public interface NoticeService {
    int addNotice(Notice notice) throws NoticeNotFoundException;
    List<Notice> getAllNotices() throws NoticeNotFoundException;
    int updateNotice(Notice notice) throws NoticeNotFoundException;
    int deleteNotice(int id) throws NoticeNotFoundException;
}
