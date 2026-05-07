package github.comioko.common.controller;

import github.comioko.common.dto.TestCreateRequest;
import github.comioko.common.exception.BizException;
import github.comioko.common.exception.ErrorCode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * @author comioko
 * @version 1.0
 * @className ErrorTestController
 * @since 1.0
 */
@RestController
@RequestMapping("/api/test/errors")
@Validated
public class ErrorTestController {

    @PostMapping("/validation")
    public Map<String, Object> testValidation(@Valid @RequestBody TestCreateRequest request){
        return Map.of(
                "title",request.title(),
                "content",request.content()
        );
    }
    @GetMapping("/biz")
    public Map<String, Object> testBiz() {
        throw new BizException(ErrorCode.BAD_REQUEST, "这是一个测试业务异常");
    }

    @GetMapping("/path/{id}")
    public Map<String, Object> testPath(
            @PathVariable
            @Min(value = 1, message = "id 必须大于等于 1")
            Long id
    ) {
        return Map.of("id", id);
    }

    @GetMapping("/crash")
    public Map<String, Object> testCrash() {
        throw new RuntimeException("模拟系统异常");
    }

}
