package org.akotau.helpers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.util.*;

public class SimpleObjectsCompareHelper {
    private static final Logger log = LoggerFactory.getLogger(SimpleObjectsCompareHelper.class);

    public static boolean compare(Object expected, Object actual) {
        return compare(expected, actual, Collections.emptySet());
    }

    public static boolean compare(Object expected, Object actual, Set<String> ignoredFields) {
        if (expected == null || actual == null) {
            if (expected != actual) {
                log.error("One of the objects is null");
                return false;
            }
            return true;
        }

        boolean isEqual = true;

        Map<String, Field> expectedFields = getAllFieldsMap(expected.getClass());
        Map<String, Field> actualFields = getAllFieldsMap(actual.getClass());

        for (String fieldName : expectedFields.keySet()) {
            if (ignoredFields.contains(fieldName)) {
                continue;
            }

            Field expectedField = expectedFields.get(fieldName);
            Field actualField = actualFields.get(fieldName);

            if (actualField == null) {
                log.error("Field {} not found in actual object", fieldName);
                isEqual = false;
                continue;
            }

            expectedField.setAccessible(true);
            actualField.setAccessible(true);

            try {
                Object expectedValue = expectedField.get(expected);
                Object actualValue = actualField.get(actual);

                if (!Objects.equals(expectedValue, actualValue)) {
                    log.error("Mismatch in field '{}': expected={}, actual={}",
                            fieldName, expectedValue, actualValue);
                    isEqual = false;
                }

            } catch (IllegalAccessException e) {
                log.error("Failed to access field: {}", fieldName);
                isEqual = false;
            }
        }

        return isEqual;
    }

    private static Map<String, Field> getAllFieldsMap(Class<?> clazz) {
        Map<String, Field> fieldMap = new HashMap<>();

        while (clazz != null) {
            for (Field field : clazz.getDeclaredFields()) {
                fieldMap.putIfAbsent(field.getName(), field);
            }
            clazz = clazz.getSuperclass();
        }
        return fieldMap;
    }
}
