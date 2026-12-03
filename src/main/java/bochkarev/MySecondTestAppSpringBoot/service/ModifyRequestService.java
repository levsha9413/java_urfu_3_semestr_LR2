package bochkarev.MySecondTestAppSpringBoot.service;


import bochkarev.MySecondTestAppSpringBoot.model.Request;
import org.springframework.stereotype.Service;

@Service
public interface ModifyRequestService {
    void modify(Request request);
}
