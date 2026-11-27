public class Main {
    public static void main(String[] args) {
        Turtle krathong = new Turtle();
        krathong.speed(10); // ปรับความเร็วในการวาด

        // 1. วาดพระจันทร์เต็มดวง (มุมขวาบน)
        krathong.up();
        krathong.setPosition(150, 140);
        krathong.dot("yellow", 60);

        // 2. วาดผิวน้ำ 3 ชั้น (ใช้ลูป for วาดเส้นแนวนอนไล่ระดับลงมา)
        krathong.penColor("blue");
        krathong.width(3);
        for (int i = 0; i < 3; i++) {
            int y = -80 - (i * 20);      // เลื่อนตำแหน่งลงทีละ 20
            int half = 130 - (i * 25);   // ทำให้เส้นแต่ละชั้นสั้นลงเรื่อยๆ
            krathong.up();
            krathong.setPosition(-half, y);
            krathong.down();
            krathong.setPosition(half, y);
        }

        // 3. วาดฐานกระทง (ลากเส้นต่อจุดเป็นสี่เหลี่ยมคางหมู)
        krathong.penColor("green");
        krathong.width(5);
        krathong.up();
        krathong.setPosition(-100, 0);
        krathong.down();
        krathong.setPosition(-70, -60);
        krathong.setPosition(70, -60);
        krathong.setPosition(100, 0);
        krathong.setPosition(-100, 0);

        // 4. วาดกลีบกระทง 5 กลีบ (ใช้ลูป for วาดสามเหลี่ยมเรียงต่อกัน)
        for (int i = 0; i < 5; i++) {
            int x = -100 + (i * 40); // จุดเริ่มของแต่ละกลีบ ห่างกันกลีบละ 40
            krathong.up();
            krathong.setPosition(x, 0);
            krathong.down();
            krathong.setPosition(x + 20, 30); // ยอดสามเหลี่ยม
            krathong.setPosition(x + 40, 0);  // ฐานฝั่งขวา
        }

        // 5. วาดธูป 3 ดอก (ลากเส้นตรงๆ ทีละดอก)
        krathong.penColor("brown");
        krathong.width(3);

        krathong.up();
        krathong.setPosition(-15, 0);
        krathong.down();
        krathong.setPosition(-45, 75);
        krathong.dot("red", 7);

        krathong.up();
        krathong.setPosition(-10, 0);
        krathong.down();
        krathong.setPosition(-30, 82);
        krathong.dot("red", 7);

        krathong.up();
        krathong.setPosition(-5, 0);
        krathong.down();
        krathong.setPosition(-18, 75);
        krathong.dot("red", 7);

        // 6. วาดเทียนและเปลวไฟ (ตรงกลาง)
        krathong.penColor("yellow");
        krathong.width(12);
        krathong.up();
        krathong.setPosition(0, 0);
        krathong.down();
        krathong.setPosition(0, 70);

        krathong.up();
        krathong.setPosition(0, 82);
        krathong.dot("orange", 20);
        krathong.dot("yellow", 10);

        // 7. วาดดอกไม้ประดับ 5 ดอก (ใช้ for + if-else สลับสีชมพูกับส้ม)
        for (int i = 0; i < 5; i++) {
            int x = -80 + (i * 40);
            krathong.up();
            krathong.setPosition(x, 0);

            if (i % 2 == 0) {
                krathong.dot("pink", 20);   // ดอกลำดับคู่ใช้สีชมพู
            } else {
                krathong.dot("orange", 20); // ดอกลำดับคี่ใช้สีส้ม
            }
            krathong.dot("yellow", 8);      // เกสรสีเหลืองตรงกลาง
        }

        krathong.hide(); // ซ่อนตัวเต่าเมื่อวาดเสร็จ
    }
}