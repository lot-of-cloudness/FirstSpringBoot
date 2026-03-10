INSERT INTO article(title, content) VALUES('가가가', '1111');
INSERT INTO article(title, content) VALUES('나나나', '2222');
INSERT INTO article(title, content) VALUES('다다다', '3333');

-- 11장 셀프체크 데이터 추가
INSERT INTO coffee(name, price) VALUES('아메리카노', '4500');
INSERT INTO coffee(name, price) VALUES('라떼', '5000');
INSERT INTO coffee(name, price) VALUES('카페 모카', '5500');

-- article 테이블에 데이터 추가
INSERT INTO article(title, content) VALUES ('당신의 인생 영화는?', '댓글 고고');
INSERT INTO article(title, content) VALUES ('당신의 소울 푸드는?', '댓글 고고');
INSERT INTO article(title, content) VALUES ('당신의 취미는?', '댓글 고고고');

-- 4번 게시글의 댓글 추가
INSERT INTO comment(article_id, nickname, body) VALUES (4, 'park', '왕과 사는 남자');
INSERT INTO comment(article_id, nickname, body) VALUES (4, 'HA', '아마겟돈');
INSERT INTO comment(article_id, nickname, body) VALUES (4, 'Kim', '쇼생크 탈출');

-- 5번 글의 댓글
INSERT INTO comment(article_id, nickname, body) VALUES (5, 'park', '치킨');
INSERT INTO comment(article_id, nickname, body) VALUES (5, 'HA', '샤브샤브');
INSERT INTO comment(article_id, nickname, body) VALUES (5, 'Kim', '초밥');

-- 6번 글의 댓글
INSERT INTO comment(article_id, nickname, body) VALUES (6, 'park', '조깅');
INSERT INTO comment(article_id, nickname, body) VALUES (6, 'HA', '유튜브 시청');
INSERT INTO comment(article_id, nickname, body) VALUES (6, 'Kim', '독서');