package com.vitrana.service;

import com.vitrana.userDaoApi.entity.UserViewEntity;
import com.vitrana.userDaoApi.repository.IUserViewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TestService {

    @Autowired
    private IUserViewRepository userViewRepository;

    public String getUserNameById(Integer userId) {
        UserViewEntity user = userViewRepository.findByUserId(userId);
        return user != null ? user.getUserName() : null;
    }
}
