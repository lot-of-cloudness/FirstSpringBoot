package com.example.firstproject.controller;

import com.example.firstproject.dto.MemberForm;
import com.example.firstproject.entity.Member;
import com.example.firstproject.repository.MemberRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Slf4j
@Controller
public class MemberController {
    @Autowired
    private MemberRepository memberRepository;

    @GetMapping("/join")
    public String joinPage() {
        return "members/new";
    }

    @PostMapping("/join")
    public String join(MemberForm memberForm) {
//        1. DTO를 엔티티로
        Member member = memberForm.toEntity();
        log.info(member.toString());

//        2. 엔티티를 DB에 저장
        Member joinMember = memberRepository.save(member);
        log.info(joinMember.toString());
        return "redirect:/members/" + joinMember.getId();
    }

    @GetMapping("/members/{id}")
    public String show(@PathVariable Long id, Model model){
//        1. 데이터 가져오기
        Member member = memberRepository.findById(id).orElse(null);

//        2. 가져온 데이터 모델에 등록
        model.addAttribute("member", member);
        return "members/show";
    }

    @GetMapping("/members")
    public String index(Model model){
        List<Member> membersEntityList = (List<Member>) memberRepository.findAll();
        model.addAttribute("members", membersEntityList);
        return "members/index";
    }

    @GetMapping("/members/{id}/edit")
    public String editMember(@PathVariable Long id, Model model){
        log.info("id = {}", id.toString());
        Member member = memberRepository.findById(id).orElse(null);
        log.info(member.toString());
        model.addAttribute("member", member);
        return "members/edit";
    }

    @PostMapping("/members/update")
    public String updateMember(MemberForm memberForm){
        log.info(memberForm.toString());
        Member memberEntity = memberForm.toEntity();
        log.info(memberEntity.toString());

        Member targetMember = memberRepository.findById(memberEntity.getId()).orElse(null);
        if(targetMember != null){ memberRepository.save(memberEntity);}

        return "redirect:/members/" + memberEntity.getId();
    }

    @GetMapping("/members/{id}/delete")
    public String deleteMember(@PathVariable Long id, RedirectAttributes rttr){
        log.info("회원 삭제 요청!");
        Member targetMember = memberRepository.findById(id).orElse(null);
        log.info(targetMember.toString());
        if(targetMember != null){
            memberRepository.delete(targetMember);
            rttr.addFlashAttribute("msg", "회원이 삭제되었습니다!!!");
        }
        return "redirect:/members";
    }
}
