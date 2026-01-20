package com.group.libraryapp.controller.calculator;

import com.group.libraryapp.dto.calculator.request.CalculatorAddRequest;
import com.group.libraryapp.dto.calculator.request.CalculatorMultiplyRequest;
import org.springframework.web.bind.annotation.*;

@RestController //api를 개발하려는 클래스에는 api의 진입 지점으로!
public class CalculatorController {

    @GetMapping("/add") // GET/add
    public int addTwoNumbers(CalculatorAddRequest request) { //쿼리를 통해 데이터를 연결할 때 사용
        return request.getNumber1() + request.getNumber2();
    }

    @PostMapping("/multiply") //post /multiply
    public int multiplyTwoNumbers(@RequestBody CalculatorMultiplyRequest request) {
        return request.getNumber1() * request.getNumber2();
    }
}
