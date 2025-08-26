package kr.co.example.gallery.account.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AccountLoginRequest {

  private String loginId;
  private String loginPw;
}
