# Review of docs/ai/l4-testcases.md

Reviewers: sarancodingg and Supanut-Aunchanbud. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 11: TC-01 | ถูกต้อง ก่อนวันขอบ requiresRating ต้องคืน false ตาม contract และอยู่ใน RP1 | เก็บ |
| 12: TC-02 | ถูกต้อง วันที่ 1 พฤศจิกายน 1968 เป็นวันเริ่มบังคับ Rating ต้องคืน true | เก็บ |
| 13: TC-03 | ถูกต้อง วันที่หลังวันขอบต้องคืน true อยู่ใน RP2 แต่ไม่ใช่ค่าขอบ | เก็บ |
| 14: TC-04 | ถูกต้อง releaseDate เป็น null ต้องเกิด NullPointerException ตาม @throws | เก็บ |
| 20: TC-05 | ถูกต้อง ก่อนวันขอบสามารถไม่มี Rating ได้ ผลเป็น true ตาม @return | เก็บ |
| 21: TC-06 | ถูกต้อง ก่อนวันขอบมี Rating ก็ผ่านกฎ ผลเป็น true | เก็บ |
| 22: TC-07 | Contract เดิมยังไม่ได้ระบุผล false อย่างชัดเจน ต้องแก้ @return ให้ระบุกรณี false ก่อนนำไปทดสอบ | แก้ |
| 23: TC-08 | ถูกต้อง มี Rating ในวันเริ่มบังคับ Rating ผลเป็น true | เก็บ |
| 24: TC-09 | Contract เดิมยังไม่ได้ระบุผล false อย่างชัดเจน ต้องแก้ @return เช่นเดียวกับ TC-07 | แก้ |
| 25: TC-10 | ถูกต้อง releaseDate เป็น null ต้องเกิด NullPointerException แม้ rating เป็น null | เก็บ |
| 26: TC-11 | ถูกต้อง releaseDate เป็น null ต้องเกิด NullPointerException แม้มี Rating | เก็บ |
| 38: Boundary value | ถูกต้อง 1968-10-31 เป็นวันก่อนวันขอบ | เก็บ |
| 39: Boundary value | ถูกต้อง 1968-11-01 เป็นวันขอบที่เริ่มบังคับ Rating | เก็บ |
| 40: Representative value | ถูกต้อง 1997-12-20 เป็นค่าตัวแทนหลังวันขอบ ไม่ใช่ค่าขอบ | เก็บ |
| 59: Boundary value | ถูกต้อง 1968-10-31 ใช้ทดสอบวันที่ก่อนวันขอบ | เก็บ |
| 60: Boundary value | ถูกต้อง 1968-11-01 ใช้ทดสอบวันที่ตรงกับวันขอบ | เก็บ |
| 61: Representative value | ถูกต้อง 1997-12-20 เป็นค่าตัวแทนใน partition หลังวันขอบ | เก็บ |
| 67: Cases not decided (ข้อ 1) | ถูกต้อง Contract เดิมไม่ได้ระบุผลเมื่อไม่มี Rating ตั้งแต่วันขอบ จึงไม่ควรเดาผลลัพธ์ | เก็บ |
| 68: Cases not decided (ข้อ 2) | ถูกต้อง Contract ระบุชนิด Exception แต่ไม่ได้ระบุข้อความ Exception | เก็บ |
| 69: Cases not decided (ข้อ 3) | ถูกต้อง Contract ไม่ได้กำหนดผลแตกต่างกันระหว่างค่า Rating ที่ไม่เป็น null | เก็บ |
| 73: Assumption 1 | ถูกต้อง rating != null หมายถึงมี Rating สอดคล้องกับ @param rating | เก็บ |
| 74: Assumption 2 | ถูกต้อง ใช้ G, PG และ R เป็นตัวแทนของกลุ่ม Rating ที่มีค่า | เก็บ |
| 75: Assumption 3 | ถูกต้อง LocalDate ใช้เปรียบเทียบวันที่ ไม่เกี่ยวกับเวลาและ time zone | เก็บ |
| 76: Assumption 4 | ถูกต้อง กฎปี 1930 เป็นหน้าที่ของ Movie ไม่ใช่ ReleasePolicy | เก็บ |
| 77: Assumption 5 | ถูกต้อง ไม่เดาผลลัพธ์ของกรณีที่ Contract ยังไม่ได้สัญญา | เก็บ |
| เพิ่มเติม: @return ของ isAllowed | เพิ่มการระบุผล false ให้ชัดเจนใน Contract เพื่อให้ครอบคลุมทุกกรณี | เพิ่ม |

Kept: ร่างแบ่ง releaseDate เป็นสาม partition และ rating เป็นสอง partition ได้ถูกต้อง รวมถึงระบุค่าขอบ 1968-10-31 และ 1968-11-01 ได้ตรงกับ Contract

Counts: แก้ 2 ตัด 0 เพิ่ม 1 เก็บ 23

Contract changed: แก้ @return ของ isAllowed ให้ระบุกรณี false เพิ่มเติม