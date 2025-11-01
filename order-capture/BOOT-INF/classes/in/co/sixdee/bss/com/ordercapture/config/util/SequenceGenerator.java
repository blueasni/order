package in.co.sixdee.bss.com.ordercapture.config.util;

import java.net.NetworkInterface;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Enumeration;

public class SequenceGenerator {
   private static final int UNUSED_BITS = 1;
   private static final int EPOCH_BITS = 41;
   private static final int NODE_ID_BITS = 10;
   private static final int SEQUENCE_BITS = 12;
   private static final int maxNodeId = (int)(Math.pow(2.0, 10.0) - 1.0);
   private static final int maxSequence = (int)(Math.pow(2.0, 12.0) - 1.0);
   private static final long CUSTOM_EPOCH = 1420070400000L;
   private static SequenceGenerator instance;
   private final int nodeId;
   private volatile long lastTimestamp = -1L;
   private volatile long sequence = 0L;

   private SequenceGenerator(int nodeId) {
      if (nodeId >= 0 && nodeId <= maxNodeId) {
         this.nodeId = nodeId;
      } else {
         throw new IllegalArgumentException(String.format("NodeId must be between %d and %d", 0, maxNodeId));
      }
   }

   private SequenceGenerator() {
      this.nodeId = this.createNodeId();
   }

   public static SequenceGenerator getSequencerInstance() {
      if (instance == null) {
         synchronized (SequenceGenerator.class) {
            if (instance == null) {
               instance = new SequenceGenerator();
            }
         }
      }

      return instance;
   }

   public static SequenceGenerator getSequencerInstanceWithAssignedNodeId(int nodeId) {
      if (instance == null) {
         synchronized (SequenceGenerator.class) {
            if (instance == null) {
               instance = new SequenceGenerator(nodeId);
            }
         }
      }

      return instance;
   }

   private static long timestamp() {
      return Instant.now().toEpochMilli() - 1420070400000L;
   }

   public synchronized long nextId() {
      long currentTimestamp = timestamp();
      if (currentTimestamp < this.lastTimestamp) {
         throw new IllegalStateException("Invalid System Clock!");
      } else {
         if (currentTimestamp == this.lastTimestamp) {
            this.sequence = this.sequence + 1L & (long)maxSequence;
            if (this.sequence == 0L) {
               currentTimestamp = this.waitNextMillis(currentTimestamp);
            }
         } else {
            this.sequence = 0L;
         }

         this.lastTimestamp = currentTimestamp;
         long id = currentTimestamp << 22;
         id |= (long)(this.nodeId << 12);
         return id | this.sequence;
      }
   }

   private long waitNextMillis(long currentTimestamp) {
      while (currentTimestamp == this.lastTimestamp) {
         currentTimestamp = timestamp();
      }

      return currentTimestamp;
   }

   private int createNodeId() {
      int nodeId;
      try {
         StringBuilder sb = new StringBuilder();
         Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();

         while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterface = networkInterfaces.nextElement();
            byte[] mac = networkInterface.getHardwareAddress();
            if (mac != null) {
               for (int i = 0; i < mac.length; i++) {
                  sb.append(String.format("%02X", mac[i]));
               }
            }
         }

         nodeId = sb.toString().hashCode();
      } catch (Exception var7) {
         nodeId = new SecureRandom().nextInt();
      }

      return nodeId & maxNodeId;
   }
}
