package in.co.sixdee.bss.com.ordercapture.service.pendingordervalidation;

public interface GenericParser {
   void init(String iput);

   Object parse(String input, Object object) throws Exception;
}
