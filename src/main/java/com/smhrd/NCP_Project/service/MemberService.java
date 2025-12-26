package com.smhrd.NCP_Project.service;

import com.smhrd.NCP_Project.dto.MemberDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MemberService {

    private ArrayList<MemberDTO> list = new ArrayList<MemberDTO>();
    // 회원번호
    private int cnt = 0;


    public MemberService(){
        MemberDTO m1 = new MemberDTO(++cnt, "고선아", 20, "여자", "010-1111-2222");
        MemberDTO m2 = new MemberDTO(++cnt, "오지윤", 21, "여자", "010-3333-4444");
        MemberDTO m3 = new MemberDTO(++cnt, "고민성", 22, "남자", "010-5555-6666");
        MemberDTO m4 = new MemberDTO(++cnt, "박병관", 23, "남자", "010-7777-8888");

        list.add(m1);
        list.add(m2);
        list.add(m3);
        list.add(m4);
    }

    // 전체 회원조회 기능
    public ArrayList<MemberDTO> memberList(){
        return list;
    }

    public void memberDelete(int num) {
        for(int i = 0; i < list.size(); i++){
            if( list.get(i).getNum() == num ){
                list.remove(i);
            }
        }
    }

    public void memberInsert(MemberDTO dto) {
        dto.setNum(++cnt);
        list.add(dto);
    }
}
