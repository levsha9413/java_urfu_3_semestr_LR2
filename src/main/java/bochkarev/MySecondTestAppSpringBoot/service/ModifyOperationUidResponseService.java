package bochkarev.MySecondTestAppSpringBoot.service;

import bochkarev.MySecondTestAppSpringBoot.model.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Slf4j
@Service
@Qualifier("ModifyOperationUidResponceService")
public class ModifyOperationUidResponseService
        implements ModifyResponseService {


    @Override
    public Response modify(Response response){
        log.info("Генерация UID для Response");
        UUID uuid = UUID.randomUUID();
        response.setOperationUid(uuid.toString());
        return response;
    }

}
