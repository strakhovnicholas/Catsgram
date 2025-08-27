package ru.yandex.practicum;

import lombok.Value;
import lombok.Builder;

@Value
@Builder
class Point {
    int x;
    int y;
}

public class Practicum {
    public static void main(String[] args) {

        final Point point1 = Point.builder().x(1).build();
        System.out.println(point1);

        final Point point2 = new Point(1, 2);
        System.out.println(point2);
    }
}
