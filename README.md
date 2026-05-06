# Лаб 07: Хийсвэрчлэл 2

Энэ лабораторид Монголын мал аж ахуйн жишээгээр abstract class, interface, өвлөлт, overriding, overloading болон polymorphism-ийг хэрэгжүүлсэн.

## Ажиллуулах

```bash
javac -encoding UTF-8 NomadLivestockDemo.java
java NomadLivestockDemo
```

## Хэрэгжүүлсэн зүйлс

- `Livestock` abstract class үүсгэж `makeSound()` abstract method, `graze()` method нэмсэн.
- `WorkRole` interface үүсгэж ажлын үүрэгтэй малыг ялгасан.
- `Horse`, `Sheep`, `Camel` үндсэн жишээг хэрэгжүүлсэн.
- `Goat`, `Cow` гэсэн шинэ мал нэмсэн.
- `Goat` класс дээр `makeSound()` болон `makeSound(int volume)` ашиглан method overloading харуулсан.
- `Livestock[]` массив үүсгэж `graze()` method-ийг polymorphism хэлбэрээр дуудсан.
