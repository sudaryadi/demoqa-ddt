**Instruksi Cara Menjalankan Test:
**
CASE01
⦁	Clone this project repository 
⦁	Import ke Katalon (check versi di requirement)
⦁	Run Test Suite
⦁	Check report
⦁	Export report as pdf

CASE02
⦁	Pastikan  sudah install Newman (check requirements di bawah)
⦁	Tempatkan "petstore_collection.json" di folder API testing
⦁	Buka cmd sesuai path lokasi file diatas
⦁	Lalu run command berikut, "newman run petstore_collection.json -r cli,html --reporter-html-export petstore_report.html"


**Requirements:
katalon Version = 10.4.2.0
Java Version = 11.7.0
Newman Version = 6.2.1**
