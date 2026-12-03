package t.me.bruhstudio.bruhfunclan.misc;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;

public class kolbasa4803251967 {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   private static String[] _c_39abb6;
   private static byte[][] _b_7834a1;

   public static String kolbasa8103467952(ItemStack... var0) {
      if ((5099 * 5100 & 1) != 0) {
         throw null;
      } else {
         try {
            String var12;
            try (ByteArrayOutputStream var1 = new ByteArrayOutputStream()) {
               BukkitObjectOutputStream var2 = new BukkitObjectOutputStream(var1);

               try {
                  var2.writeInt(var0.length);
                  ItemStack[] var3 = var0;
                  int var4 = var0.length;

                  for (int var5 = -123495174 + 123495174; var5 < var4; var5++) {
                     ItemStack var6 = var3[var5];
                     var2.writeObject(var6);
                  }

                  var12 = _jvm_bridge_9(var1.toByteArray());
               } catch (Throwable var9) {
                  try {
                     var2.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }

                  throw var9;
               }

               var2.close();
            }

            return var12;
         } catch (Exception var11) {
            return "";
         }
      }
   }

   public static ItemStack kolbasa7053481962(String var0) {
      if ((120 * 121 & 1) != 0) {
         throw null;
      } else {
         try {
            ItemStack var10;
            try (ByteArrayInputStream var1 = new ByteArrayInputStream(_jvm_bridge_10(var0))) {
               BukkitObjectInputStream var2 = new BukkitObjectInputStream(var1);

               try {
                  ItemStack[] var3 = new ItemStack[var2.readInt()];

                  for (int var4 = -201223370 + 201223370; var4 < var3.length; var4++) {
                     var3[var4] = (ItemStack)var2.readObject();
                  }

                  var10 = var3.length > 0 && var3[(67422140 ^ -67422140) + ((67422140 & -67422140) << 1)] != null ? var3[1684824071 ^ 1684824071] : null;
               } catch (Throwable var7) {
                  try {
                     var2.close();
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }

                  throw var7;
               }

               var2.close();
            }

            return var10;
         } catch (Exception var9) {
            return null;
         }
      }
   }

   private static void _sec_ad6fb9() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_d10611(int var0, int var1) {
      String var2 = _c_39abb6[var0];
      switch (var2 != null ? -812508119 : -437823060) {
         case -812508119:
            return var2;
         case -437823060:
            byte[] var3 = _b_7834a1[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               101,
               -8,
               43,
               70,
               -75,
               106,
               -112,
               26,
               -37,
               53,
               -69,
               109,
               4,
               79,
               97,
               -98,
               -44,
               119,
               -52,
               76,
               65,
               -31,
               -102,
               -113,
               -77,
               -86,
               66,
               -113,
               1,
               44,
               -23,
               -16
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 240006163 : 942613132) {
                  case 240006163:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1593589682) {
                        case 1593589682:
                           continue;
                        default:
                           throw null;
                     }
                  case 942613132:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_39abb6[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_7834a1[0] = new byte[]{115, -62, -116, 59, -32, 69, 60, 107, -126, 84, 17, 17, 72, 100};
      _b_7834a1[1] = new byte[]{-93, -126, -89, -87, 107, 20, 72, -11, 29, 90, 38, -116, -34, 61, -19, 97, 92, 10, 85, -93, -123, -113, 16, 108};
      _b_7834a1[2] = new byte[]{-48, 68, -10, 23, 67, -60, 91, 73, 51};
      _b_7834a1[3] = new byte[]{-75, -45, 40, -31, 42, 76, -112};
      _b_7834a1[4] = new byte[]{63, -104, 86, 71, -5};
      _b_7834a1[5] = new byte[]{-108, 51, -118, 33, 68, -96};
   }

   private static String _jvm_bridge_9(byte[] var0) {
      return Base64Coder.encodeLines(var0);
   }

   private static byte[] _jvm_bridge_10(String var0) {
      return Base64Coder.decodeLines(var0);
   }

   private static void _native_clinit_11() {
      _c_39abb6 = new String[6];
      _b_7834a1 = new byte[6][];
      _str_chunk_0();
      _sec_ad6fb9();
   }
}
