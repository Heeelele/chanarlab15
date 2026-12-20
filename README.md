# Лаб 15 · Git workflow, PR review, CI

**С.Төгөлдөр · B232270801**  
F.CSA313 · Ганцаарчилсан хувилбар

## Ажлын орчин

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.10.2 (61b8bc355f4c4325463c22aa9afe4e7811a290f8)
Maven home: C:\Users\Dell\Tools\apache-maven-3.10.2
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot
Default locale: en_US, platform encoding: Cp1252, time zone: Asia/Ulaanbaatar
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## 1. Main салбарын хамгаалалт

[Starter build](https://github.com/Heeelele/chanarlab15/actions/runs/50614247204/job/156177297614) тэнцсэний дараа [Protect main](https://github.com/Heeelele/chanarlab15/rules/30041743) дүрмийг идэвхжүүлэв.

- Зорилтот салбар нь `refs/heads/main`. Дүрмийг алгасах эрхтэй хэрэглэгч байхгүй.
- Зөвхөн PR-аар нэгтгэнэ. Ганцаарчилсан хувилбар тул шаардах approval тоо 0.
- GitHub Actions-ийн `build` амжилттай дууссан, салбар main-тай шинэчлэгдсэн байх ёстой.
- Force push болон хамгаалагдсан салбарыг устгахыг хориглосон.

Шууд push хийх [туршилтын хариу](results/direct-push-rejected.txt) дараах байдалтай байв.

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## 2. Үржүүлэх ба хуваах

[PR #1](https://github.com/Heeelele/chanarlab15/pull/1) · [GitHub build](https://github.com/Heeelele/chanarlab15/actions/runs/50614426591/job/156177874927) · [AI шалгалт](review-ai.md)

`mvn -B verify` ажиллуулахад Checkstyle нь үндсэн болон тестийн кодыг шалгана. Surefire нь JUnit тестүүдийг ажиллуулна. JaCoCo шугамын хамралт 80%-д хүрсэн эсэхийг шалгана.

| Хувилбар | Checkstyle зөрчил | Тэнцсэн тест | JaCoCo |
|---|---:|---:|---|
| [Starter](results/mvn-verify-start.txt) | 0 | 4 | Тэнцсэн |
| [PR #1 анхны код](results/mvn-verify-pr1.txt) | 0 | 11 | Тэнцсэн |

Хуваагчийн −1, 0, 1 заагийг шалгав. Тэгээр хуваахад IllegalArgumentException шидэж, “0-д хуваах боломжгүй” гэж мэдээлнэ. Бүхэл хуваалтаар −7 / 2 нь −3 болно.

## 3. PR #1-ийн review

[Өөрийн review](https://github.com/Heeelele/chanarlab15/pull/1#pullrequestreview-6429976017) хийхээс өмнө PR нээснээс хойш нэг цаг гаруй завсарлав. Оюутны өгсөн саналуудыг Codex Java кодын мөрүүдтэй холбож, зөвшөөрлийн дагуу GitHub-д нийтэлсэн. Тэгээр хуваах тохиолдлыг өмнөх `divideByZeroThrows` тест шалгаж байсан тул дахин нэмээгүй.

Олдвор | Checklist-ийн чиглэл | Авторын хариу
---|---|---
[Тэг хүртвэр](https://github.com/Heeelele/chanarlab15/pull/1#discussion_r4992775367) | Тест | 0 / 5 = 0 гэсэн тусдаа тест нэмэв.
[Бутархай хариу](https://github.com/Heeelele/chanarlab15/pull/1#discussion_r4992775371) | Зөв байдал | −7 / 2 = −3 дээр 7 / 2 = 3 тохиолдлыг нэмж таслалтын чиглэлийг шалгав.
[Тэмдгийн хослол](https://github.com/Heeelele/chanarlab15/pull/1#discussion_r4992775373) | Тест | −7-г −1 болон 1-д хувааж дөрвөн хослолыг гүйцээв.
AI · int хязгаар | Зөв байдал | Хэтрэлтэд үржвэрийн доод 32 бит үлдэхийг Javadoc-д тодруулав.
AI · сөрөг хуваарь | Тест | 7 / −2 = −3 тохиолдол нэмэв.

[AI-ийн хоёр саналд өгсөн хариу](https://github.com/Heeelele/chanarlab15/pull/1#issuecomment-7886088303) · [Засварын дараах 14 тест](results/mvn-verify-pr1-review.txt) · [Ногоон build](https://github.com/Heeelele/chanarlab15/actions/runs/50620757053/job/156197637787) · [Squash merge](https://github.com/Heeelele/chanarlab15/commit/d408c61)

## 4. Хувь тооцох үйлдэл ба CI

[PR #2](https://github.com/Heeelele/chanarlab15/pull/2) дээрх `percentOf(a, b)` нь a тоо b-ийн хэдэн хувь болохыг бодно. Хуваарь тэг үед зааврын дагуу 0 буцаана.

Commit ба GitHub build | Локал лог | Үр дүн
---|---|---
[83b6526](https://github.com/Heeelele/chanarlab15/actions/runs/50620864543/job/156197968103) | [Checkstyle](results/pr2-1-checkstyle.txt) | Унасан · `You have 6 Checkstyle violations.`
[e2debb7](https://github.com/Heeelele/chanarlab15/actions/runs/50620935485/job/156198191640) | [JaCoCo](results/pr2-2-coverage.txt) | Унасан · `lines covered ratio is 0.70, but expected minimum is 0.80`
[398f5e4](https://github.com/Heeelele/chanarlab15/actions/runs/50621040585/job/156198523435) | [Бүх шалгалт](results/pr2-3-green.txt) | 17 тест тэнцсэн · `All coverage checks have been met.`

[Өөрийн review](https://github.com/Heeelele/chanarlab15/pull/2#pullrequestreview-6429997035) · [Squash merge](https://github.com/Heeelele/chanarlab15/commit/31e9d0b)

Эхний commit дээр MethodName нэг, NeedBraces нэг, WhitespaceAround дөрвөн зөрчил илрүүлсэн. Үржүүлэх, хуваах оператор тус бүрийн хоёр талд зай дутсан. Checkstyle нь Maven-ийн validate шатанд build-ийг зогсоосон тул initialize шатны JaCoCo prepare-agent, test шатны Surefire, verify шатны хамралтын шалгалт ажиллаагүй.

Хоёр дахь commit дээр 14 тест бүгд тэнцсэн ч шинээр нэмсэн гурван мөрийг ажиллуулаагүй тул 10 мөрөөс 7-г хамрав. Эхний хоёр build унах үед GitHub merge хийхийг хориглов. Гурав дахь commit дээр бутархай хувь, тэг хуваарь, том сөрөг тоог тус тус шалгав.

## Дүгнэлт

PR #1 дээр CI тэнцсэн ч тэг хүртвэртэй болон сөрөг хуваарьтай зарим жишээг тестлээгүй байв.
Review хийхэд тэмдгийн хослолуудыг жагсаасан нь энэ цоорхойг тодруулсан.
Үржвэрийн хэтрэлтийг тайлбарласнаар int төрлийн хязгаарт ямар үр дүн хүлээх нь илүү ойлгомжтой болов.
PR #2 дээр CI операторын хоёр талын зайг тус тусад нь тоолж, нийт зургаан зөрчлийг яг мөрөөр нь заасан.
Хэв маяг зассаны дараа тестүүд тэнцсэн ч JaCoCo шинэ гурван мөр ажиллаагүйг хэмжиж харуулсан.
Өөрчлөлтүүдийг жижиг commit болгон салгаснаар аль засвар ямар шалгалтад нөлөөлснийг GitHub-ийн түүхээс шууд харж болно.
Курсын дараагийн төсөлд ийм жижиг PR ашиглаж, review хийхдээ шаардлага ба заагийн жишээнд төвлөрөх нь зүйтэй.
