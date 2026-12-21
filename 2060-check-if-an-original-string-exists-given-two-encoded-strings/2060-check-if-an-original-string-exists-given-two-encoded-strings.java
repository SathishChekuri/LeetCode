class Solution {
    private interface NumberConsumer {
        boolean test(int nextIndex, int parsedValue);
    }

    private char[] firstChars, secondChars;
    private boolean[][][] visitedDeadEnds;

    public boolean possiblyEquals(String s1, String s2) {
        this.firstChars = s1.toCharArray();
        this.secondChars = s2.toCharArray();
        visitedDeadEnds = new boolean[s1.length() + 1][s2.length() + 1][2000];
        return canMatch(0, 0, 0);
    }

    private boolean isDigitAt(char[] chars, int index) {
        return index < chars.length && Character.isDigit(chars[index]);
    }

    private boolean tryAllNumbers(char[] chars, int startIndex, NumberConsumer consumer) {
        for (int currentNum = 0; isDigitAt(chars, startIndex);) {
            currentNum = currentNum * 10 + chars[startIndex++] - '0';
            if (consumer.test(startIndex, currentNum)) {
                return true;
            }
        }
        return false;
    }

    private boolean canMatch(int idx1, int idx2, int wildcardOffset) {
        if (idx1 == firstChars.length && idx2 == secondChars.length) {
            return wildcardOffset == 0;
        }
        if (visitedDeadEnds[idx1][idx2][wildcardOffset + 1000]) {
            return false;
        }
        visitedDeadEnds[idx1][idx2][wildcardOffset + 1000] = true;

        if (isDigitAt(firstChars, idx1)) {
            return tryAllNumbers(firstChars, idx1, (nextIdx, val) -> canMatch(nextIdx, idx2, wildcardOffset + val));
        }
        if (isDigitAt(secondChars, idx2)) {
            return tryAllNumbers(secondChars, idx2, (nextIdx, val) -> canMatch(idx1, nextIdx, wildcardOffset - val));
        }
        if (wildcardOffset < 0) {
            return idx1 < firstChars.length && canMatch(idx1 + 1, idx2, wildcardOffset + 1);
        }
        if (wildcardOffset > 0) {
            return idx2 < secondChars.length && canMatch(idx1, idx2 + 1, wildcardOffset - 1);
        }
        return idx1 < firstChars.length 
            && idx2 < secondChars.length 
            && firstChars[idx1] == secondChars[idx2] 
            && canMatch(idx1 + 1, idx2 + 1, 0);
    }
}
