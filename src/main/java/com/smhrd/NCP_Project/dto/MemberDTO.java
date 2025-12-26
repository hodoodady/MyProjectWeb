package com.smhrd.NCP_Project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MemberDTO {
    
    // 번호
    private int num;
    // 이름
    private String name;
    // 나이
    private int age;
    // 성별
    private String gender;
    // 연락처
    private String phone;
    
}
