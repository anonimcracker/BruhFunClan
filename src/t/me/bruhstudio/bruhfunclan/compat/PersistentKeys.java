package t.me.bruhstudio.bruhfunclan.compat;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.Plugin;

public final class PersistentKeys {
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
   private static String[] _c_492e8c;
   private static byte[][] _b_768274;

   private PersistentKeys() {
   }

   public static String namespace(Plugin var0) {
      return _native_api_15(var0);
   }

   public static NamespacedKey of(Plugin var0, String var1) {
      return _native_api_16(var0, var1);
   }

   public static String normalizeKey(String var0) {
      return _native_api_17(var0);
   }

   public static NamespacedKey of(String var0, String var1) {
      return _native_api_18(var0, var1);
   }

   private static void _sec_458d21() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_93eca(int var0, int var1) {
      String var2 = _c_492e8c[var0];
      switch (var2 != null ? 87414820 : 148178095) {
         case 87414820:
            return var2;
         case 148178095:
            byte[] var3 = _b_768274[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               7,
               123,
               52,
               4,
               -12,
               9,
               -66,
               -88,
               -40,
               -80,
               114,
               125,
               -54,
               -30,
               75,
               101,
               51,
               115,
               -60,
               38,
               -82,
               -43,
               104,
               120,
               -49,
               34,
               12,
               -35,
               81,
               99,
               -27,
               -116
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 2046531984 : 1337316667) {
                  case 1337316667:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_492e8c[var0] = var7;
                     return var7;
                  case 2046531984:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1042727182) {
                        case -1042727182:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_768274[0] = new byte[]{-53, -90, 24, 91, 1, -42, -57, -13, 37, 111, 69, 42, 34, 115, 112, 56, -113, -84, -24, 114, 94};
      _b_768274[1] = new byte[]{43, 8, 46, -54, -36, 125, -65, 105, -28, -44, 124, -81, -17, -118, 80, -80};
      _b_768274[2] = new byte[]{-69, 43, 121, 104, 76, 94, -24, -49, 116, -13, 44, 13, 103};
      _b_768274[3] = new byte[]{59, -17, -66, -114, -52, -102, 47, 62, -25, 58, -28, -20, -7, 101, -38, -12};
      _b_768274[4] = new byte[]{123, 121, -60, 44, -116, 12, 85, -119, -77, -93, -125, 84, -69, -4};
      _b_768274[5] = new byte[]{49, -90, 13, 67, -58, -45, -100, -22, -23, 113, 75};
      _b_768274[6] = new byte[]{70, 79, 87, -31, -79, 58, -58, 71, -102, -126, 16, -100, -116, -44, 60, -101, 99};
      _b_768274[7] = new byte[]{-55, -86, -100, 7, 62, -33, 13, -95, 24, 124, -52, 125, 21};
      _b_768274[8] = new byte[]{67, 20, -94, -91, -76, 97, 51, 2, -97, -34, -12};
      _b_768274[9] = new byte[]{-126, 112, -21, -37, 117, 5, 122, 124, 87, -88, -86, -83, 72, -24};
      _b_768274[10] = new byte[]{-67, -95, 53, 122, 74, -44, -92, -38, 101, 107, 111, 12, 124};
      _b_768274[11] = new byte[]{-69, 64, 125, -104, 76, 53, -20, 56, 107, -104, 60, -30, 113, -33};
      _b_768274[12] = new byte[]{88, 65, -128, 62, -81, 52, 17, -98, -112, -99, -33, 92};
      _b_768274[13] = new byte[]{44, -10, -55, 92, -37, -125, 88, -4, -28, 42, -106, 62, -19, 120, -76};
      _b_768274[14] = new byte[]{-102, -75, 19, -13, 109, -64, -126, 83, 82, 98, 71, -121, 90, 48};
   }

   private static void _str_chunk_1() {
      _b_768274[15] = new byte[]{-60, -6, 88, 17, 51, -113, -55, -80, 15, 38, 5, 116, 24};
      _b_768274[16] = new byte[]{118, 64, 110, -73, -127, 53, -1, 22, -77, -115, 47, -57, -85, -50, 20, -33, 73, 72};
      _b_768274[17] = new byte[]{-36, -25, -73, -43, 43, -110, 38, 120, 21, 59, -23, -73};
      _b_768274[18] = new byte[]{93, -79, -127, 75, -86, -60, 16, -29, -113, 103, -58, 41};
      _b_768274[19] = new byte[]{-54, 52, 9, -22, 61, 65, -104, 66, 24, -7, 78, -98, 23, -90};
      _b_768274[20] = new byte[]{49, 27, 76, 8, -58, 110, -35, -95, -29, -58, 22, 127, -9, -109, 39, 117, 8, 19, -70};
      _b_768274[21] = new byte[]{80, -64, -108, -82, -89, -75, 5, 26, -97, 22, -63, -42, -109, 78};
      _b_768274[22] = new byte[]{-17, -80, -36, -52, 24, -59, 77, 122, 51, 96, -117, -82};
      _b_768274[23] = new byte[]{9, 42, -30, 98, -2, 95, 115, -44, -47, -29, -66, 1, -46, -78};
      _b_768274[24] = new byte[]{-40, -37, 43, -127, 47, -82, -70, 54, 0, 22, 108, -7, 25, 87, 82};
      _b_768274[25] = new byte[]{-31, 9, 117, 39, 22, 124, -28, -105, 51, -64, 53};
      _b_768274[26] = new byte[]{-113, 49, -70, 69, 120, 68, 43, -10, 87, -23, -7, 59, 78, -87};
      _b_768274[27] = new byte[]{80, -86, -63, -5, -89, -33, 80, 92, -97, 114, -108, -98, -118, 53, -94, -98};
      _b_768274[28] = new byte[]{-91, 34, 9, 26, 82, 87, -104, -84, 108, -21};
      _b_768274[29] = new byte[]{-55, 61, 83, -72, 62, 72, -62, 25, 26, -25, 8, -56, 8, -94, 52, -44, -15, 51, -91};
   }

   private static void _str_chunk_2() {
      _b_768274[30] = new byte[]{-68, 57, -101, -34, 75, 76, 10, 123, 115, -27, -58, -82};
      _b_768274[31] = new byte[]{92, 90, -82, 124, -85, 47, 63, -38, -108, -102, -8, 31};
      _b_768274[32] = new byte[]{22, -67, -9, -110, -31, -56, 102, 53, -54, 119, -83, -19, -42};
      _b_768274[33] = new byte[]{-40, -46, 62, 49, 47, -89, -81, -106, 9, 10, 99};
      _b_768274[34] = new byte[]{9, 49, 73, 87, -2, 68, -40, -2, -35, -26, 31};
      _b_768274[35] = new byte[]{-24, -101, -116, -11, 31, -18, 29, 65, 58, 86, -42, -117, 41, 3};
      _b_768274[36] = new byte[]{-37, -55, -43, 107, 44, -68, 68, -35, 3, 23, -113, 21, 26, 81};
      _b_768274[37] = new byte[]{53, -39, 31, -118, -62, -84, -114, 61, -4, 1, 95, -13};
      _b_768274[38] = new byte[]{110, 59, 39, 40, -103, 78, -74, -103, -89, -21, 120, 74};
      _b_768274[39] = new byte[]{67, -123, 106, 78, -76, -16, -5, -3, -105, 82, 45, 48, -100, 29};
      _b_768274[40] = new byte[]{113, -102, -77, -20, -122, -17, 34, 90, -87, 85, -23, -114, -69};
      _b_768274[41] = new byte[]{60, 82, -21, 19, -51, 60, 96, -89, -14, -100, -96, 103, -25};
      _b_768274[42] = new byte[]{-81, -128, 27, -86, 72, -26, -103, 17, 101};
      _b_768274[43] = new byte[]{-19, 90, 82, -37, 25, 49, -33, 112, 57, -123, 20, -91};
      _b_768274[44] = new byte[]{-45, -37, -122, 121, 40, -77, 1};
   }

   private static void _str_chunk_3() {
      _b_768274[45] = new byte[]{-27, 114, -56, -99, 1};
      _b_768274[46] = new byte[]{3, -54, -13, 43, -22, -78, 113, -119, -53, 5, -71, 88, -52, 72, -106};
      _b_768274[47] = new byte[]{-65, 82, 43, 74, 86, 42, -92, -13, 96, -102, 119};
      _b_768274[48] = new byte[]{10, 105, 29, -20, -29, 16, -97, 73, -45};
      _b_768274[49] = new byte[]{21, 79, -102, 14, -4, 54, 17, -71, -37, -117, -48, 126};
      _b_768274[50] = new byte[]{-15, -10, -47, -96, 24, -120, 87, 5, 36, 50, -112, -114, 57, 115};
      _b_768274[51] = new byte[]{4, -94, 9, -61, -19, -36, -121, 116, -54, 106, 67, -76};
      _b_768274[52] = new byte[]{71, -112, 67, 101, -82, -18, -43, -42, -105, 64, 2, 3, -98};
      _b_768274[53] = new byte[]{-32, 94, 120, -121, 9, 32, -18, 63, 59, -104, 56, -22};
      _b_768274[54] = new byte[]{31, 13, -74, 25, -10, 114, 35, -86, -51, -38, -22, 55, -41, -120};
      _b_768274[55] = new byte[]{60, -47, -17, -69, -43, -82, 116, 25, -14, 19, -78, -35, -30, 65, -112, -46};
      _b_768274[56] = new byte[]{27, 109, 33, -38, -14, 30, -74, 105, -54, -67, 35, -65, -63};
      _b_768274[57] = new byte[]{53, -80, 94, 124, -36, -58, -46, -59, -3, 96};
      _b_768274[58] = new byte[]{22, -48, -108, -98, -1, -90, 24, 60, -34, 22, -55, -28, -107, 71, -10};
      _b_768274[59] = new byte[]{-44, -66, -51, 48, 61, -55, 65, -126, 1, 123, -117, 80, 27, 59, -76, 89, -16, -13, 50, 28};
   }

   private static void _str_chunk_4() {
      _b_768274[60] = new byte[]{53, -114, 7, 83, -36, -28, -106, -22, -17, 68, 68, 53, -74, 25, 101};
      _b_768274[61] = new byte[]{-19, -1, 60, -11, 4, -105, -66, 74, 53, 47};
      _b_768274[62] = new byte[]{126, -58, 107, 23, -105, -82, -19, -79, -83, 23, 48, 103};
      _b_768274[63] = new byte[]{48, -8, -94, -87, -39, -111, 36, 11, -8, 50, -29, -51, -19, 36, -46, -58};
      _b_768274[64] = new byte[]{5, 23, -43, -53, -20, 121, 89, 109, -54};
      _b_768274[65] = new byte[]{47, 29, 16, 106, -58, 112, -106, -35, -29, -47, 81, 26};
      _b_768274[66] = new byte[]{121, 49, 68, -113, -116, 95, -53, 60, -73, -31, 18, -26, -67};
      _b_768274[67] = new byte[]{31, 33, -114, 45, -5, 73, 16, -43, -61, -16};
      _b_768274[68] = new byte[]{-98, -107, -76, 84, 104, -5, 58, -8, 83, 71, -14, 45, 65, 11};
      _b_768274[69] = new byte[]{-70, 16, -15, -7, 93, 114, 123, 85};
      _b_768274[70] = new byte[]{70, -63, 40, 29, -90, -65, -87, -95};
      _b_768274[71] = new byte[]{37, -21, 97, -66, -47, -97, -20, 31, -13};
      _b_768274[72] = new byte[]{-72, 55, -98, 32, 65, 81, 20};
      _b_768274[73] = new byte[]{7, 38, -45, 76, -5, 79, 82};
      _b_768274[74] = new byte[]{50, 21, 11, -16, -56, 102, -122, 67, -27, -40};
   }

   private static void _str_chunk_5() {
      _b_768274[75] = new byte[]{48, -85, 64, 20, -64, -53, -51, -91, -25, 102};
      _b_768274[76] = new byte[]{17, 9, 120, -73, -16, 111, -17, 0};
      _b_768274[77] = new byte[]{-53, 107, -83, -34, 55, 1, 44, 115, 6, -68, -23, -96};
      _b_768274[78] = new byte[]{6, -42, -28, 127, -6, -65, 116, -53, -49, 27};
      _b_768274[79] = new byte[]{-38, -95, 8, -99, 34, -64, -97, 48, 14};
      _b_768274[80] = new byte[]{-43, 74, 67, 40, 101, 45, -62, -120, 69, -38, 8, 80, 66, -62};
      _b_768274[81] = new byte[]{68, 123, -107, 90, -81, 13, 75, -10, -101, -91, -62, 45, -107, -22, -22, 43, 62, 116, 112, 120, -17, -63, -49, 42};
      _b_768274[82] = new byte[]{96, 10, -40, -28, -48, 106, 68, 74, -30};
      _b_768274[83] = new byte[]{-51, -112, -11, 18, 113, -17, 124};
      _b_768274[84] = new byte[]{78, -3, 61, -73, -87};
      _b_768274[85] = new byte[]{-119, -77, 114, -36, 122, -64};
   }

   private static String _native_api_15(Plugin var0) {
      switch ((9361 * 9362 & 1) != 0 ? 947920322 : 925784908) {
         case 925784908:
            switch (var0 == null ? -2005975583 : -1065880368) {
               case -2005975583:
                  throw new IllegalArgumentException(_str_93eca(0, 945402268));
               case -1065880368:
                  int var2;
                  String var1 = var0.getName().toLowerCase(Locale.ROOT);
                  var2 = 1405387913 ^ -1405387914;
                  label695:
                  switch (var1.hashCode()) {
                     case -1783525117:
                        switch (var1.equals(_str_93eca(9, -1213564441)) ? 687436480 : 1543943654) {
                           case 687436480:
                              var2 = (266883862 ^ -266883854) + ((266883862 & -266883854) << 1);
                              switch (-1767830904) {
                                 case -1767830904:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1543943654:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1739013535:
                        switch (var1.equals(_str_93eca(16, -617658093)) ? -2074942690 : 577039955) {
                           case -2074942690:
                              var2 = -253078040 + 253078055;
                              switch (1327269415) {
                                 case 1327269415:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 577039955:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1600064276:
                        switch (var1.equals(_str_93eca(8, -907862746)) ? 256433079 : 1258589672) {
                           case 256433079:
                              var2 = -67048108 ^ -67048109;
                              switch (1031363482) {
                                 case 1031363482:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1258589672:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1600054254:
                        switch (var1.equals(_str_93eca(33, 1568660413)) ? -2115349634 : -1271235548) {
                           case -2115349634:
                              var2 = -261648407 + 261648439;
                              switch (2146129429) {
                                 case 2146129429:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -1271235548:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1599762661:
                        switch (var1.equals(_str_93eca(5, 793554772)) ? 1282977172 : -309842579) {
                           case -309842579:
                              break label695;
                           case 1282977172:
                              var2 = -87830843 + 87830847;
                              switch (1789990879) {
                                 case 1789990879:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1599758833:
                        switch (var1.equals(_str_93eca(34, 990394476)) ? -1073623652 : -973616005) {
                           case -1073623652:
                              var2 = 1558609228 ^ 1558609261;
                              switch (-71266081) {
                                 case -71266081:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -973616005:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1599544454:
                        switch (var1.equals(_str_93eca(25, 1261699204)) ? -1023885893 : -2056793570) {
                           case -2056793570:
                              break label695;
                           case -1023885893:
                              var2 = -127004577 + 127004601;
                              switch (1119129554) {
                                 case 1119129554:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1436478269:
                        switch (var1.equals(_str_93eca(36, 127189182)) ? 765733467 : 69333796) {
                           case 69333796:
                              break label695;
                           case 765733467:
                              var2 = -170877599 + 170877634;
                              switch (323823398) {
                                 case 323823398:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1427984765:
                        switch (var1.equals(_str_93eca(23, 245572460)) ? 1865403070 : -795183768) {
                           case -795183768:
                              break label695;
                           case 1865403070:
                              var2 = (106341861 ^ -106341839) + ((106341861 & -106341839) << 1);
                              switch (-2025038857) {
                                 case -2025038857:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1299259749:
                        switch (var1.equals(_str_93eca(26, 704329962)) ? -1144755835 : -360833526) {
                           case -1144755835:
                              var2 = -205394045 + 205394070;
                              switch (602278408) {
                                 case 602278408:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -360833526:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1172618146:
                        switch (var1.equals(_str_93eca(39, 573279270)) ? -1639613430 : -935144775) {
                           case -1639613430:
                              var2 = -142194580 + 142194618;
                              switch (1347112665) {
                                 case 1347112665:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -935144775:
                              break label695;
                           default:
                              throw null;
                        }
                     case -752871836:
                        switch (var1.equals(_str_93eca(11, -197375522)) ? -687998863 : 1678630947) {
                           case -687998863:
                              var2 = -27101104 + 27101114;
                              switch (824295431) {
                                 case 824295431:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1678630947:
                              break label695;
                           default:
                              throw null;
                        }
                     case -512166018:
                        switch (var1.equals(_str_93eca(14, -1621967617)) ? 1835344326 : -310717436) {
                           case -310717436:
                              break label695;
                           case 1835344326:
                              var2 = 41811383 ^ 41811386;
                              switch (2079396472) {
                                 case 2079396472:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -467986472:
                        switch (var1.equals(_str_93eca(29, -737004372)) ? -1095375733 : 383407661) {
                           case -1095375733:
                              var2 = 548350520 ^ 548350500;
                              switch (2016115709) {
                                 case 2016115709:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 383407661:
                              break label695;
                           default:
                              throw null;
                        }
                     case -358515226:
                        switch (var1.equals(_str_93eca(27, -1753177291)) ? -1947159636 : 1676272305) {
                           case -1947159636:
                              var2 = -49867854 + 49867880;
                              switch (1470789875) {
                                 case 1470789875:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1676272305:
                              break label695;
                           default:
                              throw null;
                        }
                     case -82065342:
                        switch (var1.equals(_str_93eca(7, 1809687468)) ? 1542835745 : 1839233724) {
                           case 1542835745:
                              var2 = -69135815 + 69135821;
                              switch (1040899306) {
                                 case 1040899306:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1839233724:
                              break label695;
                           default:
                              throw null;
                        }
                     case -63469903:
                        switch (var1.equals(_str_93eca(32, -21580685)) ? -1248560622 : -417730836) {
                           case -1248560622:
                              var2 = -203713104 + 203713135;
                              switch (1218321235) {
                                 case 1218321235:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -417730836:
                              break label695;
                           default:
                              throw null;
                        }
                     case -48308977:
                        switch (var1.equals(_str_93eca(2, 70787806)) ? 688386072 : 2004089571) {
                           case 688386072:
                              var2 = (197129699 ^ -197129698) + ((197129699 & -197129698) << 1);
                              switch (1086736188) {
                                 case 1086736188:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 2004089571:
                              break label695;
                           default:
                              throw null;
                        }
                     case -31146886:
                        switch (var1.equals(_str_93eca(10, 376744152)) ? -621627828 : 461842928) {
                           case -621627828:
                              var2 = (255334275 ^ -255334266) + ((255334275 & -255334266) << 1);
                              switch (-329742919) {
                                 case -329742919:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 461842928:
                              break label695;
                           default:
                              throw null;
                        }
                     case 12770261:
                        switch (var1.equals(_str_93eca(15, 2098852769)) ? 197582970 : -1166403489) {
                           case -1166403489:
                              break label695;
                           case 197582970:
                              var2 = -33127653 + 33127667;
                              switch (-1274614111) {
                                 case -1274614111:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 113195054:
                        switch (var1.equals(_str_93eca(1, -1502674610)) ? -210478809 : 758239441) {
                           case -210478809:
                              var2 = 1520596732 ^ 1520596732;
                              switch (531323992) {
                                 case 531323992:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 758239441:
                              break label695;
                           default:
                              throw null;
                        }
                     case 369750964:
                        switch (var1.equals(_str_93eca(40, -2131586284)) ? -609326810 : 774702703) {
                           case -609326810:
                              var2 = (165750917 ^ -165750878) + ((165750917 & -165750878) << 1);
                           case 774702703:
                              break label695;
                           default:
                              throw null;
                        }
                     case 542959168:
                        switch (var1.equals(_str_93eca(20, 1678578260)) ? -108230966 : -2075786240) {
                           case -2075786240:
                              break label695;
                           case -108230966:
                              var2 = (121660859 ^ -121660840) + ((121660859 & -121660840) << 1);
                              switch (467273686) {
                                 case 467273686:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 543815647:
                        switch (var1.equals(_str_93eca(24, -311766339)) ? 1928524598 : 436318159) {
                           case 436318159:
                              break label695;
                           case 1928524598:
                              var2 = (265115059 ^ -265115036) + ((265115059 & -265115036) << 1);
                              switch (1214972052) {
                                 case 1214972052:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 673838758:
                        switch (var1.equals(_str_93eca(3, -486545826)) ? 679661591 : -990306116) {
                           case -990306116:
                              break label695;
                           case 679661591:
                              var2 = (199623302 ^ -199623300) + ((199623302 & -199623300) << 1);
                              switch (-1066166555) {
                                 case -1066166555:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 679269765:
                        switch (var1.equals(_str_93eca(6, -1927920093)) ? 57319354 : 1442989906) {
                           case 57319354:
                              var2 = -26432574 + 26432579;
                              switch (-162794723) {
                                 case -162794723:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1442989906:
                              break label695;
                           default:
                              throw null;
                        }
                     case 918231346:
                        switch (var1.equals(_str_93eca(28, 1984441280)) ? -418691788 : 2025911490) {
                           case -418691788:
                              var2 = (51921734 ^ -51921707) + ((51921734 & -51921707) << 1);
                              switch (381809660) {
                                 case 381809660:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 2025911490:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1050093825:
                        switch (var1.equals(_str_93eca(13, 814284617)) ? 120280187 : 826444459) {
                           case 120280187:
                              var2 = 1130831167 ^ 1130831155;
                              switch (1613610582) {
                                 case 1613610582:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 826444459:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1110522631:
                        switch (var1.equals(_str_93eca(4, 1082486814)) ? -1192092472 : -578375279) {
                           case -1192092472:
                              var2 = 2100295955 ^ 2100295952;
                              switch (-1940983613) {
                                 case -1940983613:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -578375279:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1381778948:
                        switch (var1.equals(_str_93eca(35, -1714580851)) ? 1197598198 : -5213714) {
                           case -5213714:
                              break label695;
                           case 1197598198:
                              var2 = (122857751 ^ -122857717) + ((122857751 & -122857717) << 1);
                              switch (2142385711) {
                                 case 2142385711:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1462953581:
                        switch (var1.equals(_str_93eca(21, -1026176715)) ? -177480575 : 768370912) {
                           case -177480575:
                              var2 = -769846123 ^ -769846143;
                              switch (-1376957817) {
                                 case -1376957817:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 768370912:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1936261323:
                        switch (var1.equals(_str_93eca(30, -1294323495)) ? 215481416 : 664442786) {
                           case 215481416:
                              var2 = -1527128036 ^ -1527128063;
                              switch (-1402815202) {
                                 case -1402815202:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 664442786:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1937293175:
                        switch (var1.equals(_str_93eca(31, 284119865)) ? -256887913 : -1705805528) {
                           case -1705805528:
                              break label695;
                           case -256887913:
                              var2 = -59620258 + 59620288;
                              switch (195897937) {
                                 case 195897937:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1939121215:
                        switch (var1.equals(_str_93eca(12, 1388398653)) ? -2134781295 : 1594971251) {
                           case -2134781295:
                              var2 = (212288357 ^ -212288346) + ((212288357 & -212288346) << 1);
                              switch (1433353882) {
                                 case 1433353882:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1594971251:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1943709060:
                        switch (var1.equals(_str_93eca(17, -1174999367)) ? 588007588 : 1239579804) {
                           case 588007588:
                              var2 = (70096439 ^ -70096423) + ((70096439 & -70096423) << 1);
                              switch (-349161926) {
                                 case -349161926:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1239579804:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1946340495:
                        switch (var1.equals(_str_93eca(18, 666941496)) ? 222420838 : -86963294) {
                           case -86963294:
                              break label695;
                           case 222420838:
                              var2 = (44939338 ^ -44939321) + ((44939338 & -44939321) << 1);
                              switch (-1908643657) {
                                 case -1908643657:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1951458285:
                        switch (var1.equals(_str_93eca(22, -1600276086)) ? -1960460385 : -639850036) {
                           case -1960460385:
                              var2 = -240927271 + 240927292;
                              switch (-1888405610) {
                                 case -1888405610:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -639850036:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1952940601:
                        switch (var1.equals(_str_93eca(37, -429993904)) ? -157033046 : 2094514542) {
                           case -157033046:
                              var2 = 836480665 ^ 836480701;
                              switch (1489739461) {
                                 case 1489739461:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 2094514542:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1954795125:
                        switch (var1.equals(_str_93eca(38, 1147548171)) ? 540557164 : -2138165378) {
                           case -2138165378:
                              break label695;
                           case 540557164:
                              var2 = 855552304 ^ 855552277;
                              switch (-2129350309) {
                                 case -2129350309:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 2127049741:
                        switch (var1.equals(_str_93eca(19, -2042085969)) ? -1018768280 : 1268195237) {
                           case -1018768280:
                              var2 = -231627628 + 231627646;
                              switch (2012018400) {
                                 case 2012018400:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 1268195237:
                              break;
                           default:
                              throw null;
                        }
                  }
                  return switch (var2) {
                     case 0 -> {
                        yield _str_93eca(41, 1857767262);
                        switch (-460164389) {
                           case -460164389:
                           default:
                              throw null;
                        }
                     }
                     case 1 -> {
                        yield _str_93eca(42, -851341618);
                        switch (-480863091) {
                           case -480863091:
                           default:
                              throw null;
                        }
                     }
                     case 2 -> {
                        yield _str_93eca(43, -1425517428);
                        switch (1930079055) {
                           case 1930079055:
                           default:
                              throw null;
                        }
                     }
                     case 3 -> {
                        yield _str_93eca(44, 164746677);
                        switch (-1273337269) {
                           case -1273337269:
                           default:
                              throw null;
                        }
                     }
                     case 4 -> {
                        yield _str_93eca(45, -140942208);
                        switch (-2116623830) {
                           case -2116623830:
                           default:
                              throw null;
                        }
                     }
                     case 5 -> {
                        yield _str_93eca(46, 1437522279);
                        switch (-1127171499) {
                           case -1127171499:
                           default:
                              throw null;
                        }
                     }
                     case 6 -> {
                        yield _str_93eca(47, 880165339);
                        switch (-2075179579) {
                           case -2075179579:
                           default:
                              throw null;
                        }
                     }
                     case 7 -> {
                        yield _str_93eca(48, -1841268114);
                        switch (1269326177) {
                           case 1269326177:
                           default:
                              throw null;
                        }
                     }
                     case 8 -> {
                        yield _str_93eca(49, 1892113521);
                        switch (-1130065530) {
                           case -1130065530:
                           default:
                              throw null;
                        }
                     }
                     case 9 -> {
                        yield _str_93eca(50, -561191531);
                        switch (-152863987) {
                           case -152863987:
                           default:
                              throw null;
                        }
                     }
                     case 10 -> {
                        yield _str_93eca(51, -1118523040);
                        switch (1597766298) {
                           case 1597766298:
                           default:
                              throw null;
                        }
                     }
                     case 11, 12 -> {
                        yield _str_93eca(52, 454984483);
                        switch (-1587506899) {
                           case -1587506899:
                           default:
                              throw null;
                        }
                     }
                     case 13 -> {
                        yield _str_93eca(53, -114995836);
                        switch (465135596) {
                           case 465135596:
                           default:
                              throw null;
                        }
                     }
                     case 14 -> {
                        yield _str_93eca(54, 1743462011);
                        switch (-798412043) {
                           case -798412043:
                           default:
                              throw null;
                        }
                     }
                     case 15 -> {
                        yield _str_93eca(55, -978140584);
                        switch (-1987809276) {
                           case -1987809276:
                           default:
                              throw null;
                        }
                     }
                     case 16 -> {
                        yield _str_93eca(56, -1535345025);
                        switch (-370713999) {
                           case -370713999:
                           default:
                              throw null;
                        }
                     }
                     case 17 -> {
                        yield _str_93eca(57, 33792849);
                        switch (1066983021) {
                           case 1066983021:
                           default:
                              throw null;
                        }
                     }
                     case 18 -> {
                        yield _str_93eca(58, -523648142);
                        switch (240143756) {
                           case 240143756:
                           default:
                              throw null;
                        }
                     }
                     case 19 -> {
                        yield _str_93eca(59, 1318104496);
                        switch (-511797289) {
                           case -511797289:
                           default:
                              throw null;
                        }
                     }
                     case 20 -> {
                        yield _str_93eca(60, 760913233);
                        switch (1748788199) {
                           case 1748788199:
                           default:
                              throw null;
                        }
                     }
                     case 21 -> {
                        yield _str_93eca(61, -1956516727);
                        switch (1619140281) {
                           case 1619140281:
                           default:
                              throw null;
                        }
                     }
                     case 22 -> {
                        yield _str_93eca(62, 1765201178);
                        switch (1250857283) {
                           case 1250857283:
                           default:
                              throw null;
                        }
                     }
                     case 23 -> {
                        yield _str_93eca(63, -671093932);
                        switch (-1759365230) {
                           case -1759365230:
                           default:
                              throw null;
                        }
                     }
                     case 24 -> {
                        yield _str_93eca(64, -1249377183);
                        switch (2033221592) {
                           case 2033221592:
                           default:
                              throw null;
                        }
                     }
                     case 25 -> {
                        yield _str_93eca(65, 340594251);
                        switch (-1487876047) {
                           case -1487876047:
                           default:
                              throw null;
                        }
                     }
                     case 26 -> {
                        yield _str_93eca(66, -233561061);
                        switch (1428692445) {
                           case 1428692445:
                           default:
                              throw null;
                        }
                     }
                     case 27 -> {
                        yield _str_93eca(67, 1356739709);
                        switch (-627798839) {
                           case -627798839:
                           default:
                              throw null;
                        }
                     }
                     case 28 -> {
                        yield _str_93eca(68, 1055234815);
                        switch (-2020004873) {
                           case -2020004873:
                           default:
                              throw null;
                        }
                     }
                     case 29 -> {
                        yield _str_93eca(69, -1666507045);
                        switch (-650742286) {
                           case -650742286:
                           default:
                              throw null;
                        }
                     }
                     case 30 -> {
                        yield _str_93eca(70, 2071121703);
                        switch (498108888) {
                           case 498108888:
                           default:
                              throw null;
                        }
                     }
                     case 31 -> {
                        yield _str_93eca(71, -650386108);
                        switch (-108177422) {
                           case -108177422:
                           default:
                              throw null;
                        }
                     }
                     case 32 -> {
                        yield _str_93eca(72, 1204042201);
                        switch (1469885037) {
                           case 1469885037:
                           default:
                              throw null;
                        }
                     }
                     case 33 -> {
                        yield _str_93eca(73, 629745766);
                        switch (-1640612219) {
                           case -1640612219:
                           default:
                              throw null;
                        }
                     }
                     case 34 -> {
                        yield _str_93eca(74, -2075059373);
                        switch (-1931890270) {
                           case -1931890270:
                           default:
                              throw null;
                        }
                     }
                     case 35 -> {
                        yield _str_93eca(75, 1645913425);
                        switch (-648086655) {
                           case -648086655:
                           default:
                              throw null;
                        }
                     }
                     case 36 -> {
                        yield _str_93eca(76, -1071511696);
                        switch (-2034711236) {
                           case -2034711236:
                           default:
                              throw null;
                        }
                     }
                     case 37 -> {
                        yield _str_93eca(77, -1359518294);
                        switch (139673837) {
                           case 139673837:
                           default:
                              throw null;
                        }
                     }
                     case 38 -> {
                        yield _str_93eca(78, 213833831);
                        switch (1655674149) {
                           case 1655674149:
                           default:
                              throw null;
                        }
                     }
                     case 39 -> {
                        yield _str_93eca(79, -347553869);
                        switch (213959771) {
                           case 213959771:
                           default:
                              throw null;
                        }
                     }
                     default -> var0.namespace();
                  };
               default:
                  throw null;
            }
         case 947920322:
            throw null;
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_16(Plugin var0, String var1) {
      switch ((7497 * 7498 & 1) != 0 ? 893951140 : 282235999) {
         case 282235999:
            return new NamespacedKey(_jvm_bridge_20(var0), _jvm_bridge_21(var1));
         case 893951140:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_17(String var0) {
      switch ((7817 * 7818 & 1) != 0 ? 778059365 : 1903286905) {
         case 778059365:
            throw null;
         case 1903286905:
            switch (var0 == null ? -1874310863 : -855126556) {
               case -1874310863:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)(29767 ^ 29708),
                           (char)(9737 ^ 9836),
                           (char)('\uef8f' ^ '\ueff6'),
                           (char)('킧' ^ '킇'),
                           (char)('똷' ^ '뙔'),
                           (char)(6639 ^ 6542),
                           (char)(31512 ^ 31606),
                           (char)('鰹' ^ '鱗'),
                           (char)(26237 ^ 26130),
                           (char)(25438 ^ 25386),
                           (char)(29055 ^ 29023),
                           (char)(10908 ^ 11006),
                           (char)(28304 ^ 28405),
                           (char)(11623 ^ 11591),
                           (char)('躚' ^ '軴'),
                           (char)('때' ^ '딹'),
                           (char)('샼' ^ '삐'),
                           (char)('뭥' ^ '묉')
                        }
                     )
                  );
               case -855126556:
                  return var0.toLowerCase(Locale.ROOT);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_18(String var0, String var1) {
      switch ((7554 * 7555 & 1) != 0 ? -1472270668 : 2070585110) {
         case -1472270668:
            throw null;
         case 2070585110:
            return new NamespacedKey(var0, var1);
         default:
            throw null;
      }
   }

   private static void _native_clinit_19() {
      _c_492e8c = new String[86];
      _b_768274 = new byte[86][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _sec_458d21();
   }

   private static String _jvm_bridge_20(Plugin var0) {
      return namespace(var0);
   }

   private static String _jvm_bridge_21(String var0) {
      return normalizeKey(var0);
   }
}
