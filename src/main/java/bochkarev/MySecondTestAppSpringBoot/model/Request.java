package bochkarev.MySecondTestAppSpringBoot.model;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Request {

    @Pattern(regexp = "^.{1,32}$")
    @Pattern(regexp = "^(?!123$).*")
    @NotBlank
    private String uid;

    @Pattern(regexp = "^.{1,32}$")
    @NotBlank
    private String operationUid;

    private Systems systemName;

    @NotBlank
    private String systemTime;
    private String source;

    @Min(1)
    @Max(100000)
    private int communicationId;

    private int templateId;
    private int productCode;
    private int smsCode;

    @Override
    public String toString(){
        return "{" +
                "uid='" + uid + '\'' +
                ", operationUid='" + operationUid + '\'' +
                ", systemName='" + systemName.getName() + '\'' +
                ", systemTime='" + systemTime + '\'' +
                ", source='" + source + '\"' +
                ", communicationId=" + communicationId +
                ", templateId=" + templateId +
                ", productCode=" + productCode +
                ", smsCode=" + smsCode +
                '}' ;
    }
}