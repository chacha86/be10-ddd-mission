package com.back.standard.ut;

public class Util {
    public static class reflection {
        /**
         * 실습 데이터를 준비할 때 공개 setter가 없는 필드의 값을 변경한다.
         *
         * @param obj 필드를 선언한 클래스의 인스턴스
         * @param fieldName 변경할 필드 이름
         * @param value 설정할 값
         */
        public static void setField(Object obj, String fieldName, Object value) {
            try {
                var field = obj.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                field.set(obj, value);
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("필드 값을 변경할 수 없습니다. " + fieldName, e);
            }
        }
    }
}
