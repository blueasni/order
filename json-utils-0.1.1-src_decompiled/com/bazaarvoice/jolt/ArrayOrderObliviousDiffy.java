/*
 * Decompiled with CFR 0.152.
 */
package com.bazaarvoice.jolt;

import com.bazaarvoice.jolt.Diffy;
import com.bazaarvoice.jolt.JsonUtil;
import java.util.List;
import java.util.Map;

public class ArrayOrderObliviousDiffy
extends Diffy {
    public ArrayOrderObliviousDiffy(JsonUtil jsonUtil) {
        super(jsonUtil);
    }

    public ArrayOrderObliviousDiffy() {
    }

    @Override
    protected Diffy.Result diffList(List<Object> expected, List<Object> actual) {
        Object act;
        block0: for (int expectedIndex = 0; expectedIndex < expected.size(); ++expectedIndex) {
            Object exp = expected.get(expectedIndex);
            for (int actualIndex = 0; actualIndex < actual.size(); ++actualIndex) {
                Diffy.Result result;
                act = actual.get(actualIndex);
                if (exp == null && act == null) continue block0;
                if (act == null || exp == null) continue;
                if (act.equals(exp) || this.diffScalar(exp, act).isEmpty()) {
                    expected.set(expectedIndex, null);
                    actual.set(actualIndex, null);
                    continue block0;
                }
                if ((!(exp instanceof List) || !(act instanceof List)) && (!(exp instanceof Map) || !(act instanceof Map)) || !(result = this.diff(exp, act)).isEmpty()) continue;
                expected.set(expectedIndex, null);
                actual.set(actualIndex, null);
                continue block0;
            }
        }
        if (this.isAllNulls(expected) && this.isAllNulls(actual)) {
            return new Diffy.Result();
        }
        int expectedIndex = 0;
        for (int actualIndex = 0; expectedIndex < expected.size() && actualIndex < actual.size() && (expectedIndex = ArrayOrderObliviousDiffy.findNextNonNullIndex(expected, expectedIndex)) < expected.size() && (actualIndex = ArrayOrderObliviousDiffy.findNextNonNullIndex(actual, actualIndex)) < actual.size(); ++actualIndex, ++expectedIndex) {
            Object exp = expected.get(expectedIndex);
            act = actual.get(actualIndex);
            Diffy.Result subResult = this.diffHelper(exp, act);
            expected.set(expectedIndex, subResult.expected);
            actual.set(actualIndex, subResult.actual);
        }
        return new Diffy.Result(expected, actual);
    }

    private boolean isAllNulls(List<Object> list) {
        boolean isAllNulls = true;
        for (int index = 0; isAllNulls && index < list.size(); ++index) {
            if (list.get(index) == null) continue;
            isAllNulls = false;
        }
        return isAllNulls;
    }

    private static int findNextNonNullIndex(List<Object> list, int index) {
        while (index < list.size() && list.get(index) == null) {
            ++index;
        }
        return index;
    }
}

