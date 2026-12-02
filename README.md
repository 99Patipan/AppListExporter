# App List Exporter

แอป Android สำหรับอ่านรายชื่อแอปที่ติดตั้งในเครื่อง พร้อม Package Name และส่งออกเป็นไฟล์ TXT

## คุณสมบัติ
- อ่านแอปที่ติดตั้งทั้งหมดที่ Android เปิดเผยให้แอปเห็น (โหลดเบื้องหลัง ไม่ค้างหน้าจอ)
- แสดงชื่อแอป, Package Name และเวอร์ชัน
- ค้นหาด้วยชื่อแอปหรือ Package Name และกรอง แอปผู้ใช้ / แอประบบ
- ส่งออกเฉพาะรายการที่แสดงอยู่ เป็นไฟล์ TXT (คั่นด้วย Tab: ชื่อ, Package, เวอร์ชัน, ประเภท)
- ธีมสว่าง/มืด, ภาษาไทยและอังกฤษ
- ไม่ส่งข้อมูลออกอินเทอร์เน็ต และไม่ต้องใช้บัญชีหรือเซิร์ฟเวอร์

## Build บน GitHub (แนะนำ)
1. Push เนื้อในโฟลเดอร์โปรเจกต์นี้ขึ้นไปที่ root ของ repo
2. ไปที่แท็บ **Actions** > **Build APK** (รันอัตโนมัติเมื่อ push หรือกด *Run workflow*)
3. เมื่อเสร็จ ดาวน์โหลด `app-debug` จากส่วน **Artifacts**

> APK แบบ debug ถูกเซ็นด้วยคีย์ชั่วคราวที่เปลี่ยนทุกครั้ง จึงติดตั้งทับเวอร์ชันก่อนหน้าไม่ได้ ให้ถอนการติดตั้งก่อน หรือใช้แบบ Release ด้านล่าง

## ออก Release ที่เซ็นแล้ว (ติดตั้งทับได้)
1. สร้าง keystore ครั้งเดียว แล้วเก็บไฟล์ไว้ที่ปลอดภัย (ห้าม commit):
   ```
   keytool -genkeypair -v -keystore release.jks -alias applist \
     -keyalg RSA -keysize 2048 -validity 10000
   base64 -w0 release.jks   # macOS: base64 -i release.jks
   ```
2. ที่ repo > Settings > Secrets and variables > Actions เพิ่ม:
   `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`
3. สร้าง tag แล้ว push: `git tag v1.1.0 && git push origin v1.1.0`
4. Workflow **Release APK** จะสร้างหน้า Release พร้อมไฟล์ APK ให้ดาวน์โหลด

อย่าลืมเพิ่ม `versionCode` ใน `app/build.gradle.kts` ทุกครั้งที่ออกเวอร์ชันใหม่

## Build บนเครื่อง
- Android Studio, JDK 17, Android SDK Platform 35, Gradle 8.9 (AGP 8.7.3)
- เปิดโปรเจกต์ใน Android Studio แล้ว Build > Build APK(s)
- หรือสร้าง wrapper ครั้งเดียว: `gradle wrapper --gradle-version 8.9` แล้ว commit `gradlew` และโฟลเดอร์ `gradle/`

## หมายเหตุเรื่องสิทธิ์
โปรเจกต์กำหนด `QUERY_ALL_PACKAGES` เพื่อให้เห็นรายชื่อแอปได้กว้างที่สุดบน Android 11 ขึ้นไป เหมาะกับการติดตั้งใช้งานส่วนตัว/แจกจ่ายนอก Play Store ทั้งนี้ Android หรือ ROM ของผู้ผลิตอาจมีข้อจำกัดเพิ่มเติม และการเผยแพร่บน Google Play ต้องผ่านนโยบายการใช้สิทธิ์นี้
