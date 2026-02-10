package cn.bugstack.ai.mcp.server.test.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class XxxResponse {

    @JsonProperty(required = true, value = "salary")
    @JsonPropertyDescription("工资")
    private String salary;

    @JsonProperty(required = true, value = "dayManHour")
    @JsonPropertyDescription("工时")
    private String dayManHour;

    @JsonProperty(required = true, value = "user")
    @JsonPropertyDescription("用户")
    private User user;

    @Data
    public static class User {
        private String userId;
        private String userName;
    }

    @Override
    public String toString() {
        return "XxxResponse{" +
                "salary='" + salary + '\'' +
                ", dayManHour='" + dayManHour + '\'' +
                '}';
    }
}
