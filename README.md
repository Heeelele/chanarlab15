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
