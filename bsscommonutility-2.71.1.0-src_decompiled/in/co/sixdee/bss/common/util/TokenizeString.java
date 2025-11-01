/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package in.co.sixdee.bss.common.util;

import java.util.StringTokenizer;
import java.util.Vector;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TokenizeString {
    private static final Logger log = LogManager.getLogger(TokenizeString.class);
    protected String tokenizeString;
    protected char token;

    public TokenizeString() {
    }

    public TokenizeString(String tokenizeString1, char token1) {
        this.tokenizeString = tokenizeString1;
        this.token = token1;
    }

    public void searchParam(String tokenizeString1, char token1) {
        this.tokenizeString = tokenizeString1;
        this.token = token1;
    }

    public int countToken() {
        int tokenCount = 0;
        if (this.tokenizeString == null) {
            return 0;
        }
        for (int i = 0; i < this.tokenizeString.length(); ++i) {
            if (this.tokenizeString.charAt(i) != this.token) continue;
            ++tokenCount;
        }
        return tokenCount;
    }

    public String[] getTokens(String condition) {
        String[] tokenArray = null;
        int numToken = 0;
        boolean check = false;
        numToken = this.countToken();
        if (numToken == 0) {
            check = true;
        }
        if (!check && condition.equalsIgnoreCase("query")) {
            numToken = 3;
        } else if (!check && condition.equalsIgnoreCase("reserve")) {
            numToken = 4;
        }
        if (check) {
            return tokenArray;
        }
        tokenArray = this.retriveTokens(numToken);
        return tokenArray;
    }

    public String[] getTokens() {
        int numToken = 0;
        String[] tokenArray = null;
        boolean check = false;
        numToken = this.countToken();
        if (numToken == 0) {
            check = true;
        }
        if (check) {
            tokenArray = new String[]{this.tokenizeString};
            return tokenArray;
        }
        tokenArray = this.retriveTokens(numToken);
        return tokenArray;
    }

    private String[] retriveTokens(int numToken) {
        int tokenCount = 0;
        String[] tokenArray = null;
        Object temp = "";
        this.tokenizeString.trim();
        tokenArray = new String[numToken + 1];
        for (int i = 0; i < this.tokenizeString.length(); ++i) {
            if (this.tokenizeString.charAt(i) != this.token) {
                temp = (String)temp + this.tokenizeString.charAt(i);
            }
            if ((i == 0 || this.tokenizeString.charAt(i) != this.token) && i != this.tokenizeString.length() - 1) continue;
            tokenArray[tokenCount] = temp;
            tokenArray[tokenCount].trim();
            temp = "";
            ++tokenCount;
        }
        return tokenArray;
    }

    public void printTokens(String[] buf) {
        for (int i = 0; i < buf.length; ++i) {
            log.info("Token[ " + i + "]:" + buf[i]);
        }
    }

    public static String[] tokenize(String input, char[] delimiters) {
        return TokenizeString.tokenize(input, new String(delimiters), false);
    }

    public static String[] tokenize(String input, String delimiters, boolean delimiterAsGroup) {
        int cnt;
        Vector<String> v = new Vector<String>();
        Object[] toks = null;
        if (!delimiterAsGroup) {
            StringTokenizer t = new StringTokenizer(input, delimiters);
            while (t.hasMoreTokens()) {
                v.addElement(t.nextToken());
            }
        } else {
            int start = 0;
            int end = input.length();
            while (start < end) {
                String tok;
                int delimIdx = input.indexOf(delimiters, start);
                if (delimIdx < 0) {
                    tok = input.substring(start);
                    v.addElement(tok);
                    start = end;
                    continue;
                }
                tok = input.substring(start, delimIdx);
                v.addElement(tok);
                start = delimIdx + delimiters.length();
            }
        }
        if ((cnt = v.size()) > 0) {
            toks = new String[cnt];
            v.copyInto(toks);
        }
        return toks;
    }
}

