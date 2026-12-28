# 백엔드 단기 심화 10기 과제 제출 — 도메인 주도 설계(DDD), MSA, 상품, 주문, 결제 정산

교안: https://www.thinkpl.co/posts/95

## 제출 방법

1. 이 저장소를 본인 계정으로 fork 한 뒤 clone 합니다.
2. 시작 코드에서 1강부터 이어서 진행합니다.
3. 강의를 마칠 때마다 커밋하고 `main` 브랜치로 PR을 보냅니다.
4. 실행 결과 캡처를 PR 본문에 붙입니다.

## PR 규칙

- PR 이름: `[홍길동/완료] 0001`, `[홍길동/진행중] 0001`, `[홍길동/실패] 0001` 중 하나
- 다음 단계 PR을 보내기 전에 이전 PR을 close 합니다.

## 토스페이먼츠 테스트

1. [토스페이먼츠 개발자센터](https://developers.tosspayments.com/my/api-logs)에서 API 개별 연동용 테스트 키를 확인합니다.
2. 프로젝트 루트에 `.env`가 없으면 `.env.default`를 복사해 `.env`를 만듭니다. 테스트 시크릿 키는 서버의 `.env`에 있는 `TOSS_PAYMENTS_SECRET_KEY`에만 입력합니다.
3. [결제 시도 페이지](https://codepen.io/jangka44/debug/yyJBXaM)에서 테스트 클라이언트 키로 결제를 시작합니다. [결제 시도 소스 코드](https://codepen.io/jangka44/pen/yyJBXaM?editors=1000)를 참고하세요.
4. [최종 승인 페이지](https://codepen.io/jangka44/debug/GgqKEWV)와 [결제 실패 페이지](https://codepen.io/jangka44/debug/xbOKrdJ)는 결제 결과에 따라 이동하므로 직접 열지 않습니다. 동작은 [최종 승인 소스 코드](https://codepen.io/jangka44/pen/GgqKEWV?editors=1000)와 [결제 실패 소스 코드](https://codepen.io/jangka44/pen/xbOKrdJ?editors=1000)에서 확인할 수 있습니다.
5. 개발자센터의 API 로그와 테스트 결제 내역에서 결과를 확인합니다.
