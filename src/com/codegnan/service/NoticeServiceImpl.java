package com.codegnan.service;

import com.codegnan.dao.NoticeDao;
import com.codegnan.dao.NoticeDaoImpl;
import com.codegnan.model.Notice;
import com.codegnan.exception.NoticeNotFoundException;

import java.util.List;

public class NoticeServiceImpl implements NoticeService {

    private NoticeDao dao = new NoticeDaoImpl();

    @Override
    public int addNotice(Notice notice) throws NoticeNotFoundException {
        return dao.addNotice(notice);
    }

    @Override
    public List<Notice> getAllNotices() throws NoticeNotFoundException {
        return dao.getAllNotices();
    }

    @Override
    public int updateNotice(Notice notice) throws NoticeNotFoundException {
        return dao.updateNotice(notice);
    }

    @Override
    public int deleteNotice(int id) throws NoticeNotFoundException {
        return dao.deleteNotice(id);
    }
}
