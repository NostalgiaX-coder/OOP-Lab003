# AI_LOG – OOP Lab 03

## General Information

- Course: 261200 Object-Oriented Programming
- Lab: 03 – Representation Choices for Objects
- AI Tool: ChatGPT
- Purpose: ศึกษาแนวคิด OOP และการออกแบบ Class

## 1. Problem Understanding

สอบถาม AI เกี่ยวกับแนวทางการทำ Lab 03
โดย AI อธิบายว่าโจทย์ต้องการสร้างระบบตัวละคร RPG
ที่สามารถเพิ่ม Level สวมใส่อุปกรณ์ โจมตี
และป้องกันความเสียหายได้

AI แนะนำให้วิเคราะห์ข้อมูลและพฤติกรรม
ของแต่ละ Object ก่อนเริ่มเขียนโปรแกรม

## 2. Class Design

AI แนะนำให้แบ่งโปรแกรมออกเป็น 4 Classes

- Sword: จัดการข้อมูลและพลังโจมตีของดาบ
- Shield: จัดการข้อมูลและพลังป้องกันของโล่
- RPGCharacter: จัดการข้อมูลและพฤติกรรมของตัวละคร
- Main: ใช้ทดสอบการทำงานของโปรแกรม

การแบ่ง Class ตามหน้าที่ช่วยให้โปรแกรม
มีความเป็น Modularity และง่ายต่อการแก้ไข

## 3. Encapsulation

AI อธิบายว่าควรประกาศ Fields เป็น private
เพื่อป้องกันการแก้ไขข้อมูลโดยตรงจากภายนอก Class

ตัวอย่าง:

```java
private int level;
private double baseDamage;
```

และใช้ public Methods สำหรับเข้าถึง
หรือเปลี่ยนแปลงข้อมูลอย่างเหมาะสม

```java
public void levelUp() {
    level++;
}
```

## 4. Constructor

AI อธิบายว่า Constructor ใช้สำหรับกำหนด
ค่าเริ่มต้นให้กับ Object เมื่อถูกสร้างขึ้น

```java
public Sword(double baseDamage) {
    this.level = 1;
    this.baseDamage = baseDamage;
}
```

คำว่า this ใช้อ้างถึง Object ปัจจุบัน
และช่วยแยก Field ออกจาก Parameter
ที่มีชื่อเหมือนกัน

## 5. Representation Choices

AI อธิบายว่าไม่จำเป็นต้องเก็บข้อมูลทุกอย่าง
เป็น Field หากสามารถคำนวณจากข้อมูลเดิมได้

ตัวอย่างเช่น Max HP สามารถคำนวณจาก Level

```java
public int getMaxHP() {
    return 100 + 10 * level;
}
```

วิธีนี้ช่วยลดความซ้ำซ้อนของข้อมูล
และป้องกันข้อมูลไม่สอดคล้องกันเมื่อ Level เปลี่ยน

## 6. Sword and Shield

AI อธิบายการนำสูตรจากโจทย์มาใช้
ในการคำนวณค่าของอุปกรณ์

Sword:

- Damage = d * (1 + 0.1 * level)
- Speed Decrease = r * (0.1 + 0.04 * level)

Shield:

- Defense = s * (1 + 0.05 * level)
- Speed Decrease = r * (0.1 + 0.08 * level)

ทั้งสอง Class สามารถเพิ่ม Level ได้
และคำนวณค่าต่าง ๆ ผ่าน Methods ของตัวเอง

AI ให้โค้ดตัวอย่างของ Sword และ Shield
พร้อมอธิบายหน้าที่ของ Fields, Constructor
และ Methods แต่ละส่วน

## 7. Aliasing and Defensive Copy

AI อธิบายว่าการประกาศ Field เป็น private
ไม่ได้ป้องกันปัญหา Aliasing เสมอไป

```java
this.sword = sword;
```

คำสั่งนี้ทำให้ Reference ทั้งสอง
อ้างถึง Object เดียวกัน

หากมีการแก้ไข Object จากภายนอก
ข้อมูลภายในตัวละครอาจเปลี่ยนแปลงตามไปด้วย

แนวทางแก้ไขคือใช้ Copy Constructor

```java
public Sword(Sword other) {
    this.level = other.level;
    this.baseDamage = other.baseDamage;
}
```

และสร้าง Object ใหม่เมื่อสวมใส่อุปกรณ์

```java
this.sword = new Sword(sword);
```

วิธีนี้เรียกว่า Defensive Copy
ช่วยป้องกันการแก้ไขข้อมูลผ่าน Reference อื่น

## 8. Character and Combat System

AI อธิบายหลักการทำงานของระบบตัวละคร ได้แก่

- การเพิ่ม Level
- การคำนวณ HP และ Mana
- การสวมใส่และถอดอุปกรณ์
- การคำนวณความเร็ว
- การโจมตีตัวละครอื่น
- การลดความเสียหายด้วยโล่

นอกจากนี้ยังอธิบายการตรวจสอบ null
ก่อนเรียกใช้ Method ของอุปกรณ์
และการใช้ Math.max() เพื่อป้องกันค่าติดลบ

## 9. Testing and Debugging

สอบถาม AI เกี่ยวกับปัญหาที่ไม่สามารถ
Run Main.java ใน IntelliJ IDEA ได้

AI แนะนำให้ตรวจสอบดังนี้

1. ตรวจสอบ Sources Root ของโฟลเดอร์ src
2. ตรวจสอบ Project SDK และ JDK
3. ตรวจสอบชื่อไฟล์และชื่อ Class
4. ตรวจสอบ main method
5. ทดลอง Run โปรแกรม

AI ยังช่วยตรวจสอบ Repository บน GitHub
และพบว่าบางไฟล์ยังมีโค้ดไม่ครบ
รวมถึงชื่อไฟล์ RPGCharactor.java ที่สะกด
ไม่ตรงกับ RPGCharacter.java ในตัวอย่าง

จึงแนะนำให้ตรวจสอบไฟล์และการ Commit
ก่อน Push โค้ดขึ้น GitHub อีกครั้ง

## 10. Design Assumptions

- อุปกรณ์เริ่มต้นที่ Level 1
- เมื่อ Character Level Up จะฟื้น HP และ Mana เต็ม
- ตัวละครที่ไม่มีดาบจะไม่สามารถโจมตีได้
- HP และความเร็วต้องไม่ติดลบ

## 11. Knowledge Gained

- Modularity
- Encapsulation
- Information Hiding
- Abstraction
- Representation Choices
- Constructor
- Aliasing
- Defensive Copy

## 12. Reflection

AI ถูกใช้เป็นเครื่องมือช่วยอธิบายโจทย์
และแนวคิด Object-Oriented Programming
โดยแนะนำขั้นตอนการออกแบบ Class
การเลือกจัดเก็บข้อมูล และการสร้าง Methods

AI ให้โค้ดตัวอย่างประกอบการสอน
รวมถึงโค้ดฉบับเต็มของแต่ละ Class
เพื่อใช้ศึกษาหลักการและเหตุผลในการออกแบบ

นอกจากนี้ AI ยังช่วยแนะนำวิธีแก้ปัญหา
ในการ Run โปรแกรมและตรวจสอบ Repository

ผลการ Compile และการทดสอบโปรแกรมทั้งหมด
ยังไม่ได้รับการยืนยันจาก AI