package bochkarev.MySecondTestAppSpringBoot.service;

import bochkarev.MySecondTestAppSpringBoot.model.Request;
import bochkarev.MySecondTestAppSpringBoot.util.DateTimeUtil;
import org.springframework.context.annotation.Primary;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Date;

@Primary
@Service
public class ModifySourceRequestService implements ModifyRequestService{

    @Override
    public void modify(Request request) {
        request.setSource("Source 1");
        request.setSystemTime(DateTimeUtil.getCustomFormat().format(new Date()));

        HttpEntity<Request> httpEntity = new HttpEntity<>(request);

        new RestTemplate().exchange("http://localhost:8084/feedback",
                HttpMethod.POST,
                httpEntity,
                new ParameterizedTypeReference<>() {
                });
    }
}
