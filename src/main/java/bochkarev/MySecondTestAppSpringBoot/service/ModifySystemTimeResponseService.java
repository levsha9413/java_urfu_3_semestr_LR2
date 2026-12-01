package bochkarev.MySecondTestAppSpringBoot.service;

import bochkarev.MySecondTestAppSpringBoot.model.Response;
import bochkarev.MySecondTestAppSpringBoot.util.DateTimeUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@Qualifier("ModifySystemTimeResponseService")
public class ModifySystemTimeResponseService
        implements ModifyResponseService {
    @Override
    public Response modify(Response response){

        response.setSystemTime(DateTimeUtil.getCustomFormat().
                format(new Date()));
        return response;
    }
}
