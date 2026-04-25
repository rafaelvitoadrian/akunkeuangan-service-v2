package com.vito.akunkeuangan.util;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;

public class StringUtil {
    public static double toDouble(String string) {
        return Double.parseDouble(string.trim());
    }

    /**
     * Convert String to int
     *
     * @param string
     * @return
     */
    public static int toInteger(String string) {
        return Integer.parseInt(string.trim());
    }

    /**
     * Convert String to long
     *
     * @param string
     * @return long
     */
    public static long toLong(String string) {
        return Long.parseLong(string.trim());
    }

    /**
     * Wrap given String with '%' in the beginning and end of it
     *
     * @param string
     * @return String
     */
    public static String wrappedByWildCard(String string) {
        if (string != null) {
            if (!"".equals(string)) {
                string = ("%") + string + ("%");
            } else {
                string = ("%");
            }
        } else {
            string = ("%");
        }
        return string;
    }

    /**
     * Wrap given String with '%' in the end of it
     *
     * @param temp
     * @return String
     */
    public static String wrappedEndByWildCard(String temp) {
        if (temp != null) {
            if (!"".equals(temp)) {
                temp = temp + ("%");
            } else {
                temp = ("%");
            }
        } else {
            temp = ("%");
        }
        return temp;
    }

    /**
     * Constant signifying left
     */
    public static final int LEFT = 0;

    /**
     * Constant signifying right
     */
    public static final int RIGHT = 1;

    /**
     * Method to format a String that contain a double value so that the double value represented has
     * a fraction of maximum 8 digits If the double value is actually a negative value then the
     * returned value will be a String bracing the formatted value without the - sign ( eg.
     * formatNumber("-5.4",1) will be return "(5.4)" )
     *
     * @param num
     *          A String whose value represent a double value
     * @return A formatted string whose value represent a double value
     */
    public static String formatNumber(String num) {
        return formatNumber(num, 8, 0);
    }

    /**
     * Method to format a String that contain a double value so that the double value represented has
     * a fraction of <code>precision</code> If the double value is actually a negative value then the
     * returned value will be a String bracing the formatted value without the - sign ( eg.
     * formatNumber("-5.4",1) will be return "(5.4)" )
     *
     * @param num
     *          A String whose value represent a double value
     * @param precision
     *          Fraction Digits
     * @return A formatted string whose value represent a double value
     */
    public static String formatNumber(String num, int precision) {
        return formatNumber(num, precision, precision);
    }

    /**
     * Method to format a String that contain a double value so that the double value represented has
     * a minimum fraction of <code>minPrecision</code> and a maximum fraction of
     * <code>precision</code> If the double value is actually a negative value then the returned value
     * will be a String bracing the formatted value without the - sign ( eg. formatNumber("-5.4",1,1)
     * will be return "(5.4)" )
     *
     * @param num
     *          A String whose value represent a double value
     * @param precision
     *          Maximum Fraction Digits
     * @param minPrecision
     *          Minimum Fraction Digits
     * @return A formatted string whose value represent a double value
     */
    public static String formatNumber(String num, int precision, int minPrecision) {
        return formatNumber(num, precision, minPrecision, true);
    }

    public static String formatNumber(String num, int precision, int minPrecision,
                                      boolean useGrouping) {
        try {
            DecimalFormat nf = new DecimalFormat();

            nf.setMinimumFractionDigits(minPrecision);
            nf.setMaximumFractionDigits(precision);

            nf.setGroupingUsed(useGrouping);
            double dd = Double.parseDouble(num);

            if (dd < 0) {
                dd = dd * (-1); // make positive number
                num = "(" + nf.format(dd) + ")";
            } else {
                num = nf.format(dd);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        ;

        return num;
    }

    /**
     * Method fix the long format represented by the String value to the normal format. If the String
     * is null or an empty String the "" is returned
     *
     * @param value
     *          The String to parse
     * @return "" or a String with a correct long format.
     */
    public static String removeZeros(String value) {
        if (value != null && !value.equals("")) {
            try {
                long tmp = Long.parseLong(value.trim());
                return "" + tmp;
            } catch (Exception ex) {
                ex.printStackTrace();
                return value;
            }
        } else
            return "";
    }

    /**
     * Behave exactly like String.substring(int start,int end) except if the String is null it returns
     * "" and if <code>len</code> exceed the String's length the the whole String is returned
     *
     * @param str
     *          The String to be parsed
     * @param len
     *          The number of characters in the desired substring
     * @return A substring, or if the String is null then "" is returned. if <code>len</code> exceed
     *         the String the the String will be returned.
     */
    public static String left(String str, int len) {
        if (str == null)
            return "";
        if (str.length() > len)
            return str.substring(0, len);
        else
            return str;
    }

    /**
     * Method to return a substring from <code>str</code>. The substring cropped starting from the end
     * of the String to the begining of the String as much as <code>len</code>. So right("December",5)
     * would return "ember". If the String is null then "" is returned. if <code>len</code> exceed the
     * String the the String will be returned.
     *
     * @param str
     *          The String to be substringed
     * @param len
     *          The number of characters in the desired substring
     * @return A substring, or if the String is null then "" is returned. if <code>len</code> exceed
     *         the String the the String will be returned.
     */
    public static String right(String str, int len) {
        if (str == null)
            return "";
        if (str.length() > len)
            return str.substring(str.length() - len, str.length());
        else
            return str;
    }

    /**
     *
     * Method To convert any string from Format ( <b>###,###.#### </b>) to ( <b>#######.#### </b>)
     *
     * @param number
     *          String
     * @return String
     */
    public static String reFormat(String number) {
        String answer = null;
        try {
            java.text.DecimalFormat temp = new java.text.DecimalFormat();
            answer = (new java.math.BigDecimal(temp.parse(number).toString())).toString();
        } catch (Exception ex) {
            System.out.println("error:" + ex.toString());
        }
        return answer;
    }

    /**
     * Method to replace "'" substring with the substring "''". SQL insert is sensitive to word
     * contain character '
     *
     * @param string
     *          The String to parse
     * @return Returns null if the String is null, returns a parsed String otherwise
     */
    public static String escapeQuote4SQL(String string) {
        if (string != null) {
            return StringUtil.replace(string, "'", "''");
        } else
            return string;

    }

    /**
     * Tokenized a String (the tokens separator is specified in <code>separator</code> parameter) and
     * store the token values in a Vector.
     *
     * @param string2bTokenized
     *          The string to be parsed
     * @param separator
     *          The separator
     * @return The Vector containing the tokens
     * @version : 1.0
     */
    public static Vector tokenized(String string2bTokenized, String separator) {
        StringTokenizer tokens = new StringTokenizer(string2bTokenized, separator);
        Vector vectorReturned = new Vector();
        int count = tokens.countTokens();
        for (int i = 0; i < count; i++) {
            String temp = tokens.nextToken().trim();
            vectorReturned.addElement(temp);
        }
        return vectorReturned;
    }

    /**
     * To convert a null, an empty String or a String whose value is "null" to "". If the String does
     * not match the criteria the String is returned in verbatim.
     *
     * @param parameter
     *          The string to be parsed
     * @return The "" if <code>parameter</code> match the criteria or the String in verbatim elsewise
     */

    public static String nullStr(String str) {
        return nullStr(str, "");
    }

    /**
     * To convert a null, an empty String or a String whose value is "null" to "". If the String does
     * not match the criteria the String is returned in verbatim.
     *
     * @param parameter
     *          The string to be parsed
     * @return The "" if <code>parameter</code> match the criteria or the String in verbatim elsewise
     */
    public static String nullString(String str) {
        return nullStr(str, "");
    }

    /**
     * Method to replace the "'" substring occurance with the substring "''" from <code>str</code>. If
     * the String is null, an empty String of a String whose value is "null" then
     * <code>defaultString</code> will be returned.
     *
     * @param str
     *          The String to be parsed
     * @return The parsed String
     */
    public static String nullStr2(String str, String defaultString) {
        return replace(nullStr(str, defaultString), "'", "''");
    }

    /**
     * Method to replace the "'" substring occurance with the substring "''" from <code>str</code>. If
     * the String is null, an empty String of a String whose value is "null" then "" will be returned.
     *
     * @param str
     *          The String to be parsed
     * @return The parsed String
     */
    public static String nullStr2(String str) {
        return replace(nullStr(str, ""), "'", "''");
    }

    /**
     * To convert a null, an empty String or a String whose value is "null" to a default string
     * specified by <code>defaultString</code>. If the String does not match the criteria the String
     * is returned in verbatim.
     *
     * @param parameter
     *          The string to be parsed
     * @param defaultString
     *          The replacement String if <code>parameter</code> match the criteria
     * @return The default String if <code>parameter</code> match the criteria or the String in
     *         verbatim elsewise
     * @version : 1.0
     */
    public static String nullStr(String parameter, String defaultString) {
        return (parameter == null || parameter.equalsIgnoreCase("")
                || parameter.equalsIgnoreCase("null")) ? defaultString : parameter;
    }

    /**
     * To convert a null String to "--"
     *
     * @param str
     *          The string to be parsed
     * @return "--" if the String is null
     * @version : 1.0
     */
    public static String nullStrDash(String str) {
        return nullStr(str, "--");
    }

    public static String nullObj(Object obj) {
        return obj == null ? "" : obj.toString();
    }

    /**
     * To convert a null or an empty String to the default float value 0 (the returned value is still
     * a String object it just has the value "0"). If the String is not null or empty, the the String
     * is returned bluntly.
     *
     * @param str
     *          The string to be parsed
     * @return "0" if <code>str</code> is null or an empty String, or the String in verbatim if
     *         <code>str</code> does not match the criteria.
     * @version : 1.0
     */
    public static String nullFloat(String str) {
        return (str == null || str.length() == 0) ? "0" : str;
    }

    /**
     * Return the Date information in a String. If <code>date</code> is <code>null</code> the the
     * returned String will consist of only "--"
     *
     * @param date
     *          The Date whose information is to be presented in String
     * @return The date information in String. Returns "--" if <code>date</code> is <code>null</code>
     * @version : 1.0
     */

    public static String nullDate(Date date) {
        if (date == null) {
            return "--";
        } else {
            return date.toString();
        }
    }

    /**
     * To identified if a string is null, an empty String or consisting of only spaces
     *
     * @param str
     *          The string to check
     * @return true if str is null, an empty String or consisting of only spaces, returns false
     *         otherwise
     * @version : 1.0
     */

    public static boolean isNullStr(String str) {
        return str == null || str.trim().length() == 0;
    }

    /**
     * To Pad a given String with a given char as much as specified by <code>len</code> in the
     * direction
     *
     * specified by <code>direction</code>
     *
     * @param str
     *          The String to be padded
     * @param len
     *          How many characters to pad <code>str</code>
     * @param charTemp
     *          The character used to pad
     * @param direction
     *          The direction of pad, use <code>StringUtil.LEFT</code> to pad the String to the left
     *          and use <code>StringUtil.RIGHT</code> to pad the String to the right
     * @return The padded String
     * @version : 1.0
     */
    public static String pad(String str, int len, char charTemp, int direction) {
        for (int i = str.length(); i < len; i++)
            str = (direction == StringUtil.LEFT) ? charTemp + str : str + charTemp;
        return str;
    }

    /**
     * To Pad a given String with leading zeros, it will trancate if str length exceed given length
     *
     * @param str
     *          The String to be padded
     * @param len
     *          How many characters to pad <code>str</code>
     * @return The padded String
     * @version : 1.0
     */
    public static String padZeros(String str, int len) {
        return (str.length() > len) ? str.substring(0, len) : pad(str, len, '0', StringUtil.LEFT);
    }

    /**
     * To Pad a given String with tailing zeros, it will trancate if str length exceed given length
     *
     * @param str
     *          The String to be padded
     * @param len
     *          How many characters to pad <code>str</code>
     * @return The padded String
     * @version : 1.0
     */
    public static String padZerosBack(String str, int len) {
        return (str.length() > len) ? str.substring(0, len) : pad(str, len, '0', StringUtil.RIGHT);
    }

    /**
     * To Pad a given String with trailing space, it will trancate if str length exceed given length
     *
     * @param str
     *          The String to be padded
     * @param len
     *          How many characters to pad <code>str</code>
     * @return The padded String
     * @version : 1.0
     */
    public static String padSpaceBack(String str, int len) {
        str = StringUtil.nullStr(str);
        return (str.length() > len) ? str.substring(0, len) : pad(str, len, ' ', StringUtil.RIGHT);
    }

    /**
     * To Pad a given String with leading space, it will trancate if str length exceed given length
     *
     * @param str
     *          The String to be padded
     * @param len
     *          How many characters to pad <code>str</code>
     * @return The padded String
     * @version : 1.0
     */
    public static String padSpace(String str, int len) {
        str = StringUtil.nullStr(str);
        return (str.length() > len) ? str.substring(0, len) : pad(str, len, ' ', StringUtil.LEFT);
    }

    /*
     * public static String createRef(String base){ base = padZeros(base,11); return
     * base+getCheckDigit(base); }
     *
     * public static String createDDA(String base, String fundHouse){ base = padZeros(base,8); return
     * fundHouse+base+getCheckDigit(base); } public static boolean checkTransRefNo(String no2Check){
     * String chkDigit = getCheckDigit(no2Check.substring(0,no2Check.length()-1)); return
     * chkDigit.equals(no2Check.substring(no2Check.length()-1)); }
     *
     * private static String getCheckDigit(String myNumber) { int total = 0; int one, two, multiply,
     * d1, d2 ; int l= myNumber.length(); for (int i = 0; i < l ;i++){ one = 0; one =
     * Integer.parseInt(myNumber.substring(i,i+1)); two = 0; if (i+1 != l) { i++; two =
     * Integer.parseInt(myNumber.substring(i,i+1)); } multiply = two * 2; d1 = 0; d2 = 0; if (multiply
     * > 9) { d1 = multiply / 10; d2 = multiply % 10; } else { d1 = multiply; } total += one + d1 +
     * d2; } total = total % 10; return ""+total; }
     */

    /**
     * To verify a given String is a floating point.
     *
     * @param str
     *          The string to be verified
     * @return true if the string is numeric
     * @version : 1.0
     */
    public static boolean isNumeric(String value) {
        try {
            new Double(nullFloat(value.trim()));
        } catch (Exception ex) {
            return false;
        }
        return true;
    }

    /**
     * Replaces ONLY the first occurance of a pattern found in a given String with new pattern
     *
     * @param source
     *          The String whose characters are to be replaced
     * @param from
     *          The pattern to be replaced
     * @param to
     *          The new pattern to replace the old pattern
     * @return The String edited
     */

    public static String replace2(String source, String from, String to) {
        StringBuffer result = new StringBuffer();
        int iter = source.indexOf(from, 0);
        if (iter >= 0) {
            result.append(source.substring(0, iter));
            result.append(to);
            iter += from.length();
        } else {
            iter = 0;
        }
        result.append(source.substring(iter));
        return new String(result);
    }

    // public static String replace(String str,String regex, String replacement)
    // {
    // return Pattern.compile(regex).matcher(str).replaceAll(replacement);
    // }

    /**
     * method to replace certain characters pattern at <code>str</code> given by the
     * <code>pattern</code> parameter with the characters pattern at <code>replace</code>.
     *
     * @param str
     *          The String which certain parts of it will be replaced by the given pattern.
     * @param pattern
     *          Characters pattern that will be replaced
     * @param replace
     *          Characters pattern that will be the replacement
     *
     * @return The String whose certain characters have been replaced by the given pattern
     */
    public static String replace(String str, String pattern, String replace) {
        int ss = 0;
        int ee = 0;
        StringBuffer result = new StringBuffer();

        try {
            while ((ee = str.indexOf(pattern, ss)) >= 0) {
                result.append(str.substring(ss, ee));
                result.append(replace);
                ss = ee + pattern.length();
            }
            result.append(str.substring(ss));
        } catch (Exception ex) {
        }
        return result.toString();
    }

    /**
     * Convert array to Vector
     *
     * @param The
     *          array to be converted
     * @return Vector The new array
     * @version : 1.0
     */
    public static Vector array2Vector(Object[] array) {
        return new Vector(Arrays.asList(array));
    }

    /**
     * To extract the filename from dir + filename For unix and windows platform only
     *
     * @param the
     *          full path filename ie: \\path\\C://test// very long file withspace.txt
     * @return generated the filename extracted ie : return very_long_file_withspace.txt
     * @version : 1.0 2001-06-27
     */
    public static String extractFilename(String file) {
        if (file.indexOf("/") == file.indexOf("\\"))
            return file.replace(' ', '_');
        int lastIndex = (file.lastIndexOf("\\") > file.lastIndexOf("/")) ? file.lastIndexOf("\\")
                : file.lastIndexOf("/");
        return file.substring(lastIndex + 1).replace(' ', '_');
    }

    /**
     * Get the servlet name minus the relative path
     *
     * @return absolute servlet name
     * @author : Ng Yong Boon
     * @version : 1.0 2001-07-.3
     */
    public static String getClassName(Object object) {
        String classname = object.getClass().toString();
        return classname.substring(classname.lastIndexOf(".") + 1);
    }

    /**
     * Simply replace ', single quote, with ", double quote
     *
     * @return edited string
     * @author : Foo Piauming
     * @version : 1.0 2001-08-.17
     */
    public static String toDoubleQuote(String line) {
        String string = "";
        if (line == null) {
            return null;
        }

        int lineLen = line.length();
        int curPos = 0;

        while (true) {
            if (curPos >= lineLen) {
                curPos = 0;
                break;
            }

            int index = line.indexOf("'", curPos);

            if (index == -1) {
                string += line.substring(curPos);
                break;
            }

            if (index > curPos) {
                string += line.substring(curPos, index);
            }

            string += "''";
            curPos = index + 1;

            if (curPos < lineLen) {
                if (line.charAt(curPos) == 0x0A) {
                    curPos++;
                }
            }
        }
        return string;
    }

    /**
     * Helper method to replace every '*' character with '%' character in a String object.
     *
     * @param criteria
     *          The String whose characters are likely to be replaced
     * @return String The String with every '*' replaced with '%'
     */
    public static String replaceWildcard(String criteria) {
        if (isNullStr(criteria))
            return null;
        if (criteria.indexOf("*") >= 0) {
            criteria = criteria.replace('*', '%');
        } else {
            // criteria = ("%") + criteria + ("%");
            criteria = criteria + ("%");
        }
        return criteria;
    }

    public static final String lineWrap(String str, int borderLine) {
        char newLine = '\n';
        char space = ' ';
        int strLength = str.length();

        if (strLength > borderLine) {
            String sub = str.substring(0, borderLine);
            String sub2 = str.substring(borderLine);

            int spaceIdx = str.lastIndexOf(space);

            // get the index of righmost occurence of space char before
            // borderline
            int spaceIdxA = sub.lastIndexOf(space);

            // get the index of leftmost occurrence of space char after
            // borderline
            int spaceIdxB = sub2.indexOf(space);

            int diff = (borderLine - spaceIdxA) - 1;

            // space found not at beginning or not exist
            if (spaceIdx > 0) {
                // space found before borderline
                if ((spaceIdxA >= 0) & (spaceIdxB == -1)) {
                    return strTrim(str.substring(0, spaceIdxA)) + newLine
                            + lineWrap(str.substring(spaceIdxA).trim(), borderLine);

                }

                // space found after borderline
                else if ((spaceIdxB >= 0) & (spaceIdxA == -1)) {
                    return strTrim(str.substring(0, (borderLine + spaceIdxB))) + newLine
                            + lineWrap(str.substring((borderLine + spaceIdxB)).trim(), borderLine);

                }

                // space found before & after borderline
                else if ((spaceIdxA >= 0) & (spaceIdxB >= 0)) {
                    if (diff <= spaceIdxB)
                        return strTrim(str.substring(0, spaceIdxA)) + newLine
                                + lineWrap(str.substring(spaceIdxA).trim(), borderLine);

                    else if (diff > spaceIdxB)
                        return strTrim(str.substring(0, (borderLine + spaceIdxB))) + newLine
                                + lineWrap(str.substring((borderLine + spaceIdxB)).trim(), borderLine);

                    else
                        return strTrim(str.substring(0, borderLine - 3)) + newLine
                                + lineWrap(str.substring((borderLine - 3)).trim(), borderLine);
                } else
                    return strTrim(str.substring(0, borderLine - 3)) + newLine
                            + lineWrap(str.substring((borderLine - 3)).trim(), borderLine);

            }
            // no space character found or at the beginning
            else
                return strTrim(str.substring(0, borderLine - 3)) + newLine
                        + lineWrap(str.substring((borderLine - 3)).trim(), borderLine);

        } else
            return str;

    }

    public static String strTrim(String string) {
        String whiteSpaceChars = " \t\n\f\r";
        if (string.length() == 0)
            return string;
        StringBuffer sb = new StringBuffer(string).reverse();
        while (whiteSpaceChars.indexOf(sb.charAt(0)) >= 0) {
            sb.deleteCharAt(0);
        }
        return sb.reverse().toString();
    }

    public static String[] subString(String string, int numOfChar, int numOfString) {

        String[] stringArr = new String[numOfString];
        int length = string.length();
        int lengthRemain = 0;
        int beginIndex = 0;
        int endIndex = numOfChar - 1;
        int iter = 0;
        boolean stop = false;

        while ((iter < numOfString) && (!stop)) {
            if (length > numOfChar) {
                stringArr[iter] = string.substring(beginIndex, endIndex);
                beginIndex = endIndex + 1;
                lengthRemain = length - ((iter + 1) * numOfChar);
                if (lengthRemain > numOfChar) {
                    endIndex = endIndex + numOfChar;
                } else {
                    endIndex = endIndex + lengthRemain;
                }
                iter++;
            } else {
                stringArr[iter] = string;
                stop = true;
            }
        }

        return stringArr;
    }

    public static boolean checkAlphanumeric(String password) {

        // init
        boolean isAlphabet = false;
        boolean isNumber = false;
        char[] pwd = password.toCharArray();

        for (int i = pwd.length; --i != 0;) {
            if (pwd[i] >= 'a' && pwd[i] <= 'z') {
                isAlphabet = true;
            } else if (pwd[i] >= 'A' && pwd[i] <= 'Z') {
                isAlphabet = true;
            } else if (pwd[i] >= '0' && pwd[i] <= '9') {
                isNumber = true;
            }
        }

        return (isAlphabet && isNumber);
    }

    public static boolean checkContainUserId(String password, String userId) {

        return (password.matches("(?i).*" + userId + ".*"));
    }

    public static String convertTo4000bytes(String value) {
        if (value != "") {
            if (value.length() > 4000) {
                return value.substring(0, 3999);
            }
        }
        return value;
    }

    public static boolean isNullOrEmpty(String string) {
        boolean result = false;

        if (string == null) {
            result = true;
        } else {
            if (string.isEmpty() || string == "")
                result = true;
        }

        return result;
    }

}
